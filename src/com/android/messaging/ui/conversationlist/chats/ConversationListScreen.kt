package com.android.messaging.ui.conversationlist.chats

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.ui.common.components.contentSurfaceShape
import com.android.messaging.ui.common.components.horizontalSafeDrawingInsets
import com.android.messaging.ui.common.components.reorder.OverlayReorderAnimation
import com.android.messaging.ui.common.components.reorder.OverlayReorderAnimationController
import com.android.messaging.ui.common.components.reorder.rememberOverlayReorderAnimationController
import com.android.messaging.ui.common.components.snackbar.MessagingSnackbarHost
import com.android.messaging.ui.conversationlist.chats.model.ConversationListAction as Action
import com.android.messaging.ui.conversationlist.chats.model.ConversationListEffect as Effect
import com.android.messaging.ui.conversationlist.chats.model.ConversationListUiState as State
import com.android.messaging.ui.conversationlist.common.item.ConversationListItemRow
import com.android.messaging.ui.conversationlist.common.list.conversationRowHorizontalPadding
import com.android.messaging.ui.conversationlist.common.pane.listPaneContentColor
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItems
import com.android.messaging.ui.conversationlist.common.support.previewConversationListQuickActions
import com.android.messaging.ui.conversationlist.model.ConversationListContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel as Model
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.core.MessagingPreviewTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

private val FabBottomReserve = 72.dp

@Composable
internal fun ConversationListScreen(
    screenModel: ConversationListScreenModel,
    effectHandler: ConversationListEffectHandler,
    navigation: ConversationListNavigationCallbacks,
    openedConversationId: ConversationId?,
    modifier: Modifier = Modifier,
) {
    val uiState by screenModel.uiState.collectAsStateWithLifecycle()

    val listState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }
    val pinAnimationController = rememberOverlayReorderAnimationController(
        key = Model::conversationId,
        isSettled = { item, anchorToTop -> item.isPinned == anchorToTop },
    )

    var pendingDelete by remember { mutableStateOf(false) }
    var pendingBlockConversationId by remember { mutableStateOf<ConversationId?>(null) }
    var pendingBlockDestination by remember { mutableStateOf<String?>(null) }
    var pendingSnooze by remember { mutableStateOf(false) }

    ConversationListVisibilityEffects(
        screenModel = screenModel,
        openedConversationId = openedConversationId,
    )

    ConversationListNavEvents(
        navigationEvents = screenModel.navigationEvents,
        navigation = navigation,
    )

    ConversationListEffects(
        effects = screenModel.effects,
        effectHandler = effectHandler,
        listState = listState,
        snackbarHostState = snackbarHostState,
        pinAnimationController = pinAnimationController,
        onAction = screenModel::onAction,
        onConfirmBlock = { conversationId, destination ->
            pendingBlockConversationId = conversationId
            pendingBlockDestination = destination
        },
    )

    ConversationListScaffoldWithPinOverlay(
        uiState = uiState,
        listState = listState,
        snackbarHostState = snackbarHostState,
        pinAnimationController = pinAnimationController,
        onAction = screenModel::onAction,
        resolveQuickActions = screenModel::resolveQuickActions,
        onDeleteClick = { pendingDelete = true },
        onSnoozeClick = { pendingSnooze = true },
        modifier = modifier.fillMaxSize(),
    )

    ConversationListDialogs(
        selectedCount = uiState.selection.selectedCount,
        isDeleteVisible = pendingDelete,
        blockConversationId = pendingBlockConversationId,
        blockDestination = pendingBlockDestination,
        isSnoozeVisible = pendingSnooze,
        onAction = screenModel::onAction,
        onDismissDelete = { pendingDelete = false },
        onDismissBlock = {
            pendingBlockConversationId = null
            pendingBlockDestination = null
        },
        onDismissSnooze = { pendingSnooze = false },
    )
}

@Composable
private fun ConversationListVisibilityEffects(
    screenModel: ConversationListScreenModel,
    openedConversationId: ConversationId?,
) {
    LifecycleResumeEffect(screenModel) {
        screenModel.onAction(Action.ScreenResumed)
        onPauseOrDispose { screenModel.onAction(Action.ScreenPaused) }
    }

    LaunchedEffect(openedConversationId) {
        screenModel.onAction(Action.OpenedConversationChanged(openedConversationId))
    }
}

