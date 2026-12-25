package com.android.messaging.ui.conversationlist.common.list

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.ui.common.components.horizontalSafeDrawingInsets
import com.android.messaging.ui.common.components.reorder.OverlayReorderAnimationController
import com.android.messaging.ui.conversationlist.common.item.ConversationListItemRow
import com.android.messaging.ui.conversationlist.common.item.ConversationSwipeAction
import com.android.messaging.ui.conversationlist.common.item.ConversationSwipeKind
import com.android.messaging.ui.conversationlist.common.item.SwipeableConversationListItem
import com.android.messaging.ui.conversationlist.common.support.AppearanceAnimationToken
import com.android.messaging.ui.conversationlist.common.support.CONVERSATION_LIST_TEST_TAG
import com.android.messaging.ui.conversationlist.common.support.rememberAppearanceAnimationTokens
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel as Model
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableSet

private const val CONVERSATION_ROW_CONTENT_TYPE = "conversation_row"

private val ItemPlacementSpec = spring(
    dampingRatio = Spring.DampingRatioNoBouncy,
    stiffness = Spring.StiffnessMediumLow,
    visibilityThreshold = IntOffset.VisibilityThreshold,
)

private val ListVerticalSpacing = 2.dp

private val ListContentPadding = 8.dp

@Composable
internal fun ConversationListItems(
    items: ImmutableList<Model>,
    restoredConversationIds: ImmutableSet<ConversationId>,
    listState: LazyListState,
    isSelectionMode: Boolean,
    scaffoldContentPadding: PaddingValues,
    fabBottomReserve: Dp,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>?,
    swipeSpec: ConversationListSwipeSpec,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
    onItemEvent: (ConversationListItemEvent) -> Unit,
) {
    val rowHorizontalInsets = horizontalSafeDrawingInsets()

    val appearanceTokens = rememberAppearanceAnimationTokens(
        items = items,
        listState = listState,
        excludedConversationIds = restoredConversationIds,
    )

    SideEffect {
        pinAnimationController?.updateItems(items)
    }

    KeepViewportStationaryOnPinChange(
        listState = listState,
        items = items,
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag(CONVERSATION_LIST_TEST_TAG),
        state = listState,
        contentPadding = PaddingValues(
            top = ListContentPadding,
            bottom = scaffoldContentPadding.calculateBottomPadding() +
                ListContentPadding +
                fabBottomReserve,
        ),
        verticalArrangement = Arrangement.spacedBy(ListVerticalSpacing),
    ) {
        items(
            items = items,
            key = { item -> item.conversationId.value },
            contentType = { CONVERSATION_ROW_CONTENT_TYPE },
        ) { item ->
            val appearanceAnimationToken = appearanceTokens.tokenFor(item.conversationId)

            ConversationListRow(
                item = item,
                listState = listState,
                isSelectionMode = isSelectionMode,
                horizontalInsets = rowHorizontalInsets,
                appearanceAnimationToken = appearanceAnimationToken,
                pinAnimationController = pinAnimationController,
                onAppearanceAnimationFinished = {
                    if (appearanceAnimationToken != null) {
                        appearanceTokens.onAnimationFinished(
                            conversationId = item.conversationId,
                            token = appearanceAnimationToken,
                        )
                    }
                },
                swipeSpec = swipeSpec,
                resolveQuickActions = resolveQuickActions,
                onItemEvent = onItemEvent,
            )
        }
    }
}

@Composable
private fun LazyItemScope.ConversationListRow(
    item: Model,
    listState: LazyListState,
    isSelectionMode: Boolean,
    horizontalInsets: PaddingValues,
    appearanceAnimationToken: AppearanceAnimationToken?,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>?,
    onAppearanceAnimationFinished: () -> Unit,
    swipeSpec: ConversationListSwipeSpec,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
    onItemEvent: (ConversationListItemEvent) -> Unit,
) {
    val isHiddenByPinAnimation = pinAnimationController?.isItemHidden(item.conversationId) == true

    val startToEndAction = rememberConversationSwipeAction(
        conversationId = item.conversationId,
        kind = swipeSpec.startToEnd,
        onItemEvent = onItemEvent,
    )
    val endToStartAction = rememberConversationSwipeAction(
        conversationId = item.conversationId,
        kind = swipeSpec.endToStart,
        onItemEvent = onItemEvent,
    )

    DisposableEffect(item.conversationId, pinAnimationController) {
        onDispose {
            pinAnimationController?.removeItemCoordinates(item.conversationId)
        }
    }

    SwipeableConversationListItem(
        item = item,
        isSelectionMode = isSelectionMode,
        isInteractionEnabled = !isHiddenByPinAnimation,
        appearanceAnimationToken = appearanceAnimationToken,
        onAppearanceAnimationFinished = onAppearanceAnimationFinished,
        startToEndAction = startToEndAction,
        endToStartAction = endToStartAction,
        backgroundHorizontalInsets = horizontalInsets,
        modifier = Modifier
            .conversationItemAnimation(
                lazyItemScope = this,
                animatePlacement = !isHiddenByPinAnimation,
            )
            .trackPinAnimationBounds(
                listState = listState,
                conversationId = item.conversationId,
                pinAnimationController = pinAnimationController,
            )
            .graphicsLayer {
                alpha = when {
                    isHiddenByPinAnimation -> 0f
                    else -> 1f
                }
            },
    ) {
        ConversationListItemContent(
            item = item,
            isSelectionMode = isSelectionMode,
            horizontalInsets = horizontalInsets,
            resolveQuickActions = resolveQuickActions,
            onItemEvent = onItemEvent,
        )
    }
}

