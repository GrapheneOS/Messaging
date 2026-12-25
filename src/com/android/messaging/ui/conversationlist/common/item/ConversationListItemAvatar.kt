package com.android.messaging.ui.conversationlist.common.item

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import com.android.messaging.R
import com.android.messaging.ui.common.components.participant.ParticipantQuickActionsPopup
import com.android.messaging.ui.common.components.participant.participantAvatarLabel
import com.android.messaging.ui.common.components.participant.participantColorSeed
import com.android.messaging.ui.common.components.selection.SelectionListAvatar
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel

@Composable
internal fun ConversationListItemAvatar(
    item: ConversationListItemUiModel,
    isSelectionMode: Boolean,
    onToggleSelection: () -> Unit,
    onMessageClick: () -> Unit,
    onCallClick: (() -> Unit)?,
    onContactClick: (() -> Unit)?,
    onInfoClick: () -> Unit,
    resolveQuickActions: () -> ConversationListQuickActionsUiModel,
) {
    val fallbackIcon = when {
        item.avatar.isGroup -> Icons.Default.Group
        else -> Icons.Default.Person
    }

    val fallbackLabel = rememberAvatarFallbackLabel(item)

    val colorSeedCode = remember(item.avatar.normalizedDestination) {
        participantColorSeed(normalizedDestination = item.avatar.normalizedDestination)
    }

    var showQuickActions by remember { mutableStateOf(false) }
    var quickActions by remember { mutableStateOf<ConversationListQuickActionsUiModel?>(null) }
    val onAvatarClick = {
        when {
            isSelectionMode -> onToggleSelection()

            else -> {
                quickActions = resolveQuickActions()
                showQuickActions = true
            }
        }
    }
    val avatarContentDescription = stringResource(
        when {
            isSelectionMode -> R.string.conversation_list_toggle_selection
            else -> R.string.conversation_list_show_conversation_actions
        },
        item.title.orEmpty(),
    )

    Box(modifier = Modifier.size(ItemAvatarSize)) {
        SelectionListAvatar(
            avatarUri = item.avatar.uri,
            size = ItemAvatarSize,
            fallbackLabel = fallbackLabel,
            colorSeedCode = colorSeedCode,
            fallbackIcon = fallbackIcon,
            isSelected = item.isSelected,
            modifier = Modifier
                .clip(CircleShape)
                .conversationListAvatarClickSemantics(
                    contentDescription = avatarContentDescription,
                    onClick = onAvatarClick,
                ),
        )

        ConversationListAvatarQuickActions(
            item = item,
            quickActions = quickActions,
            visible = showQuickActions && !isSelectionMode,
            fallbackIcon = fallbackIcon,
            fallbackLabel = fallbackLabel,
            colorSeedCode = colorSeedCode,
            onDismiss = { showQuickActions = false },
            onMessageClick = onMessageClick,
            onCallClick = onCallClick,
            onContactClick = onContactClick,
            onInfoClick = onInfoClick,
        )
    }
}

@Composable
private fun rememberAvatarFallbackLabel(item: ConversationListItemUiModel): String? {
    return remember(item.avatar.isGroup, item.title) {
        when {
            item.avatar.isGroup -> null
            else -> participantAvatarLabel(source = item.title)
        }
    }
}

private fun Modifier.conversationListAvatarClickSemantics(
    contentDescription: String,
    onClick: () -> Unit,
): Modifier {
    return clickable(onClick = onClick)
        .clearAndSetSemantics {
            this.contentDescription = contentDescription
            role = Role.Button
            onClick(label = contentDescription) {
                onClick()
                true
            }
        }
}

@Composable
private fun ConversationListAvatarQuickActions(
    item: ConversationListItemUiModel,
    quickActions: ConversationListQuickActionsUiModel?,
    visible: Boolean,
    fallbackIcon: ImageVector,
    fallbackLabel: String?,
    colorSeedCode: String?,
    onDismiss: () -> Unit,
    onMessageClick: () -> Unit,
    onCallClick: (() -> Unit)?,
    onContactClick: (() -> Unit)?,
    onInfoClick: () -> Unit,
) {
    ParticipantQuickActionsPopup(
        visible = visible,
        avatarUri = item.avatar.uri,
        displayName = item.title.orEmpty(),
        subtitle = quickActions?.subtitle,
        fallbackIcon = fallbackIcon,
        fallbackLabel = fallbackLabel,
        colorSeedCode = colorSeedCode,
        onDismiss = onDismiss,
        onMessageClick = {
            onMessageClick()
            onDismiss()
        },
        onCallClick = {
            onCallClick?.invoke()
            onDismiss()
        }.takeIf { quickActions?.canCall == true && onCallClick != null },
        onContactClick = {
            onContactClick?.invoke()
            onDismiss()
        }.takeIf { item.avatar.canShowContact && onContactClick != null },
        onInfoClick = {
            onInfoClick()
            onDismiss()
        },
        isContactSaved = item.avatar.isContactSaved,
    )
}