@Composable
private fun ConversationListScaffoldWithPinOverlay(
    uiState: State,
    listState: LazyListState,
    snackbarHostState: SnackbarHostState,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>,
    onAction: (Action) -> Unit,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
    onDeleteClick: () -> Unit,
    onSnoozeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { coordinates ->
                pinAnimationController.updateContainerBounds(coordinates.boundsInRoot())
            },
    ) {
        ConversationListScaffold(
            uiState = uiState,
            listState = listState,
            snackbarHostState = snackbarHostState,
            pinAnimationController = pinAnimationController,
            onAction = onAction,
            resolveQuickActions = resolveQuickActions,
            onDeleteClick = onDeleteClick,
            onSnoozeClick = onSnoozeClick,
            onScrollToTop = { onAction(Action.ScrollToTopClicked) },
            modifier = Modifier.fillMaxSize(),
        )

        ConversationListPinOverlay(
            controller = pinAnimationController,
            resolveQuickActions = resolveQuickActions,
        )
    }
}

@Composable
private fun ConversationListPinOverlay(
    controller: OverlayReorderAnimationController<Model, ConversationId>,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
) {
    OverlayReorderAnimation(controller = controller) { item ->
        ConversationListItemRow(
            item = item,
            modifier = Modifier.conversationRowHorizontalPadding(horizontalSafeDrawingInsets()),
            onClick = {},
            onLongClick = {},
            resolveQuickActions = { resolveQuickActions(item) },
        )
    }
}

@Composable
private fun ConversationListEffects(
    effects: Flow<Effect>,
    effectHandler: ConversationListEffectHandler,
    listState: LazyListState,
    snackbarHostState: SnackbarHostState,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>,
    onAction: (Action) -> Unit,
    onConfirmBlock: (conversationId: ConversationId, destination: String) -> Unit,
) {
    val effectScope = rememberCoroutineScope()
    val undoSnackbarState = rememberConversationListUndoSnackbarState(
        snackbarHostState = snackbarHostState,
        onAction = onAction,
    )

    val currentEffectHandler by rememberUpdatedState(effectHandler)
    val currentOnAction by rememberUpdatedState(onAction)
    val currentOnConfirmBlock by rememberUpdatedState(onConfirmBlock)

    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is Effect.ConfirmBlock -> {
                    currentOnConfirmBlock(
                        effect.conversationId,
                        effect.destination,
                    )
                }

                is Effect.ArchiveStatusChanged -> {
                    undoSnackbarState.show(undoable = effect)
                }

                is Effect.ConversationBlocked -> {
                    if (effect.success) {
                        undoSnackbarState.show(undoable = effect)
                    }
                }

                is Effect.PreparePinAnimation -> {
                    preparePinAnimation(
                        controller = pinAnimationController,
                        effect = effect,
                        onAction = currentOnAction,
                    )
                }

                Effect.ScrollToTop -> {
                    effectScope.launch {
                        listState.animateScrollToItem(index = 0)
                    }
                }

                else -> currentEffectHandler.handle(effect)
            }
        }
    }
}

private fun preparePinAnimation(
    controller: OverlayReorderAnimationController<Model, ConversationId>,
    effect: Effect.PreparePinAnimation,
    onAction: (Action) -> Unit,
) {
    controller.prepare(
        keys = effect.conversationIds,
        anchorToTop = effect.isPinned,
        transform = { item ->
            item.copy(
                isPinned = effect.isPinned,
                isSelected = false,
            )
        },
    )

    onAction(
        Action.PinAnimationPrepared(
            conversationIds = effect.conversationIds,
            isPinned = effect.isPinned,
        ),
    )

    controller.markCommitted()
}

@Composable
internal fun ConversationListScaffold(
    uiState: State,
    listState: LazyListState,
    snackbarHostState: SnackbarHostState,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>?,
    onAction: (Action) -> Unit,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
    onDeleteClick: () -> Unit,
    onSnoozeClick: () -> Unit,
    onScrollToTop: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isSelectionMode = uiState.selection.selectedCount > 0
    val backdropColor = conversationListBackdropColor(isSelectionMode)
    val searchState = rememberTextFieldState()

    BackHandler(enabled = isSelectionMode) {
        onAction(Action.SelectionCleared)
    }

    ConversationListSearchEffects(
        searchState = searchState,
        isBackHandlerEnabled = uiState.search.isActive && !isSelectionMode,
        onAction = onAction,
    )

    ConversationListScrollReporter(
        listState = listState,
        onAction = onAction,
    )

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        topBar = {
            ConversationListTopBar(
                uiState = uiState,
                isSelectionMode = isSelectionMode,
                searchState = searchState,
                onAction = onAction,
                onDeleteClick = onDeleteClick,
                onSnoozeClick = onSnoozeClick,
            )
        },
        snackbarHost = {
            MessagingSnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.padding(bottom = FabBottomReserve),
            )
        },
    ) { contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = contentPadding.calculateTopPadding())
                .onGloballyPositioned { coordinates ->
                    pinAnimationController?.updateContentTop(coordinates.boundsInRoot().top)
                }
                .background(backdropColor)
                .clip(MaterialTheme.contentSurfaceShape)
                .background(listPaneContentColor()),
        ) {
            ConversationListPaneContent(
                uiState = uiState,
                listState = listState,
                contentPadding = contentPadding,
                isSelectionMode = isSelectionMode,
                pinAnimationController = pinAnimationController,
                onAction = onAction,
                resolveQuickActions = resolveQuickActions,
                onScrollToTop = onScrollToTop,
            )
        }
    }
}

