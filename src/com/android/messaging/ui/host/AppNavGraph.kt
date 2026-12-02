package com.android.messaging.ui.host

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.scene.SceneStrategy
import com.android.messaging.domain.onboarding.usecase.SelfPhoneNumberPermissionPrompt
import com.android.messaging.ui.conversation.entry.ConversationEntryScreenModel
import com.android.messaging.ui.conversation.navigation.ProvideConversationEntryNavState
import com.android.messaging.ui.conversationlist.navigation.ArchivedConversationListNavKey
import com.android.messaging.ui.conversationlist.navigation.ConversationListNavKey
import com.android.messaging.ui.navigation.AppNavDisplay
import com.android.messaging.ui.navigation.LocalNavigator
import com.android.messaging.ui.navigation.NavigationReducer
import com.android.messaging.ui.navigation.NavigationReducerImpl
import com.android.messaging.ui.navigation.rememberAppBackStack
import com.android.messaging.ui.navigation.rememberAppSceneStrategies
import com.android.messaging.ui.navigation.rememberNavigator
import kotlinx.coroutines.flow.Flow

@Composable
internal fun AppNavGraph(
    startDestinations: List<NavKey>,
    isLaunchedFromBubble: Boolean,
    additionalSceneStrategies: List<SceneStrategy<NavKey>>,
    showsTwoPanes: Boolean,
    launchDestinations: Flow<List<NavKey>>,
    shouldShowOnboarding: () -> Boolean,
    selfPhoneNumberPermissionPrompt: SelfPhoneNumberPermissionPrompt,
    onAppResumed: () -> Unit,
    onFinish: () -> Unit,
    conversationEntryModel: ConversationEntryScreenModel,
    deviceOwnerSmsBlockModel: DeviceOwnerSmsBlockModel,
    modifier: Modifier = Modifier,
    navigationReducer: NavigationReducer = defaultNavigationReducer,
) {
    val backStack = rememberAppBackStack(startDestinations = startDestinations)
    val navigator = rememberNavigator(
        backStack = backStack,
        navigationReducer = navigationReducer,
        onFinish = onFinish,
    )
    val entryProvider = remember { appNavEntryProvider() }
    // A shortcut or bubble host has no inbox until forwarding resets the stack to one.
    val hasConversationList by remember(backStack) {
        derivedStateOf { ConversationListNavKey in backStack }
    }
    val hasArchivedConversationList by remember(backStack) {
        derivedStateOf { ArchivedConversationListNavKey in backStack }
    }

    AppResumeEffect(
        backStack = backStack,
        navigator = navigator,
        shouldShowOnboarding = shouldShowOnboarding,
        onAppResumed = onAppResumed,
    )

    DeviceOwnerSmsBlock(model = deviceOwnerSmsBlockModel)

    SelfPhoneNumberPermissionEffect(
        backStack = backStack,
        shouldShowOnboarding = shouldShowOnboarding,
        selfPhoneNumberPermissionPrompt = selfPhoneNumberPermissionPrompt,
    )

    AppNavLaunchEffects(
        launchDestinations = launchDestinations,
        onResetBackStack = navigator::reset,
    )

    CompositionLocalProvider(LocalNavigator provides navigator) {
        ProvideConversationEntryNavState(
            model = conversationEntryModel,
            isLaunchedFromBubble = isLaunchedFromBubble,
            hasConversationList = hasConversationList,
            hasArchivedConversationList = hasArchivedConversationList,
        ) {
            AppNavDisplay(
                backStack = backStack,
                entryProvider = entryProvider,
                onBack = navigator::back,
                sceneStrategies = rememberAppSceneStrategies(
                    additionalStrategies = additionalSceneStrategies,
                ),
                showsTwoPanes = showsTwoPanes,
                modifier = modifier,
            )
        }
    }
}

@Composable
internal fun AppNavLaunchEffects(
    launchDestinations: Flow<List<NavKey>>,
    onResetBackStack: (List<NavKey>) -> Unit,
) {
    LaunchedEffect(launchDestinations) {
        launchDestinations.collect(onResetBackStack)
    }
}

private val defaultNavigationReducer: NavigationReducer = NavigationReducerImpl()
