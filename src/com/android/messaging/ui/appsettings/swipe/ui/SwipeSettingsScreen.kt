package com.android.messaging.ui.appsettings.swipe.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.android.messaging.R
import com.android.messaging.data.appsettings.model.ConversationSwipeOption
import com.android.messaging.data.appsettings.model.ConversationSwipeSettings
import com.android.messaging.ui.appsettings.common.SettingsCategoryHeader
import com.android.messaging.ui.appsettings.common.SettingsListItem
import com.android.messaging.ui.appsettings.common.SettingsTopAppBar
import com.android.messaging.ui.appsettings.general.model.AppSettingsAction as Action
import com.android.messaging.ui.appsettings.general.model.AppSettingsUiState
import com.android.messaging.ui.core.MessagingPreviewTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SwipeSettingsScreen(
    appSettings: AppSettingsUiState,
    onAction: (Action) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            SettingsTopAppBar(
                title = stringResource(R.string.swipe_settings_activity_title),
                onNavigateBack = onNavigateBack,
                scrollBehavior = scrollBehavior,
            )
        },
    ) { contentPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = contentPadding,
        ) {
            conversationListSwipeItems(
                swipeSettings = appSettings.conversationSwipeSettings,
                onAction = onAction,
            )
        }
    }
}

private fun LazyListScope.conversationListSwipeItems(
    swipeSettings: ConversationSwipeSettings,
    onAction: (Action) -> Unit,
) {
    item(key = "conversation_list_swipe_category_header") {
        SettingsCategoryHeader(
            title = stringResource(R.string.conversation_list_swipe_category_pref_title),
        )
    }
    item(key = "conversation_list_swipe_start_to_end_action") {
        SettingsListItem(
            title = stringResource(R.string.swipe_start_to_end_pref_title),
            options = ConversationSwipeOption.entries,
            selectedOption = swipeSettings.startToEnd,
            optionLabel = { stringResource(it.labelRes) },
            onOptionSelected = { onAction(Action.ConversationSwipeStartToEndOptionChanged(it)) },
        )
    }
    item(key = "conversation_list_swipe_end_to_start_action") {
        SettingsListItem(
            title = stringResource(R.string.swipe_end_to_start_pref_title),
            options = ConversationSwipeOption.entries,
            selectedOption = swipeSettings.endToStart,
            optionLabel = { stringResource(it.labelRes) },
            onOptionSelected = { onAction(Action.ConversationSwipeEndToStartOptionChanged(it)) },
        )
    }
}

@get:StringRes
internal val ConversationSwipeOption.labelRes: Int
    get() = when (this) {
        ConversationSwipeOption.ToggleRead -> R.string.swipe_action_toggle_read
        ConversationSwipeOption.Archive -> R.string.action_archive
        ConversationSwipeOption.Delete -> R.string.action_delete
    }

@PreviewLightDark
@Composable
private fun SwipeSettingsScreenPreview() {
    MessagingPreviewTheme {
        SwipeSettingsScreen(
            appSettings = AppSettingsUiState(),
            onAction = {},
            onNavigateBack = {},
        )
    }
}
