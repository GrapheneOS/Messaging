package com.android.messaging.ui.conversationpicker.host.share

import com.android.messaging.testutil.androidManifestDocument
import com.android.messaging.testutil.elementsByTagName
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Document
import org.w3c.dom.Element

internal class ShareIntentManifestTest {

    private val shareActions = setOf(
        "android.intent.action.SEND",
        "android.intent.action.SEND_MULTIPLE",
    )

    private val manifest: Document by lazy { androidManifestDocument() }

    @Test
    fun shareEntryPoints_requireTheCallerToHaveReadAccessToSharedContentUris() {
        val shareHostNames = shareEntryPoints().map { element -> element.hostActivityName() }

        assertTrue("Expected at least one share entry point", shareHostNames.isNotEmpty())
        shareHostNames.forEach { hostName ->
            val host = manifest.elementsByTagName(tagName = "activity").single { element ->
                element.getAttribute("android:name") == hostName
            }

            assertEquals(
                "$hostName must set android:requireContentUriPermissionFromCaller",
                "read",
                host.getAttribute("android:requireContentUriPermissionFromCaller"),
            )
        }
    }

    private fun shareEntryPoints(): List<Element> {
        val components = manifest.elementsByTagName(tagName = "activity") +
            manifest.elementsByTagName(tagName = "activity-alias")

        return components.filter { element ->
            element.elementsByTagName(tagName = "action").any { action ->
                action.getAttribute("android:name") in shareActions
            }
        }
    }

    private fun Element.hostActivityName(): String {
        return getAttribute("android:targetActivity").ifEmpty { getAttribute("android:name") }
    }
}
