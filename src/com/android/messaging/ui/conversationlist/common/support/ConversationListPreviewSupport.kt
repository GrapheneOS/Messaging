package com.android.messaging.ui.conversationlist.common.support

import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.ui.conversationlist.mapper.conversationListMmsDownloadTitleResId
import com.android.messaging.ui.conversationlist.model.ConversationListAvatarUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListPreviewUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSnippetUiModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

internal const val PREVIEW_TIMESTAMP_MILLIS = 1_806_240_000_000L

internal fun previewConversationListItem(
    conversationId: ConversationId,
    title: String,
    snippetText: String?,
    senderName: String? = null,
    status: ConversationListMessageStatus = ConversationListMessageStatus.Normal,
    preview: ConversationListPreviewUiModel? = null,
    subject: String? = null,
    isOutgoing: Boolean = false,
    isUnread: Boolean = false,
    isGroup: Boolean = false,
    isEnterprise: Boolean = false,
    isMuted: Boolean = false,
    isSnoozed: Boolean = false,
    isPinned: Boolean = false,
    isDraft: Boolean = false,
    isSelected: Boolean = false,
): ConversationListItemUiModel {
    val normalizedDestination = "+3161234${conversationId.value}".takeUnless { isGroup }

    return ConversationListItemUiModel(
        conversationId = conversationId,
        title = title,
        avatar = ConversationListAvatarUiModel(
            uri = null,
            contactId = -1L,
            lookupKey = null,
            normalizedDestination = normalizedDestination,
            isGroup = isGroup,
            canShowContact = !isGroup,
            isContactSaved = false,
        ),
        snippet = ConversationListSnippetUiModel(
            text = snippetText,
            senderName = senderName,
            preview = preview,
            isDraft = isDraft,
        ),
        subject = subject,
        timestampMillis = PREVIEW_TIMESTAMP_MILLIS,
        status = status,
        mmsDownloadTitleResId = conversationListMmsDownloadTitleResId(
            status = status,
            isSecondaryUser = false,
        ),
        isOutgoing = isOutgoing,
        isUnread = isUnread,
        isEnterprise = isEnterprise,
        isMuted = isMuted,
        isSnoozed = isSnoozed,
        isPinned = isPinned,
        isSelected = isSelected,
        isOpened = false,
    )
}

internal fun previewConversationListQuickActions(
    item: ConversationListItemUiModel,
): ConversationListQuickActionsUiModel {
    return ConversationListQuickActionsUiModel(
        subtitle = item.avatar.normalizedDestination,
        canCall = !item.avatar.isGroup,
    )
}

internal fun previewConversationListItems(): ImmutableList<ConversationListItemUiModel> {
    return persistentListOf(
        previewConversationListItem(
            conversationId = ConversationId("1"),
            title = "Jane Doe",
            snippetText = "Are we still on for tomorrow?",
            isUnread = true,
        ),
        previewConversationListItem(
            conversationId = ConversationId("2"),
            title = "Ada Lovelace",
            snippetText = "Sounds good, thanks!",
        ),
        previewConversationListItem(
            conversationId = ConversationId("3"),
            title = "Grace Hopper",
            snippetText = "I was thinking that we could",
            status = ConversationListMessageStatus.Draft,
            isDraft = true,
        ),
        previewConversationListItem(
            conversationId = ConversationId("4"),
            title = "Weekend plans",
            snippetText = "I can bring snacks",
            senderName = "Jane",
            isGroup = true,
            isMuted = true,
        ),
        previewConversationListItem(
            conversationId = ConversationId("5"),
            title = "Marina Silva",
            snippetText = "Did you get my last message?",
            status = ConversationListMessageStatus.Failed(rawTelephonyStatus = 0),
            isOutgoing = true,
        ),
    )
}
