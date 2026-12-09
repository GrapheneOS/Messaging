import com.android.compose.screenshot.tasks.PreviewScreenshotUpdateTask
import com.android.compose.screenshot.tasks.PreviewScreenshotValidationTask
import dev.detekt.gradle.Detekt
import java.io.FileInputStream
import java.util.Properties

plugins {
    id("messaging.licenses")
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.screenshot)
    alias(libs.plugins.detekt)
    alias(libs.plugins.hilt)
    jacoco
    id("messaging.jacoco")
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

tasks.withType<Test>().configureEach {
    javaLauncher.set(
        javaToolchains.launcherFor {
            languageVersion.set(JavaLanguageVersion.of(21))
        },
    )
}

detekt {
    basePath.set(rootDir)
    buildUponDefaultConfig = true
    config.setFrom(rootProject.file("config/detekt/detekt.yml"))
    ignoredBuildTypes = listOf("release")
    parallel = true
    source.setFrom(files("../src"))
}

tasks.withType<Detekt>().configureEach {
    setSource(files("../src"))
    include("**/*.kt")
    include("**/*.kts")
    exclude("**/build/**")
    exclude("**/com/android/messaging/datamodel/**")
    exclude("**/com/android/messaging/debug/**")
}

android {
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }
    buildToolsVersion = "37.0.0"

    namespace = "com.android.messaging"

    defaultConfig {
        versionCode = 20000000 + 19
        versionName = "19"
        minSdk = 36
        targetSdk = 37
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        ndk {
            abiFilters.clear()
            abiFilters.addAll(listOf("arm64-v8a", "x86_64"))
        }
    }

    externalNativeBuild {
        cmake {
            path = file("../CMakeLists.txt")
            version = "3.22.1"
        }
    }

    experimentalProperties["android.experimental.enableScreenshotTest"] = true

    buildFeatures {
        buildConfig = true
        resValues = true
        compose = true
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }

    sourceSets.getByName("main") {
        assets.srcDir("../assets")
        manifest.srcFile("../AndroidManifest.xml")
        java.srcDirs("../src")
        kotlin.srcDirs("../src")
        res.srcDir("../res")
    }

    sourceSets.getByName("test") {
        kotlin.srcDir("src/sharedTest/kotlin")
    }

    sourceSets.getByName("androidTest") {
        kotlin.srcDir("src/sharedTest/kotlin")
    }

    val keystorePropertiesFile = rootProject.file("keystore.properties")
    val useKeystoreProperties = keystorePropertiesFile.canRead()
    val keystoreProperties = Properties()
    if (useKeystoreProperties) {
        keystoreProperties.load(FileInputStream(keystorePropertiesFile))
    }

    if (useKeystoreProperties) {
        signingConfigs {
            create("release") {
                storeFile = rootProject.file(keystoreProperties["storeFile"]!!)
                storePassword = keystoreProperties["storePassword"] as String
                keyAlias = keystoreProperties["keyAlias"] as String
                keyPassword = keystoreProperties["keyPassword"] as String
                enableV4Signing = true
            }
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "../proguard.flags",
                "../proguard-release.flags",
            )

            if (useKeystoreProperties) {
                signingConfig = signingConfigs.getByName("release")
            }
        }

        getByName("debug") {
            applicationIdSuffix = ".debug"
            resValue("string", "app_name", "Messaging d")
            enableUnitTestCoverage = true
            enableAndroidTestCoverage = true
        }

        create("perf") {
            initWith(getByName("release"))
            applicationIdSuffix = ".debug"
            matchingFallbacks += listOf("release")
            resValue("string", "app_name", "Messaging d")
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    testCoverage {
        jacocoVersion = libs.versions.jacoco.get()
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            all { unitTest ->
                unitTest.jvmArgs(
                    "--add-opens=java.base/java.lang=ALL-UNNAMED",
                    "--add-opens=java.base/java.util=ALL-UNNAMED",
                    "--add-opens=java.base/java.io=ALL-UNNAMED",
                    "--add-opens=java.base/java.net=ALL-UNNAMED",
                    "--add-opens=java.base/java.security=ALL-UNNAMED",
                    "--add-opens=java.base/java.text=ALL-UNNAMED",
                    "--add-opens=java.base/jdk.internal.access=ALL-UNNAMED",
                    "--add-opens=java.desktop/java.awt.font=ALL-UNNAMED",
                    "--add-opens=jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED",
                )
                unitTest.extensions.configure(JacocoTaskExtension::class.java) {
                    isIncludeNoLocationClasses = true
                    excludes = listOf("jdk.internal.*")
                }
            }
        }
    }

    lint {
        abortOnError = false
    }
}

// Layoutlib rejects the mnc00 carrier configs (aapt2 stores MNC 00 as 65535), so screenshot
// tests render with a copy of the resource APK that drops every carrier config (mcc001 is the
// test network).
val screenshotResourceApk = tasks.register<Exec>("stripDebugScreenshotTestCarrierConfigs") {
    val apk = files(tasks.named("packageDebugScreenshotTestForScreenshotTest")).asFileTree
        .matching { include("**/*.ap_") }
    val output = layout.buildDirectory
        .file("intermediates/screenshot_resources/debug/resources.ap_")
    inputs.files(apk)
    outputs.file(output)
    executable = androidComponents.sdkComponents.sdkDirectory.get()
        .file("build-tools/${android.buildToolsVersion}/aapt2").asFile.path
    argumentProviders.add {
        listOf("optimize", "-c", "mcc001", "-o", output.get().asFile.path, apk.singleFile.path)
    }
}

// Registered from onVariants so it runs after the screenshot plugin points the tasks at the full APK.
androidComponents.onVariants(androidComponents.selector().withBuildType("debug")) {
    val apkFile = layout.file(screenshotResourceApk.map { it.outputs.files.singleFile })
    tasks.named<PreviewScreenshotUpdateTask>("updateDebugScreenshotTest") {
        testEngineInput.resourceApkFile.set(apkFile)
    }
    tasks.named<PreviewScreenshotValidationTask>("validateDebugScreenshotTest") {
        testEngineInput.resourceApkFile.set(apkFile)
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.compose)
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.video)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.adaptive)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.hilt.lifecycle.viewmodel.compose)

    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)

    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)

    implementation(libs.androidx.photo.picker)

    implementation(libs.coil.compose)
    implementation(libs.coil.gif)
    implementation(libs.coil.network.okhttp)
    implementation(libs.glide)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    // Hilt 2.61 reads Kotlin metadata with kotlin-metadata-jvm 2.3, which rejects Kotlin 2.5 classes.
    ksp(libs.kotlin.metadata.jvm)

    implementation(libs.guava)

    implementation(libs.kotlinx.collections.immutable)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.core)

    implementation(libs.libphonenumber)

    implementation(project(":lib:platform_frameworks_opt_vcard"))

    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    screenshotTestImplementation(libs.androidx.compose.ui.tooling)
    screenshotTestImplementation(libs.screenshot.validation.api)

    testImplementation(platform(libs.androidx.compose.bom))
    testImplementation(libs.androidx.compose.ui.test.junit4)
    testImplementation(libs.junit4)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockk)
    testImplementation(libs.mockk.agent)
    testImplementation(libs.mockk.android)
    testImplementation(libs.robolectric)
    testImplementation(libs.turbine)

    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.test.espresso.core)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.rules)
    androidTestImplementation(libs.androidx.test.runner)

    androidTestImplementation(libs.mockk)
    androidTestImplementation(libs.mockk.agent)
    androidTestImplementation(libs.mockk.android)
    androidTestImplementation(libs.turbine)
}
