package com.android.messaging.ui.conversationpicker

import com.android.messaging.ui.conversationpicker.model.RecentTargetsListEntry
import com.android.messaging.ui.conversationpicker.model.RecentTargetsPlace
import com.android.messaging.ui.conversationpicker.model.RecentTargetsUiState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

private const val RECENT_TARGETS_GROUP_SIZE = 5

internal fun recentTargetsListEntries(
    recent: RecentTargetsUiState,
    hasContactsPermission: Boolean,
): ImmutableList<RecentTargetsListEntry> {
    val targets = recent.targets
    val entries = persistentListOf<RecentTargetsListEntry>().builder()

    entries.add(RecentTargetsListEntry.TopAnchor)

    if (targets.isNotEmpty()) {
        entries.add(RecentTargetsListEntry.Header)
    }

    targets
        .chunked(size = RECENT_TARGETS_GROUP_SIZE)
        .forEachIndexed { index, groupTargets ->
            entries.add(
                RecentTargetsListEntry.Group(
                    targets = groupTargets.toImmutableList(),
                    firstPosition = index * RECENT_TARGETS_GROUP_SIZE,
                    totalCount = targets.size,
                ),
            )
        }

    if (recent.canLoadMore || recent.canCollapse) {
        entries.add(RecentTargetsListEntry.Toggle(canLoadMore = recent.canLoadMore))
    }

    if (!hasContactsPermission) {
        entries.add(RecentTargetsListEntry.ContactsPermission)
    }

    return entries.build()
}

/**
 * Where to scroll when the entries change, or null if the list ends up in the right place itself.
 *
 * The list holds on to its first visible entry. That is wrong for the show more button, because
 * the chats it adds go above it, and for a group, because the chats in it change.
 */
internal fun recentTargetsPlaceAfterChange(
    previousEntries: ImmutableList<RecentTargetsListEntry>,
    entries: ImmutableList<RecentTargetsListEntry>,
    previousPlace: RecentTargetsPlace,
    firstVisibleHeight: Int,
): RecentTargetsPlace? {
    return when (val firstVisibleEntry = previousEntries.getOrNull(previousPlace.index)) {
        is RecentTargetsListEntry.Toggle -> {
            previousPlace.takeIf { entries.size > previousEntries.size }
        }

        is RecentTargetsListEntry.Group -> {
            placeOfTopmostChat(
                group = firstVisibleEntry,
                previousTargetKeys = previousEntries.targetKeys(),
                targetKeys = entries.targetKeys(),
                previousPlace = previousPlace,
                rowHeight = firstVisibleHeight / firstVisibleEntry.targets.size,
            )
        }

        else -> null
    }
}

private fun placeOfTopmostChat(
    group: RecentTargetsListEntry.Group,
    previousTargetKeys: List<String>,
    targetKeys: List<String>,
    previousPlace: RecentTargetsPlace,
    rowHeight: Int,
): RecentTargetsPlace? {
    val row = (previousPlace.scrollOffset / rowHeight).coerceAtMost(group.targets.lastIndex)
    val previousPosition = group.firstPosition + row
    val position = targetKeys.indexOf(previousTargetKeys[previousPosition])
    val positionOfChatAbove = when (previousPosition) {
        0 -> -1
        else -> targetKeys.indexOf(previousTargetKeys[previousPosition - 1])
    }

    // A chat moves to the front with a new message, and the list shouldn't jump there with it.
    val isFollowed = position != previousPosition && position > positionOfChatAbove

    return when {
        isFollowed -> {
            val groupShift = (position - group.firstPosition).floorDiv(RECENT_TARGETS_GROUP_SIZE)
            val rowShift = position % RECENT_TARGETS_GROUP_SIZE - row

            RecentTargetsPlace(
                index = previousPlace.index + groupShift,
                scrollOffset = previousPlace.scrollOffset + rowShift * rowHeight,
            )
        }

        else -> null
    }
}

private fun List<RecentTargetsListEntry>.targetKeys(): List<String> {
    return filterIsInstance<RecentTargetsListEntry.Group>()
        .flatMap { group -> group.targets }
        .map { target -> target.key }
}