@Composable
private fun ConversationListItemContent(
    item: Model,
    isSelectionMode: Boolean,
    horizontalInsets: PaddingValues,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
    onItemEvent: (ConversationListItemEvent) -> Unit,
) {
    val destination = item.avatar.normalizedDestination

    ConversationListItemRow(
        item = item,
        modifier = Modifier.conversationRowHorizontalPadding(horizontalInsets),
        onClick = {
            onItemEvent(ConversationListItemEvent.Clicked(item.conversationId))
        },
        onLongClick = {
            onItemEvent(ConversationListItemEvent.LongClicked(item.conversationId))
        },
        isSelectionMode = isSelectionMode,
        onAvatarMessageClick = {
            onItemEvent(ConversationListItemEvent.AvatarMessageClicked(item.conversationId))
        },
        onAvatarCallClick = {
            if (destination != null) {
                onItemEvent(ConversationListItemEvent.AvatarCallClicked(destination))
            }
        },
        onAvatarContactClick = {
            onItemEvent(ConversationListItemEvent.AvatarContactClicked(item))
        }.takeIf { item.avatar.canShowContact },
        onAvatarInfoClick = {
            onItemEvent(ConversationListItemEvent.AvatarInfoClicked(item.conversationId))
        },
        resolveQuickActions = { resolveQuickActions(item) },
    )
}

@Composable
private fun rememberConversationSwipeAction(
    conversationId: ConversationId,
    kind: ConversationSwipeKind,
    onItemEvent: (ConversationListItemEvent) -> Unit,
): ConversationSwipeAction {
    return remember(conversationId, kind, onItemEvent) {
        ConversationSwipeAction(
            kind = kind,
            onTrigger = {
                onItemEvent(
                    ConversationListItemEvent.Swiped(
                        conversationId = conversationId,
                        kind = kind,
                    ),
                )
            },
        )
    }
}

internal fun Modifier.conversationRowHorizontalPadding(horizontalInsets: PaddingValues): Modifier {
    return padding(horizontalInsets)
        .padding(horizontal = ListContentPadding)
}

private fun Modifier.trackPinAnimationBounds(
    listState: LazyListState,
    conversationId: ConversationId,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>?,
): Modifier {
    if (pinAnimationController == null) {
        return this
    }

    return onGloballyPositioned { coordinates ->
        pinAnimationController.updateItemCoordinates(
            itemKey = conversationId,
            coordinates = coordinates,
        )

        // Runs for every visible row in every scroll frame, so the rest waits for an animation
        if (!pinAnimationController.isAnimating) {
            return@onGloballyPositioned
        }

        val layoutInfo = listState.layoutInfo
        val physicallyVisibleItems = layoutInfo.visibleItemsInfo.filter { visibleItem ->
            visibleItem.offset < layoutInfo.viewportEndOffset &&
                visibleItem.offset + visibleItem.size > layoutInfo.viewportStartOffset
        }

        val firstVisibleItemIndex = physicallyVisibleItems
            .minOfOrNull { visibleItem -> visibleItem.index }
            ?: listState.firstVisibleItemIndex

        val lastVisibleItemIndex = physicallyVisibleItems
            .maxOfOrNull { visibleItem -> visibleItem.index }
            ?: firstVisibleItemIndex

        pinAnimationController.updateItemBounds(
            itemKey = conversationId,
            boundsInRoot = coordinates.boundsInRoot(),
            isPhysicallyVisible = physicallyVisibleItems.any { visibleItem ->
                visibleItem.key == conversationId.value
            },
            firstVisibleItemIndex = firstVisibleItemIndex,
            lastVisibleItemIndex = lastVisibleItemIndex,
        )
    }
}

