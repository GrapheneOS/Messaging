package com.android.messaging.ui.conversationpicker.model

import androidx.compose.runtime.Immutable
import kotlinx.collections.immutable.ImmutableList

@Immutable
internal sealed interface RecentTargetsListEntry {
    val key: String

    /**
     * Takes up no space. A list at rest at the top holds on to its first item, so this one keeps
     * the chats that arrive below it in view. An item without a height only counts as the first
     * one if the list has a top content padding.
     */
    data object TopAnchor : RecentTargetsListEntry {
        override val key: String = "recent_targets_anchor"
    }

    data object Header : RecentTargetsListEntry {
        override val key: String = "recent_targets_header"
    }

    /**
     * The list measures everything on the screen again whenever an item scrolls in or out. With an
     * item per chat that is almost every frame of a fling, so an item holds several chats.
     */
    @Immutable
    data class Group(
        val targets: ImmutableList<TargetUiState>,
        val firstPosition: Int,
        val totalCount: Int,
    ) : RecentTargetsListEntry {
        override val key: String = "recent_targets_group:$firstPosition"
    }

    @Immutable
    data class Toggle(
        val canLoadMore: Boolean,
    ) : RecentTargetsListEntry {
        override val key: String = "recent_targets_toggle"
    }

    data object ContactsPermission : RecentTargetsListEntry {
        override val key: String = "recent_targets_contacts_permission"
    }
}
