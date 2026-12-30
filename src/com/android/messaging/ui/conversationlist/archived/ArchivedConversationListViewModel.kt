package com.android.messaging.ui.conversationlist.archived

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.messaging.data.conversation.event.ConversationArchiveEvents
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListItem
import com.android.messaging.data.conversationlist.model.ConversationListMode
import com.android.messaging.data.conversationlist.model.ConversationListSnapshot
import com.android.messaging.data.debug.DebugFeaturesProvider
import com.android.messaging.di.core.DefaultDispatcher
import com.android.messaging.di.core.MainDispatcher
import com.android.messaging.domain.conversation.usecase.participant.ResolveContactAction
import com.android.messaging.domain.conversation.usecase.participant.model.ResolveContactActionResult
import com.android.messaging.ui.contact.model.AddContactRequest
import com.android.messaging.ui.conversationlist.archived.mapper.ArchivedConversationListUiStateMapper
import com.android.messaging.ui.conversationlist.archived.model.ArchivedConversationListAction as Action
import com.android.messaging.ui.conversationlist.archived.model.ArchivedConversationListEffect as Effect
import com.android.messaging.ui.conversationlist.archived.model.ArchivedConversationListNavEvent as NavEvent
import com.android.messaging.ui.conversationlist.archived.model.ArchivedConversationListUiState as State
import com.android.messaging.ui.conversationlist.delegate.ConversationListActionsDelegate
import com.android.messaging.ui.conversationlist.delegate.ConversationListOptimisticSnapshotDelegate
import com.android.messaging.ui.conversationlist.delegate.ConversationListSelectionDelegate
import com.android.messaging.ui.conversationlist.mapper.ConversationListItemUiMapper
import com.android.messaging.ui.conversationlist.model.ConversationListAvatarUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

internal interface ArchivedConversationListScreenModel {
    val effects: Flow<Effect>
    val navigationEvents: Flow<NavEvent>
    val uiState: StateFlow<State>

    fun onAction(action: Action)

    fun resolveQuickActions(item: ConversationListItemUiModel): ConversationListQuickActionsUiModel
}

