package com.android.messaging.ui.conversation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import com.android.messaging.ui.conversation.entry.ConversationEntryScreenModel

internal data class ConversationEntryNavState(
    val model: ConversationEntryScreenModel,
    val isLaunchedFromBubble: Boolean,
    val hasConversationList: Boolean,
    val hasArchivedConversationList: Boolean,
)

@Composable
internal fun ProvideConversationEntryNavState(
    model: ConversationEntryScreenModel,
    isLaunchedFromBubble: Boolean,
    hasConversationList: Boolean,
    hasArchivedConversationList: Boolean,
    content: @Composable () -> Unit,
) {
    val entryNavState = ConversationEntryNavState(
        model = model,
        isLaunchedFromBubble = isLaunchedFromBubble,
        hasConversationList = hasConversationList,
        hasArchivedConversationList = hasArchivedConversationList,
    )

    CompositionLocalProvider(
        LocalConversationEntryNavState provides entryNavState,
    ) {
        content()
    }
}

internal val LocalConversationEntryNavState = compositionLocalOf<ConversationEntryNavState> {
    error("No ConversationEntryNavState was provided")
}
