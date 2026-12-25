package com.android.messaging.ui.conversationpicker

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.messaging.R
import com.android.messaging.ui.common.components.selection.SelectionListItemTokens
import com.android.messaging.ui.conversationpicker.common.SectionHeader
import com.android.messaging.ui.conversationpicker.common.TargetItem
import com.android.messaging.ui.conversationpicker.model.ConversationPickerAction as Action
import com.android.messaging.ui.conversationpicker.model.RecentTargetsListEntry
import com.android.messaging.ui.conversationpicker.model.RecentTargetsPlace
import com.android.messaging.ui.conversationpicker.model.RecentTargetsUiState
import com.android.messaging.ui.conversationpicker.model.TargetUiState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableSet

private val PermissionCardTopPadding = 8.dp
private val RecentTargetItemBottomPadding = 2.dp

@Composable
internal fun rememberRecentTargetsListEntries(
    recent: RecentTargetsUiState,
    hasContactsPermission: Boolean,
): ImmutableList<RecentTargetsListEntry> {
    return remember(recent, hasContactsPermission) {
        recentTargetsListEntries(
            recent = recent,
            hasContactsPermission = hasContactsPermission,
        )
    }
}

@Composable
internal fun KeepPlaceWhenRecentTargetsChange(
    listState: LazyListState,
    entries: ImmutableList<RecentTargetsListEntry>,
) {
    val previousEntriesState = remember { mutableStateOf(value = entries) }

    SideEffect {
        val previousEntries = previousEntriesState.value

        if (entries !== previousEntries) {
            previousEntriesState.value = entries
            listState.keepPlace(previousEntries = previousEntries, entries = entries)
        }
    }
}

private fun LazyListState.keepPlace(
    previousEntries: ImmutableList<RecentTargetsListEntry>,
    entries: ImmutableList<RecentTargetsListEntry>,
) {
    val firstVisibleEntry = previousEntries.getOrNull(firstVisibleItemIndex)
    val firstVisibleItem = layoutInfo.visibleItemsInfo
        .firstOrNull { item -> item.index == firstVisibleItemIndex }

    // A request stops the scroll, while chats that shift by a row during a scroll go unnoticed.
    val isLeftAlone = isScrollInProgress && firstVisibleEntry is RecentTargetsListEntry.Group

    if (firstVisibleItem == null || isLeftAlone) {
        return
    }

    recentTargetsPlaceAfterChange(
        previousEntries = previousEntries,
        entries = entries,
        previousPlace = RecentTargetsPlace(
            index = firstVisibleItemIndex,
            scrollOffset = firstVisibleItemScrollOffset,
        ),
        firstVisibleHeight = firstVisibleItem.size,
    )?.let { place ->
        requestScrollToItem(index = place.index, scrollOffset = place.scrollOffset)
    }
}

internal fun LazyListScope.recentTargetsItems(
    entries: ImmutableList<RecentTargetsListEntry>,
    selectedIds: ImmutableSet<String>,
    inSelectionMode: Boolean,
    allowMultiSelect: Boolean,
    onAction: (Action) -> Unit,
    onGrantContactsPermission: () -> Unit,
    @StringRes recentConversationsTitle: Int,
    animateChanges: Boolean = false,
) {
    items(
        items = entries,
        key = { entry -> entry.key },
        contentType = { entry -> entry::class },
    ) { entry ->
        val itemModifier = when {
            !animateChanges -> Modifier

            // In a search, chats that slide or fade away would cross the ones that replace them.
            entry is RecentTargetsListEntry.Group -> {
                Modifier.animateItem(placementSpec = null, fadeOutSpec = null)
            }

            else -> Modifier.animateItem()
        }

        when (entry) {
            RecentTargetsListEntry.TopAnchor -> Unit

            RecentTargetsListEntry.Header -> {
                SectionHeader(
                    text = stringResource(id = recentConversationsTitle),
                    modifier = itemModifier,
                )
            }

            is RecentTargetsListEntry.Group -> {
                RecentTargetGroup(
                    entry = entry,
                    selectedIds = selectedIds,
                    inSelectionMode = inSelectionMode,
                    allowMultiSelect = allowMultiSelect,
                    onAction = onAction,
                    modifier = itemModifier,
                )
            }

            is RecentTargetsListEntry.Toggle -> {
                RecentTargetsToggle(
                    canLoadMore = entry.canLoadMore,
                    onAction = onAction,
                    modifier = itemModifier,
                )
            }

            RecentTargetsListEntry.ContactsPermission -> {
                ContactsPermissionCard(
                    onGrant = onGrantContactsPermission,
                    modifier = itemModifier.padding(top = PermissionCardTopPadding),
                )
            }
        }
    }
}

@Composable
private fun RecentTargetGroup(
    entry: RecentTargetsListEntry.Group,
    selectedIds: ImmutableSet<String>,
    inSelectionMode: Boolean,
    allowMultiSelect: Boolean,
    onAction: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        entry.targets.forEachIndexed { index, target ->
            key(target.key) {
                RecentTargetRow(
                    target = target,
                    position = entry.firstPosition + index,
                    totalCount = entry.totalCount,
                    isSelected = target.selectionId in selectedIds,
                    inSelectionMode = inSelectionMode,
                    allowMultiSelect = allowMultiSelect,
                    onAction = onAction,
                )
            }
        }
    }
}

@Composable
private fun RecentTargetRow(
    target: TargetUiState,
    position: Int,
    totalCount: Int,
    isSelected: Boolean,
    inSelectionMode: Boolean,
    allowMultiSelect: Boolean,
    onAction: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    val bottomPadding = when {
        position == totalCount - 1 -> 0.dp
        else -> RecentTargetItemBottomPadding
    }

    TargetItem(
        modifier = modifier.padding(bottom = bottomPadding),
        target = target,
        isSelected = isSelected,
        onClick = {
            val action = when {
                inSelectionMode -> Action.SelectionToggled(target)
                else -> Action.TargetClicked(target)
            }
            onAction(action)
        },
        onLongClick = {
            onAction(Action.SelectionToggled(target))
        }.takeIf { allowMultiSelect },
        shape = SelectionListItemTokens.shape(
            index = position,
            totalCount = totalCount,
        ),
    )
}

@Composable
private fun RecentTargetsToggle(
    canLoadMore: Boolean,
    onAction: (Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    TextButton(
        onClick = {
            val action = when {
                canLoadMore -> Action.LoadMoreRecent
                else -> Action.CollapseRecent
            }
            onAction(action)
        },
        modifier = modifier.fillMaxWidth(),
    ) {
        val textRes = when {
            canLoadMore -> R.string.share_recent_show_more_action
            else -> R.string.share_recent_show_less_action
        }

        Text(text = stringResource(textRes))
    }
}