@HiltViewModel
internal class ArchivedConversationListViewModel @Inject constructor(
    private val actionsDelegate: ConversationListActionsDelegate,
    private val optimisticSnapshotDelegate: ConversationListOptimisticSnapshotDelegate,
    private val selectionDelegate: ConversationListSelectionDelegate,
    uiStateMapper: ArchivedConversationListUiStateMapper,
    private val itemUiMapper: ConversationListItemUiMapper,
    private val resolveContactAction: ResolveContactAction,
    private val conversationArchiveEvents: ConversationArchiveEvents,
    debugFeaturesProvider: DebugFeaturesProvider,
    @DefaultDispatcher
    defaultDispatcher: CoroutineDispatcher,
    @param:MainDispatcher
    private val mainDispatcher: CoroutineDispatcher,
) : ViewModel(),
    ArchivedConversationListScreenModel {

    private val snapshot: StateFlow<ConversationListSnapshot?> = optimisticSnapshotDelegate.snapshot

    private val isDebugEnabled = debugFeaturesProvider.isEnabled()

    private val openedConversationId = MutableStateFlow<ConversationId?>(value = null)

    private val _effects = Channel<Effect>(Channel.BUFFERED)
    override val effects: Flow<Effect> = _effects.receiveAsFlow()

    private val _navigationEvents = Channel<NavEvent>(Channel.BUFFERED)
    override val navigationEvents: Flow<NavEvent> = _navigationEvents.receiveAsFlow()

    override val uiState: StateFlow<State> = combine(
        snapshot.filterNotNull(),
        selectionDelegate.selectedIds,
        openedConversationId,
    ) { snapshot, selectedIds, openedId ->
        uiStateMapper.map(
            snapshot = snapshot,
            selectedConversationIds = selectedIds,
            openedConversationId = openedId,
            isDebugEnabled = isDebugEnabled,
        )
    }
        .flowOn(defaultDispatcher)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(
                stopTimeoutMillis = STATEFLOW_STOP_TIMEOUT_MILLIS,
            ),
            initialValue = State(),
        )

    init {
        optimisticSnapshotDelegate.bind(
            scope = viewModelScope,
            mode = ConversationListMode.Archived,
        )
        selectionDelegate.bind(
            scope = viewModelScope,
            snapshot = snapshot,
        )

        viewModelScope.launch {
            snapshot
                .filterNotNull()
                .map { snapshot -> snapshot.items.isEmpty() }
                .distinctUntilChanged()
                .drop(1)
                .filter { isEmpty -> isEmpty }
                .collect { onArchiveEmptied() }
        }

        offerUndoForUnarchivesOutsideList()
    }

    private fun offerUndoForUnarchivesOutsideList() {
        viewModelScope.launch(mainDispatcher) {
            conversationArchiveEvents.unarchivedConversationIds.collect { conversationId ->
                if (isListed(conversationId)) {
                    val conversationIds = persistentListOf(conversationId)

                    optimisticSnapshotDelegate.remove(conversationIds)
                    _effects.trySend(Effect.ConversationsUnarchived(conversationIds))
                }
            }
        }
    }

    private fun isListed(conversationId: ConversationId): Boolean {
        return snapshot.value
            ?.items
            .orEmpty()
            .any { item -> item.conversationId == conversationId }
    }

    private fun onArchiveEmptied() {
        if (optimisticSnapshotDelegate.hasRawItems) {
            return
        }

        _navigationEvents.trySend(NavEvent.CloseArchivedList)
    }

    override fun resolveQuickActions(
        item: ConversationListItemUiModel,
    ): ConversationListQuickActionsUiModel {
        return itemUiMapper.mapQuickActions(item)
    }

    override fun onAction(action: Action) {
        when (action) {
            is Action.ConfirmationAction -> onConfirmationAction(action)
            is Action.ListAction -> onListAction(action)
            is Action.NavigationAction -> onNavigationAction(action)
            is Action.SelectionAction -> onSelectionAction(action)
            is Action.SnackbarAction -> onSnackbarAction(action)
            is Action.PaneStateAction -> onPaneStateAction(action)
        }
    }

    private fun onConfirmationAction(action: Action.ConfirmationAction) {
        when (action) {
            Action.DeleteSelectedConfirmed -> onDeleteSelected()
        }
    }

    private fun onListAction(action: Action.ListAction) {
        when (action) {
            is Action.ConversationClicked -> {
                onConversationClicked(action.conversationId)
            }

            is Action.ConversationLongClicked -> {
                selectionDelegate.toggle(action.conversationId)
            }

            is Action.ConversationSwipedToUnarchive -> {
                onConversationSwipedToUnarchive(action.conversationId)
            }

            is Action.AvatarMessageClicked -> {
                _navigationEvents.trySend(NavEvent.OpenConversation(action.conversationId))
            }

            is Action.AvatarCallClicked -> {
                _effects.trySend(Effect.PlaceCall(action.destination))
            }

            is Action.AvatarContactClicked -> {
                onAvatarContactClicked(action.avatar)
            }

            is Action.AvatarInfoClicked -> {
                _navigationEvents.trySend(NavEvent.OpenConversationSettings(action.conversationId))
            }
        }
    }

    private fun onNavigationAction(action: Action.NavigationAction) {
        when (action) {
            Action.DebugOptionsClicked -> {
                _effects.trySend(Effect.OpenDebugOptions)
            }
        }
    }

    private fun onSelectionAction(action: Action.SelectionAction) {
        when (action) {
            Action.UnarchiveSelectedClicked -> {
                onUnarchiveSelected()
            }

            Action.SelectionCleared -> {
                selectionDelegate.clear()
            }
        }
    }

    private fun onSnackbarAction(action: Action.SnackbarAction) {
        when (action) {
            is Action.UnarchiveUndoClicked -> {
                onUnarchiveUndo(action.conversationIds)
            }

            is Action.UnarchiveSnackbarDismissed -> {
                optimisticSnapshotDelegate.discardRemoval(action.conversationIds)
            }
        }
    }

    private fun onPaneStateAction(action: Action.PaneStateAction) {
        when (action) {
            is Action.OpenedConversationChanged -> {
                openedConversationId.value = action.conversationId
            }
        }
    }

    private fun onConversationClicked(conversationId: ConversationId) {
        when {
            selectionDelegate.selectedIds.value.isNotEmpty() -> {
                selectionDelegate.toggle(conversationId)
            }

            else -> {
                _navigationEvents.trySend(NavEvent.OpenConversation(conversationId))
            }
        }
    }

    private fun onConversationSwipedToUnarchive(conversationId: ConversationId) {
        unarchive(listOf(conversationId))
    }

    private fun onUnarchiveSelected() {
        withSelectedIds { conversationIds ->
            unarchive(conversationIds)
            selectionDelegate.clear()
        }
    }

    private fun unarchive(conversationIds: List<ConversationId>) {
        if (conversationIds.isEmpty()) {
            return
        }

        optimisticSnapshotDelegate.remove(conversationIds)
        viewModelScope.launch {
            actionsDelegate.setArchived(
                conversationIds = conversationIds,
                isArchived = false,
            )
        }

        conversationIds.forEach { conversationId ->
            _navigationEvents.trySend(NavEvent.CloseConversation(conversationId))
        }

        _effects.trySend(Effect.ConversationsUnarchived(conversationIds.toImmutableList()))
    }

    private fun onUnarchiveUndo(conversationIds: List<ConversationId>) {
        if (conversationIds.isEmpty()) {
            return
        }

        optimisticSnapshotDelegate.restore(conversationIds)
        viewModelScope.launch {
            actionsDelegate.setArchived(
                conversationIds = conversationIds,
                isArchived = true,
            )
        }
    }

    private fun onDeleteSelected() {
        val selectedItems = currentSelectedItems()

        if (selectedItems.isEmpty()) {
            return
        }

        actionsDelegate.delete(selectedItems)
        selectionDelegate.clear()
    }

    private fun onAvatarContactClicked(avatar: ConversationListAvatarUiModel) {
        val contactAction = resolveContactAction(
            contactId = avatar.contactId,
            lookupKey = avatar.lookupKey,
            destination = avatar.normalizedDestination,
        )

        when (contactAction) {
            is ResolveContactActionResult.ShowContactCard -> {
                _effects.trySend(
                    Effect.ShowContactCard(
                        contactId = contactAction.contactId,
                        contactLookupKey = contactAction.lookupKey,
                    ),
                )
            }

            is ResolveContactActionResult.AddContact -> {
                _effects.trySend(
                    Effect.AddContact(
                        request = AddContactRequest(
                            destination = contactAction.destination,
                            avatarUri = avatar.uri,
                        ),
                    ),
                )
            }

            ResolveContactActionResult.Unavailable -> Unit
        }
    }

    private inline fun withSelectedIds(block: (List<ConversationId>) -> Unit) {
        val selectedItems = currentSelectedItems()

        if (selectedItems.isEmpty()) {
            return
        }

        block(selectedItems.map(ConversationListItem::conversationId))
    }

    private fun currentSelectedItems(): List<ConversationListItem> {
        val selectedIds = selectionDelegate.selectedIds.value

        return snapshot.value
            ?.items
            .orEmpty()
            .filter { item -> item.conversationId in selectedIds }
    }

    private companion object {
        private const val STATEFLOW_STOP_TIMEOUT_MILLIS = 5_000L
    }
}
