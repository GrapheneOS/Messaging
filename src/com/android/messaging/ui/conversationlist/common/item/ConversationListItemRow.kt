package com.android.messaging.ui.conversationlist.common.item

import android.text.format.DateUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.NotificationsPaused
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.ui.common.components.TwoLineListItem
import com.android.messaging.ui.common.text.highlightedText
import com.android.messaging.ui.conversationlist.common.pane.listPaneHighlightedItemColor
import com.android.messaging.ui.conversationlist.common.support.conversationListItemTestTag
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.common.support.previewConversationListQuickActions
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListPreviewUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.core.MessagingPreviewColumn
import com.android.messaging.util.Dates
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
internal fun ConversationListItemRow(
    item: ConversationListItemUiModel,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)?,
    resolveQuickActions: () -> ConversationListQuickActionsUiModel,
    modifier: Modifier = Modifier,
    titleMatchRanges: ImmutableList<IntRange> = persistentListOf(),
    isArchivedBadgeVisible: Boolean = false,
    isSelectionMode: Boolean = false,
    onAvatarMessageClick: () -> Unit = {},
    onAvatarCallClick: (() -> Unit)? = null,
    onAvatarContactClick: (() -> Unit)? = null,
    onAvatarInfoClick: () -> Unit = {},
) {
    val time = remember(item.timestampMillis, item.status) {
        conversationListItemTime(timestampMillis = item.timestampMillis)
    }

    TwoLineListItem(
        onClick = onClick,
        leadingContent = {
            ConversationListItemAvatar(
                item = item,
                isSelectionMode = isSelectionMode,
                onToggleSelection = onClick,
                onMessageClick = onAvatarMessageClick,
                onCallClick = onAvatarCallClick,
                onContactClick = onAvatarContactClick,
                onInfoClick = onAvatarInfoClick,
                resolveQuickActions = resolveQuickActions,
            )
        },
        titleContent = {
            ConversationListItemHeader(
                item = item,
                time = time.label,
                titleMatchRanges = titleMatchRanges,
                isArchivedBadgeVisible = isArchivedBadgeVisible,
            )
        },
        modifier = modifier.testTag(
            tag = conversationListItemTestTag(item.conversationId),
        ),
        onLongClick = onLongClick,
        color = itemContainerColor(item),
        contentDescription = conversationListItemContentDescription(
            item = item,
            time = time.contentDescription,
            isArchivedBadgeVisible = isArchivedBadgeVisible,
        ),
        keepLeadingContentAccessible = true,
        subtitleContent = {
            ConversationListItemBody(item)
        },
    )
}

private data class ConversationListItemTime(
    val label: String,
    val contentDescription: String,
)

/** The two texts differ only in how they name a weekday, so an older time is formatted once. */
private fun conversationListItemTime(timestampMillis: Long): ConversationListItemTime {
    val label = Dates.getConversationTimeString(timestampMillis).toString()
    val isOlderThanWeek =
        System.currentTimeMillis() - timestampMillis >= DateUtils.WEEK_IN_MILLIS

    return ConversationListItemTime(
        label = label,
        contentDescription = when {
            isOlderThanWeek -> label
            else -> Dates.getConversationContentDescriptionTimeString(timestampMillis).toString()
        },
    )
}

