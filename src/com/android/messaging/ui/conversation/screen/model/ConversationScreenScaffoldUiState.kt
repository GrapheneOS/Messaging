package com.android.messaging.ui.conversation.screen.model

import androidx.compose.runtime.Immutable
import com.android.messaging.ui.conversation.composer.model.ConversationSimSelectorUiState
import com.android.messaging.ui.conversation.links.model.ConversationLinkConfirmationUiState
import com.android.messaging.ui.conversation.messages.model.message.ConversationMessagesUiState
import com.android.messaging.ui.conversation.metadata.model.ConversationMetadataUiState

/**
 * The conversation screen around its composer. The composer has a state of its own, which changes
 * with every key typed, so that typing doesn't recompose the rest of the screen.
 */
@Immutable
internal data class ConversationScreenScaffoldUiState(
    val canAddPeople: Boolean = false,
    val canCall: Boolean = false,
    val canArchive: Boolean = false,
    val canUnarchive: Boolean = false,
    val canAddContact: Boolean = false,
    val canDeleteConversation: Boolean = false,
    val isBlocked: Boolean = false,
    val isComposerEditable: Boolean = false,
    val attachmentLimitWarning: ConversationAttachmentLimitWarning? = null,
    val isDeleteConversationConfirmationVisible: Boolean = false,
    val isSubjectDialogVisible: Boolean = false,
    val subjectText: String = "",
    val linkConfirmation: ConversationLinkConfirmationUiState? = null,
    val metadata: ConversationMetadataUiState = ConversationMetadataUiState.Loading,
    val messages: ConversationMessagesUiState = ConversationMessagesUiState.Loading,
    val simSelector: ConversationSimSelectorUiState = ConversationSimSelectorUiState(),
    val selection: ConversationMessageSelectionUiState = ConversationMessageSelectionUiState(),
)