@Composable
private fun KeepViewportStationaryOnPinChange(
    listState: LazyListState,
    items: ImmutableList<Model>,
) {
    val previousItemsState = remember { mutableStateOf(items) }

    SideEffect {
        val previousItems = previousItemsState.value
        val firstVisibleConversationId = ConversationId.fromOrNull(
            listState.layoutInfo
                .visibleItemsInfo
                .firstOrNull { visibleItem ->
                    visibleItem.index == listState.firstVisibleItemIndex
                }
                ?.key as? String,
        )

        val scrollRequest = resolvePinChangeScrollRequest(
            previousItems = previousItems,
            currentItems = items,
            firstVisibleConversationId = firstVisibleConversationId,
            firstVisibleItemIndex = listState.firstVisibleItemIndex,
            firstVisibleItemScrollOffset = listState.firstVisibleItemScrollOffset,
        )

        if (scrollRequest != null) {
            listState.requestScrollToItem(
                index = scrollRequest.index,
                scrollOffset = scrollRequest.scrollOffset,
            )
        }

        previousItemsState.value = items
    }
}

internal data class ConversationListScrollRequest(
    val index: Int,
    val scrollOffset: Int,
)

internal fun resolvePinChangeScrollRequest(
    previousItems: List<Model>,
    currentItems: List<Model>,
    firstVisibleConversationId: ConversationId?,
    firstVisibleItemIndex: Int,
    firstVisibleItemScrollOffset: Int,
): ConversationListScrollRequest? {
    val currentItemsById = currentItems.associateBy(Model::conversationId)
    val isAtTop = firstVisibleItemIndex == 0 && firstVisibleItemScrollOffset == 0
    val hasTopConversationChanged = currentItems.firstOrNull()?.conversationId !=
        previousItems.firstOrNull()?.conversationId

    return when {
        isAtTop && hasTopConversationChanged -> {
            ConversationListScrollRequest(
                index = 0,
                scrollOffset = 0,
            )
        }

        !hasPinReorder(previousItems, currentItemsById) -> null

        isAtTop -> {
            ConversationListScrollRequest(
                index = 0,
                scrollOffset = 0,
            )
        }

        else -> resolveAnchorScrollRequest(
            previousItems = previousItems,
            currentItemsById = currentItemsById,
            firstVisibleConversationId = firstVisibleConversationId,
            firstVisibleItemScrollOffset = firstVisibleItemScrollOffset,
        )
    }
}

private fun hasPinReorder(
    previousItems: List<Model>,
    currentItemsById: Map<ConversationId, Model>,
): Boolean {
    val hasSameConversationIds = previousItems.size == currentItemsById.size &&
        previousItems.all { item -> item.conversationId in currentItemsById }

    return hasSameConversationIds && previousItems.any { previousItem ->
        currentItemsById.getValue(previousItem.conversationId).isPinned != previousItem.isPinned
    }
}

private fun resolveAnchorScrollRequest(
    previousItems: List<Model>,
    currentItemsById: Map<ConversationId, Model>,
    firstVisibleConversationId: ConversationId?,
    firstVisibleItemScrollOffset: Int,
): ConversationListScrollRequest? {
    val previousFirstVisibleIndex = previousItems.indexOfFirst { item ->
        item.conversationId == firstVisibleConversationId
    }
    val previousFirstVisibleItem = previousItems.getOrNull(previousFirstVisibleIndex)
    val currentFirstVisibleItem = previousFirstVisibleItem
        ?.let { currentItemsById[it.conversationId] }

    val hasAnchorPinChange = previousFirstVisibleItem != null &&
        currentFirstVisibleItem != null &&
        previousFirstVisibleItem.isPinned != currentFirstVisibleItem.isPinned

    return ConversationListScrollRequest(
        index = previousFirstVisibleIndex,
        scrollOffset = firstVisibleItemScrollOffset,
    ).takeIf { hasAnchorPinChange }
}

private fun Modifier.conversationItemAnimation(
    lazyItemScope: LazyItemScope,
    animatePlacement: Boolean,
): Modifier = with(lazyItemScope) {
    this@conversationItemAnimation
        .animateItem(
            fadeInSpec = null,
            fadeOutSpec = null,
            placementSpec = when {
                animatePlacement -> ItemPlacementSpec
                else -> null
            },
        )
}