@Composable
private fun ConversationListItemHeader(
    item: ConversationListItemUiModel,
    time: String,
    titleMatchRanges: ImmutableList<IntRange>,
    isArchivedBadgeVisible: Boolean,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(ItemHeaderSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(ItemBadgeSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier.weight(
                    weight = 1f,
                    fill = false,
                ),
                text = highlightedText(
                    text = item.title.orEmpty(),
                    matchRanges = titleMatchRanges,
                ),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = itemUnreadFontWeight(item),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            ConversationListItemBadges(
                item = item,
                isArchivedBadgeVisible = isArchivedBadgeVisible,
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(ItemBadgeSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ConversationListItemStatusLabel(
                item = item,
                time = time,
            )

            if (item.isUnread) {
                ConversationListItemStatusDot(color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun ConversationListItemBadges(
    item: ConversationListItemUiModel,
    isArchivedBadgeVisible: Boolean,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(ItemBadgeSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (item.isEnterprise) {
            ConversationListItemBadgeIcon(Icons.Default.Work)
        }

        when {
            item.isMuted -> ConversationListItemBadgeIcon(Icons.Default.NotificationsOff)
            item.isSnoozed -> ConversationListItemBadgeIcon(Icons.Default.NotificationsPaused)
        }

        if (item.isPinned) {
            ConversationListItemBadgeIcon(Icons.Default.PushPin)
        }

        if (isArchivedBadgeVisible) {
            ConversationListItemBadgeIcon(Icons.Default.Archive)
        }
    }
}

@Composable
private fun ConversationListItemBody(item: ConversationListItemUiModel) {
    item.subject?.let { subject ->
        Text(
            text = subject,
            style = MaterialTheme.typography.titleSmall,
            color = itemSnippetColor(item),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }

    itemSnippetText(item)?.let { snippetText ->
        ConversationListItemSnippet(
            item = item,
            text = snippetText,
            fontWeight = itemUnreadFontWeight(item),
            fontStyle = FontStyle.Italic.takeIf { item.snippet.isDraft },
            color = itemSnippetColor(item),
        )
    }
}

@Composable
private fun ConversationListItemStatusDot(
    color: Color,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(ItemStatusDotSize)
            .clip(CircleShape)
            .background(color),
    )
}

@Composable
private fun ConversationListItemBadgeIcon(icon: ImageVector) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier.size(ItemBadgeIconSize),
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Composable
private fun ConversationListItemStatusLabel(
    item: ConversationListItemUiModel,
    time: String,
) {
    val text = when {
        item.status.isDraftOrUnknown() -> {
            stringResource(R.string.conversation_list_item_view_draft_message)
        }

        item.status == ConversationListMessageStatus.Sending -> {
            stringResource(R.string.message_status_sending)
        }

        else -> time
    }

    val color = when {
        item.isUnread -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontStyle = FontStyle.Italic.takeIf { item.snippet.isDraft },
        color = color,
        maxLines = 1,
    )
}

@Composable
private fun itemSnippetText(item: ConversationListItemUiModel): String? {
    val snippetText = item.mmsDownloadTitleResId?.let { stringResource(it) }
        ?: item.snippet.text?.takeIf(String::isNotBlank)

    if (snippetText != null) {
        val senderName = item.snippet.senderName?.takeIf(String::isNotBlank)

        return when {
            item.avatar.isGroup && !item.isOutgoing && senderName != null -> {
                "$senderName: $snippetText"
            }

            else -> snippetText
        }
    }

    return item.snippet.preview?.let { preview ->
        stringResource(preview.snippetLabelResId())
    }
}

@Composable
private fun itemContainerColor(item: ConversationListItemUiModel): Color {
    val isHighlighted = item.isSelected || item.isOpened

    return when {
        isHighlighted -> listPaneHighlightedItemColor()
        else -> MaterialTheme.colorScheme.background
    }
}

private fun itemUnreadFontWeight(item: ConversationListItemUiModel): FontWeight {
    return when {
        item.isUnread -> FontWeight.Bold
        else -> FontWeight.Normal
    }
}

@Composable
private fun itemSnippetColor(item: ConversationListItemUiModel): Color {
    return when {
        item.status is ConversationListMessageStatus.Error -> MaterialTheme.colorScheme.error
        item.isUnread -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
}

private fun ConversationListMessageStatus.isDraftOrUnknown(): Boolean {
    return this == ConversationListMessageStatus.Draft ||
        this == ConversationListMessageStatus.Unknown
}

@PreviewLightDark
@Composable
private fun ConversationListItemRowPreview() {
    MessagingPreviewColumn {
        Column(verticalArrangement = Arrangement.spacedBy(space = 2.dp)) {
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("unread"),
                    title = "Jane Doe",
                    snippetText = "Are we still on for tomorrow?",
                    isUnread = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("read"),
                    title = "Ada Lovelace",
                    snippetText = "Sounds good, thanks!",
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("draft"),
                    title = "Grace Hopper",
                    snippetText = "I was thinking that we could",
                    status = ConversationListMessageStatus.Draft,
                    isDraft = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("sending"),
                    title = "Amelia Brown",
                    snippetText = "On my way!",
                    status = ConversationListMessageStatus.Sending,
                    isOutgoing = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("failed"),
                    title = "Marina Silva",
                    snippetText = "Did you get my last message?",
                    status = ConversationListMessageStatus.Failed(rawTelephonyStatus = 0),
                    isOutgoing = true,
                ),
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ConversationListItemRowBadgesPreview() {
    MessagingPreviewColumn {
        Column(verticalArrangement = Arrangement.spacedBy(space = 2.dp)) {
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("muted_group"),
                    title = "Weekend plans",
                    snippetText = "Jane: I can bring snacks",
                    isGroup = true,
                    isMuted = true,
                    isUnread = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("snoozed"),
                    title = "Liam Carter",
                    snippetText = "Let's catch up later",
                    isSnoozed = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("enterprise"),
                    title = "Alex Appleseed",
                    snippetText = "The report is ready for review",
                    isEnterprise = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("selected"),
                    title = "Brian Cohen",
                    snippetText = "Happy birthday!",
                    isSelected = true,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("subject"),
                    title = "Maria Tamm",
                    snippetText = "Check out the details below",
                    subject = "Meeting agenda",
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("audio"),
                    title = "Sara Lindberg",
                    snippetText = null,
                    preview = ConversationListPreviewUiModel.Audio,
                ),
            )
            PreviewConversationListItemRow(
                item = previewConversationListItem(
                    conversationId = ConversationId("picture"),
                    title = "Tomas Kask",
                    snippetText = null,
                    isUnread = true,
                    preview = ConversationListPreviewUiModel.Image(
                        contentUri = "content://preview/image",
                        contentType = "image/jpeg",
                    ),
                ),
            )
        }
    }
}

@Composable
private fun PreviewConversationListItemRow(item: ConversationListItemUiModel) {
    ConversationListItemRow(
        item = item,
        onClick = {},
        onLongClick = {},
        resolveQuickActions = { previewConversationListQuickActions(item = item) },
    )
}