@Composable
private fun BoxScope.ConversationListPaneContent(
    uiState: State,
    listState: LazyListState,
    contentPadding: PaddingValues,
    isSelectionMode: Boolean,
    pinAnimationController: OverlayReorderAnimationController<Model, ConversationId>?,
    onAction: (Action) -> Unit,
    resolveQuickActions: (Model) -> ConversationListQuickActionsUiModel,
    onScrollToTop: () -> Unit,
) {
    when {
        uiState.search.isActive -> {
            KeepListAtTopAfterSearch(listState = listState)

            ConversationListSearchContent(
                content = uiState.search.content,
                scaffoldContentPadding = contentPadding,
                onAction = onAction,
                resolveQuickActions = resolveQuickActions,
            )
        }

        else -> {
            ConversationListContent(
                content = uiState.content,
                listState = listState,
                onAction = onAction,
                resolveQuickActions = resolveQuickActions,
                scaffoldContentPadding = contentPadding,
                isSelectionMode = isSelectionMode,
                fabBottomReserve = FabBottomReserve,
                pinAnimationController = pinAnimationController,
            )

            ConversationListFabs(
                uiState = uiState,
                isSelectionMode = isSelectionMode,
                onAction = onAction,
                onScrollToTop = onScrollToTop,
            )
        }
    }
}

@Composable
private fun conversationListBackdropColor(isSelectionMode: Boolean): Color {
    return when {
        isSelectionMode -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainer
    }
}

@Composable
private fun ConversationListTopBar(
    uiState: State,
    isSelectionMode: Boolean,
    searchState: TextFieldState,
    onAction: (Action) -> Unit,
    onDeleteClick: () -> Unit,
    onSnoozeClick: () -> Unit,
) {
    when {
        isSelectionMode -> {
            ConversationListSelectionTopAppBar(
                selectedCount = uiState.selection.selectedCount,
                actions = uiState.selection.actions,
                onAction = onAction,
                onDeleteClick = onDeleteClick,
                onSnoozeClick = onSnoozeClick,
            )
        }

        uiState.search.isActive -> {
            ConversationListSearchTopAppBar(
                searchState = searchState,
                onCloseClick = {
                    closeConversationListSearch(
                        searchState = searchState,
                        onAction = onAction,
                    )
                },
            )
        }

        else -> {
            ConversationListTopAppBar(
                hasBlockedParticipants = uiState.hasBlockedParticipants,
                isDebugEnabled = uiState.isDebugEnabled,
                onAction = onAction,
            )
        }
    }
}

@Composable
private fun ConversationListScrollReporter(
    listState: LazyListState,
    onAction: (Action) -> Unit,
) {
    LaunchedEffect(listState) {
        snapshotFlow {
            listState.firstVisibleItemIndex == 0 &&
                listState.firstVisibleItemScrollOffset == 0
        }
            .distinctUntilChanged()
            .collect { isAtTop ->
                onAction(Action.NewestConversationVisibilityChanged(isVisible = isAtTop))
            }
    }
}

@PreviewLightDark
@Composable
private fun ConversationListScaffoldItemsPreview() {
    MessagingPreviewTheme {
        ConversationListScaffold(
            uiState = State(
                content = ConversationListContentUiState.Items(
                    items = previewConversationListItems(),
                ),
            ),
            listState = rememberLazyListState(),
            snackbarHostState = remember { SnackbarHostState() },
            pinAnimationController = null,
            onAction = {},
            resolveQuickActions = ::previewConversationListQuickActions,
            onDeleteClick = {},
            onSnoozeClick = {},
            onScrollToTop = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun ConversationListScaffoldEmptyPreview() {
    MessagingPreviewTheme {
        ConversationListScaffold(
            uiState = State(
                content = ConversationListContentUiState.Empty,
                isDebugEnabled = true,
            ),
            listState = rememberLazyListState(),
            snackbarHostState = remember { SnackbarHostState() },
            pinAnimationController = null,
            onAction = {},
            resolveQuickActions = ::previewConversationListQuickActions,
            onDeleteClick = {},
            onSnoozeClick = {},
            onScrollToTop = {},
        )
    }
}
