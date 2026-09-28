package com.android.messaging.ui.conversationlist.chats.model

import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationsettings.model.SnoozeOption
import com.android.messaging.ui.conversationlist.model.ConversationListAvatarUiModel
import kotlinx.collections.immutable.ImmutableList

internal sealed interface ConversationListAction {

    sealed interface ConfirmationAction : ConversationListAction

    sealed interface LifecycleAction : ConversationListAction

    sealed interface ListAction : ConversationListAction

    sealed interface NavigationAction : ConversationListAction

    sealed interface SelectionAction : ConversationListAction

    sealed interface SnackbarAction : ConversationListAction

    sealed interface PaneStateAction : ConversationListAction

    sealed interface SearchAction : ConversationListAction

    // region ConfirmationAction
    data class BlockConfirmed(
        val conversationId: ConversationId,
        val destination: String,
    ) : ConfirmationAction

    data class DeleteConfirmed(
        val conversationIds: ImmutableList<ConversationId>,
    ) : ConfirmationAction
    // endregion

    // region SnackbarAction
    data class ArchiveUndoClicked(
        val conversationIds: ImmutableList<ConversationId>,
        val pinnedConversationIds: ImmutableList<ConversationId>,
        val isArchived: Boolean,
    ) : SnackbarAction

    data class ArchiveSnackbarDismissed(
        val conversationIds: ImmutableList<ConversationId>,
    ) : SnackbarAction

    data class BlockUndoClicked(
        val conversationId: ConversationId,
        val destination: String,
        val wasPinned: Boolean,
    ) : SnackbarAction
    // endregion

    // region LifecycleAction
    data object ScreenResumed : LifecycleAction
    data object ScreenPaused : LifecycleAction
    // endregion

    // region ListAction
    data class ConversationClicked(
        val conversationId: ConversationId,
    ) : ListAction

    data class ConversationLongClicked(
        val conversationId: ConversationId,
    ) : ListAction

    data class NewestConversationVisibilityChanged(
        val isVisible: Boolean,
    ) : ListAction

    data class AvatarMessageClicked(
        val conversationId: ConversationId,
    ) : ListAction

    data class AvatarCallClicked(
        val destination: String,
    ) : ListAction

    data class AvatarContactClicked(
        val avatar: ConversationListAvatarUiModel,
    ) : ListAction

    data class AvatarInfoClicked(
        val conversationId: ConversationId,
    ) : ListAction

    data class ConversationSwipedToArchive(
        val conversationId: ConversationId,
    ) : ListAction

    data class ConversationSwipedToToggleRead(
        val conversationId: ConversationId,
    ) : ListAction

    data class ConversationSwipedToDelete(
        val conversationId: ConversationId,
    ) : ListAction
    // endregion

    // region NavigationAction
    data object ArchivedConversationsClicked : NavigationAction
    data object BlockedParticipantsClicked : NavigationAction
    data object DebugOptionsClicked : NavigationAction
    data object ScrollToTopClicked : NavigationAction
    data object SettingsClicked : NavigationAction
    data object StartChatClicked : NavigationAction
    // endregion

    // region SelectionAction
    data object AddContactClicked : SelectionAction
    data object ArchiveClicked : SelectionAction
    data object BlockClicked : SelectionAction
    data object DeleteClicked : SelectionAction
    data object MarkReadClicked : SelectionAction
    data object MarkUnreadClicked : SelectionAction
    data object PinClicked : SelectionAction
    data object SelectAllClicked : SelectionAction
    data object SelectionCleared : SelectionAction
    data object UnpinClicked : SelectionAction
    data object UnsnoozeClicked : SelectionAction

    data class SnoozeOptionSelected(
        val option: SnoozeOption,
    ) : SelectionAction

    data class PinAnimationPrepared(
        val conversationIds: ImmutableList<ConversationId>,
        val isPinned: Boolean,
    ) : SelectionAction
    // endregion

    // region PaneStateAction
    data class OpenedConversationChanged(
        val conversationId: ConversationId?,
    ) : PaneStateAction
    // endregion

    // region SearchAction
    data object SearchClicked : SearchAction
    data object SearchClosed : SearchAction

    data class SearchQueryChanged(
        val query: String,
    ) : SearchAction

    data class SearchConversationClicked(
        val conversationId: ConversationId,
    ) : SearchAction
    // endregion
}
