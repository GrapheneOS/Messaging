package com.android.messaging.ui.conversationlist.chats

import app.cash.turbine.test
import com.android.messaging.data.appsettings.model.ConversationSwipeOption
import com.android.messaging.data.appsettings.model.ConversationSwipeSettings
import com.android.messaging.data.appsettings.repository.AppSettingsRepository
import com.android.messaging.data.conversation.event.ConversationArchiveEventsImpl
import com.android.messaging.data.conversation.model.ArchivedConversation
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListSnapshot
import com.android.messaging.data.conversationlist.repository.ConversationListRepository
import com.android.messaging.data.debug.DebugFeaturesProvider
import com.android.messaging.domain.conversation.usecase.participant.ResolveContactAction
import com.android.messaging.domain.conversation.usecase.participant.model.ResolveContactActionResult
import com.android.messaging.testutil.MainDispatcherRule
import com.android.messaging.testutil.assertThat
import com.android.messaging.ui.conversationlist.chats.mapper.ConversationListUiStateMapper
import com.android.messaging.ui.conversationlist.chats.model.ConversationListAction as Action
import com.android.messaging.ui.conversationlist.chats.model.ConversationListEffect as Effect
import com.android.messaging.ui.conversationlist.chats.model.ConversationListNavEvent as NavEvent
import com.android.messaging.ui.conversationlist.chats.model.ConversationListUiState
import com.android.messaging.ui.conversationlist.common.item.ConversationSwipeKind
import com.android.messaging.ui.conversationlist.common.list.ConversationListSwipeSpec
import com.android.messaging.ui.conversationlist.conversationItem
import com.android.messaging.ui.conversationlist.delegate.ConversationListActionsDelegate
import com.android.messaging.ui.conversationlist.delegate.ConversationListOptimisticSnapshotDelegate
import com.android.messaging.ui.conversationlist.delegate.ConversationListSearchDelegate
import com.android.messaging.ui.conversationlist.delegate.ConversationListSelectionDelegate
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchUiState
import com.android.messaging.ui.conversationlist.snapshotOf
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.coVerifyOrder
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.slot
import io.mockk.verify
import io.mockk.verifyOrder
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ConversationListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val conversationListRepository = mockk<ConversationListRepository>()
    private val appSettingsRepository = mockk<AppSettingsRepository>()
    private val uiStateMapper = mockk<ConversationListUiStateMapper>()
    private val selectionDelegate = mockk<ConversationListSelectionDelegate>()
    private val actionsDelegate = mockk<ConversationListActionsDelegate>()
    private val optimisticSnapshotDelegate = mockk<ConversationListOptimisticSnapshotDelegate>()
    private val searchDelegate = mockk<ConversationListSearchDelegate>()
    private val debugFeaturesProvider = mockk<DebugFeaturesProvider>()
    private val resolveContactAction = mockk<ResolveContactAction>()
    private val conversationArchiveEvents = ConversationArchiveEventsImpl()

    private val snapshotFlow = MutableStateFlow<ConversationListSnapshot?>(null)
    private val selectedIdsFlow = MutableStateFlow<ImmutableList<ConversationId>>(
        persistentListOf(),
    )
    private val searchStateFlow = MutableStateFlow(ConversationListSearchUiState())
    private val searchOpenedConversationIds = slot<Flow<ConversationId?>>()

    @Test
    fun init_bindsDelegates() {
        createViewModel()

        verify(exactly = 1) { optimisticSnapshotDelegate.bind(any(), any()) }
        verify(exactly = 1) { selectionDelegate.bind(any(), snapshotFlow) }
    }

    @Test
    fun searchClicked_opensSearch() {
        createViewModel().onAction(Action.SearchClicked)

        verify(exactly = 1) { searchDelegate.open() }
    }

    @Test
    fun searchClosed_closesSearch() {
        createViewModel().onAction(Action.SearchClosed)

        verify(exactly = 1) { searchDelegate.close() }
    }

    @Test
    fun searchQueryChanged_passesTheQueryToSearch() {
        createViewModel().onAction(Action.SearchQueryChanged(query = "anna"))

        verify(exactly = 1) { searchDelegate.setQuery("anna") }
    }

    @Test
    fun openedConversationChanged_isFollowedBySearch() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()

            viewModel.onAction(Action.OpenedConversationChanged(ConversationId("a")))

            assertEquals(ConversationId("a"), searchOpenedConversationIds.captured.first())
        }
    }

    @Test
    fun searchConversationClicked_emitsOpenConversation() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.navigationEvents.test {
                viewModel.onAction(Action.SearchConversationClicked(ConversationId("a")))

                assertThat(awaitItem()).isEqualTo(NavEvent.OpenConversation(ConversationId("a")))
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun uiState_carriesTheSearchState() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val searchState = ConversationListSearchUiState(
                isActive = true,
                content = ConversationListSearchContentUiState.NoResults,
            )
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))
            searchStateFlow.value = searchState
            every {
                uiStateMapper.map(any(), any(), any(), any(), any())
            } returns ConversationListUiState()

            val viewModel = createViewModel()
            viewModel.uiState.test {
                assertEquals(ConversationListSearchUiState(), awaitItem().search)
                assertEquals(searchState, awaitItem().search)
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun archiveClicked_archivesOptimisticallyPersistsAndEmitsStatusEffect() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            selectedIdsFlow.value = persistentListOf(ConversationId("a"))
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(Action.ArchiveClicked)

                assertThat(awaitItem()).isEqualTo(
                    Effect.ArchiveStatusChanged(
                        conversationIds = persistentListOf(ConversationId("a")),
                        pinnedConversationIds = persistentListOf(),
                        isArchived = true,
                    )
                )
                cancelAndIgnoreRemainingEvents()
            }
            advanceUntilIdle()

            verify { optimisticSnapshotDelegate.remove(listOf(ConversationId("a"))) }
            coVerify { actionsDelegate.setArchived(listOf(ConversationId("a")), isArchived = true) }
            verify { selectionDelegate.clear() }
        }
    }

    @Test
    fun archiveClicked_reportsWhichArchivedConversationsWerePinned() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            selectedIdsFlow.value = persistentListOf(ConversationId("a"), ConversationId("b"))
            snapshotFlow.value = snapshotOf(
                conversationItem(ConversationId("a"), isPinned = true),
                conversationItem(ConversationId("b")),
            )

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(Action.ArchiveClicked)

                assertThat(awaitItem()).isEqualTo(
                    Effect.ArchiveStatusChanged(
                        conversationIds = persistentListOf(
                            ConversationId("a"),
                            ConversationId("b"),
                        ),
                        pinnedConversationIds = persistentListOf(ConversationId("a")),
                        isArchived = true,
                    )
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun conversationArchivedOutsideList_removesItAndOffersUndoWithoutPersistingAgain() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            runCurrent()

            viewModel.effects.test {
                conversationArchiveEvents.notifyArchived(
                    archivedConversation = ArchivedConversation(
                        conversationId = ConversationId("a"),
                        wasPinned = false,
                    ),
                )

                assertThat(awaitItem()).isEqualTo(
                    Effect.ArchiveStatusChanged(
                        conversationIds = persistentListOf(ConversationId("a")),
                        pinnedConversationIds = persistentListOf(),
                        isArchived = true,
                    )
                )
                cancelAndIgnoreRemainingEvents()
            }
            advanceUntilIdle()

            verify { optimisticSnapshotDelegate.remove(listOf(ConversationId("a"))) }
            coVerify(exactly = 0) { actionsDelegate.setArchived(any(), any()) }
        }
    }

    @Test
    fun pinnedConversationArchivedOutsideList_offersUndoThatRestoresThePin() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            runCurrent()

            viewModel.effects.test {
                conversationArchiveEvents.notifyArchived(
                    archivedConversation = ArchivedConversation(
                        conversationId = ConversationId("a"),
                        wasPinned = true,
                    ),
                )

                assertThat(awaitItem()).isEqualTo(
                    Effect.ArchiveStatusChanged(
                        conversationIds = persistentListOf(ConversationId("a")),
                        pinnedConversationIds = persistentListOf(ConversationId("a")),
                        isArchived = true,
                    )
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun conversationArchivedBeforeListExists_offersUndoOnceListStarts() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            conversationArchiveEvents.notifyArchived(
                archivedConversation = ArchivedConversation(
                    conversationId = ConversationId("a"),
                    wasPinned = false,
                ),
            )

            val viewModel = createViewModel()
            viewModel.effects.test {
                assertThat(awaitItem()).isEqualTo(
                    Effect.ArchiveStatusChanged(
                        conversationIds = persistentListOf(ConversationId("a")),
                        pinnedConversationIds = persistentListOf(),
                        isArchived = true,
                    )
                )
                expectNoEvents()
            }

            verify { optimisticSnapshotDelegate.remove(listOf(ConversationId("a"))) }
        }
    }

    @Test
    fun swipeToggleRead_marksUnreadConversationReadOptimisticallyAndPersists() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a"), isRead = false))

            val viewModel = createViewModel()
            viewModel.onAction(Action.ConversationSwipedToToggleRead(ConversationId("a")))
            advanceUntilIdle()

            verify {
                optimisticSnapshotDelegate.markRead(listOf(ConversationId("a")), isRead = true)
            }
            coVerify { actionsDelegate.setRead(listOf(ConversationId("a")), isRead = true) }
        }
    }

    @Test
    fun swipeToggleRead_marksReadConversationUnreadOptimisticallyAndPersists() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a"), isRead = true))

            val viewModel = createViewModel()
            viewModel.onAction(Action.ConversationSwipedToToggleRead(ConversationId("a")))
            advanceUntilIdle()

            verify {
                optimisticSnapshotDelegate.markRead(listOf(ConversationId("a")), isRead = false)
            }
            coVerify { actionsDelegate.setRead(listOf(ConversationId("a")), isRead = false) }
        }
    }

    @Test
    fun markUnreadClicked_marksSelectionUnreadAndClearsSelection() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            selectedIdsFlow.value = persistentListOf(ConversationId("a"))
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a"), isRead = true))

            val viewModel = createViewModel()
            viewModel.onAction(Action.MarkUnreadClicked)
            advanceUntilIdle()

            verify {
                optimisticSnapshotDelegate.markRead(listOf(ConversationId("a")), isRead = false)
            }
            coVerify { actionsDelegate.setRead(listOf(ConversationId("a")), isRead = false) }
            verify { selectionDelegate.clear() }
        }
    }

    @Test
    fun swipeToDelete_asksToConfirmDeletingThatConversationOnly() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(
                conversationItem(ConversationId("a")),
                conversationItem(ConversationId("b")),
            )

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(Action.ConversationSwipedToDelete(ConversationId("b")))

                assertThat(awaitItem()).isEqualTo(
                    Effect.ConfirmDelete(conversationIds = persistentListOf(ConversationId("b"))),
                )
                cancelAndIgnoreRemainingEvents()
            }

            verify(exactly = 0) { actionsDelegate.delete(any()) }
        }
    }

    @Test
    fun deleteClicked_asksToConfirmDeletingSelection() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            selectedIdsFlow.value = persistentListOf(ConversationId("a"), ConversationId("b"))
            snapshotFlow.value = snapshotOf(
                conversationItem(ConversationId("a")),
                conversationItem(ConversationId("b")),
            )

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(Action.DeleteClicked)

                assertThat(awaitItem()).isEqualTo(
                    Effect.ConfirmDelete(
                        conversationIds = persistentListOf(
                            ConversationId("a"),
                            ConversationId("b"),
                        ),
                    ),
                )
                cancelAndIgnoreRemainingEvents()
            }

            verify(exactly = 0) { actionsDelegate.delete(any()) }
        }
    }

    @Test
    fun deleteClicked_withoutSelection_doesNotAskToConfirm() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(Action.DeleteClicked)

                expectNoEvents()
            }
        }
    }

    @Test
    fun deleteConfirmed_deletesConversationsClosesThemAndClearsSelection() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val itemA = conversationItem(ConversationId("a"))
            val itemB = conversationItem(ConversationId("b"))
            snapshotFlow.value = snapshotOf(itemA, itemB, conversationItem(ConversationId("c")))

            val viewModel = createViewModel()
            viewModel.navigationEvents.test {
                viewModel.onAction(
                    Action.DeleteConfirmed(
                        conversationIds = persistentListOf(
                            ConversationId("a"),
                            ConversationId("b"),
                        ),
                    ),
                )

                assertEquals(NavEvent.CloseConversation(ConversationId("a")), awaitItem())
                assertEquals(NavEvent.CloseConversation(ConversationId("b")), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }

            verify(exactly = 1) { actionsDelegate.delete(listOf(itemA, itemB)) }
            verify { selectionDelegate.clear() }
        }
    }

    @Test
    fun deleteConfirmed_forConversationsNoLongerListed_doesNothing() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))

            val viewModel = createViewModel()
            viewModel.navigationEvents.test {
                viewModel.onAction(
                    Action.DeleteConfirmed(conversationIds = persistentListOf(ConversationId("z"))),
                )

                expectNoEvents()
            }

            verify(exactly = 0) { actionsDelegate.delete(any()) }
            verify(exactly = 0) { selectionDelegate.clear() }
        }
    }

    @Test
    fun screenResumed_appliesStoredSwipeSettingsToUiState() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))
            every { uiStateMapper.map(any(), any(), any(), any(), any()) } returns
                ConversationListUiState()

            val viewModel = createViewModel()
            coEvery { appSettingsRepository.getConversationSwipeSettings() } returns
                ConversationSwipeSettings(
                    startToEnd = ConversationSwipeOption.Delete,
                    endToStart = ConversationSwipeOption.ToggleRead,
                )

            viewModel.uiState.test {
                assertEquals(ConversationListSwipeSpec.Default, expectMostRecentItem().swipeSpec)

                viewModel.onAction(Action.ScreenResumed)
                advanceUntilIdle()

                assertEquals(
                    ConversationListSwipeSpec(
                        startToEnd = ConversationSwipeKind.Delete,
                        endToStart = ConversationSwipeKind.ToggleRead,
                    ),
                    expectMostRecentItem().swipeSpec,
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun pinClicked_emitsPrepareAnimationEffectForSelection() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            selectedIdsFlow.value = persistentListOf(ConversationId("a"))
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(Action.PinClicked)

                assertThat(awaitItem()).isEqualTo(
                    Effect.PreparePinAnimation(
                        conversationIds = persistentListOf(ConversationId("a")),
                        isPinned = true,
                    )
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun selectAllClicked_selectsEveryConversationInSnapshot() {
        snapshotFlow.value = snapshotOf(
            conversationItem(ConversationId("a")),
            conversationItem(ConversationId("b")),
        )

        val viewModel = createViewModel()
        viewModel.onAction(Action.SelectAllClicked)

        verify {
            selectionDelegate.selectAll(
                listOf(ConversationId("a"), ConversationId("b")),
            )
        }
    }

    @Test
    fun pinAnimationPrepared_commitsPinChangeAndClearsSelection() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onAction(
                Action.PinAnimationPrepared(
                    conversationIds = persistentListOf(ConversationId("a")),
                    isPinned = true,
                ),
            )
            advanceUntilIdle()

            verify { optimisticSnapshotDelegate.pin(listOf(ConversationId("a")), isPinned = true) }
            coVerify { actionsDelegate.setPinned(listOf(ConversationId("a")), isPinned = true) }
            verify { selectionDelegate.clear() }
        }
    }

    @Test
    fun conversationClicked_withoutSelection_emitsOpenConversation() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a")))

            val viewModel = createViewModel()
            viewModel.navigationEvents.test {
                viewModel.onAction(Action.ConversationClicked(ConversationId("a")))

                assertThat(awaitItem()).isEqualTo(NavEvent.OpenConversation(ConversationId("a")))
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun startChatClicked_emitsOpenNewChatNavEvent() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.navigationEvents.test {
                viewModel.onAction(Action.StartChatClicked)

                assertEquals(NavEvent.OpenNewChat, awaitItem())
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun archiveSnackbarDismissed_discardsArchivedItems() {
        val viewModel = createViewModel()
        viewModel.onAction(
            Action.ArchiveSnackbarDismissed(
                conversationIds = persistentListOf(ConversationId("a"), ConversationId("b")),
            ),
        )

        verify {
            optimisticSnapshotDelegate.discardRemoval(
                listOf(ConversationId("a"), ConversationId("b")),
            )
        }
    }

    @Test
    fun archiveUndoClicked_restoresItemsAndPersistsUnarchivedState() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onAction(
                Action.ArchiveUndoClicked(
                    conversationIds = persistentListOf(ConversationId("a")),
                    pinnedConversationIds = persistentListOf(),
                    isArchived = true,
                ),
            )
            advanceUntilIdle()

            verify { optimisticSnapshotDelegate.restore(listOf(ConversationId("a"))) }
            coVerify {
                actionsDelegate.setArchived(listOf(ConversationId("a")), isArchived = false)
            }
            coVerify(exactly = 0) { actionsDelegate.setPinned(listOf(ConversationId("a")), any()) }
        }
    }

    @Test
    fun archiveUndoClicked_repinsTheConversationsThatWerePinnedOnceUnarchived() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onAction(
                Action.ArchiveUndoClicked(
                    conversationIds = persistentListOf(ConversationId("a"), ConversationId("b")),
                    pinnedConversationIds = persistentListOf(ConversationId("a")),
                    isArchived = true,
                ),
            )
            advanceUntilIdle()

            verifyOrder {
                optimisticSnapshotDelegate.restore(listOf(ConversationId("a"), ConversationId("b")))
                optimisticSnapshotDelegate.pin(listOf(ConversationId("a")), isPinned = true)
            }
            coVerifyOrder {
                actionsDelegate.setArchived(
                    listOf(ConversationId("a"), ConversationId("b")),
                    isArchived = false,
                )
                actionsDelegate.setPinned(listOf(ConversationId("a")), isPinned = true)
            }
        }
    }

    @Test
    fun unarchiveUndoClicked_archivesItemsAndPersistsArchivedState() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onAction(
                Action.ArchiveUndoClicked(
                    conversationIds = persistentListOf(ConversationId("a")),
                    pinnedConversationIds = persistentListOf(),
                    isArchived = false,
                ),
            )
            advanceUntilIdle()

            verify { optimisticSnapshotDelegate.remove(listOf(ConversationId("a"))) }
            coVerify { actionsDelegate.setArchived(listOf(ConversationId("a")), isArchived = true) }
            coVerify(exactly = 0) { actionsDelegate.setPinned(any(), any()) }
        }
    }

    @Test
    fun blockConfirmed_reportsWhetherTheBlockedConversationWasPinned() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            snapshotFlow.value = snapshotOf(conversationItem(ConversationId("a"), isPinned = true))

            val viewModel = createViewModel()
            viewModel.effects.test {
                viewModel.onAction(
                    Action.BlockConfirmed(
                        conversationId = ConversationId("a"),
                        destination = DESTINATION,
                    ),
                )

                assertThat(awaitItem()).isEqualTo(
                    Effect.ConversationBlocked(
                        conversationId = ConversationId("a"),
                        destination = DESTINATION,
                        wasPinned = true,
                        success = false,
                    )
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun blockUndoClicked_repinsTheConversationOnceUnblockedAndUnarchived() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onAction(
                Action.BlockUndoClicked(
                    conversationId = ConversationId("a"),
                    destination = DESTINATION,
                    wasPinned = true,
                ),
            )
            advanceUntilIdle()

            coVerifyOrder {
                actionsDelegate.unblock(ConversationId("a"), DESTINATION)
                actionsDelegate.setArchived(listOf(ConversationId("a")), isArchived = false)
                actionsDelegate.setPinned(listOf(ConversationId("a")), isPinned = true)
            }
        }
    }

    @Test
    fun blockUndoClicked_ofUnpinnedConversation_onlyUnblocks() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onAction(
                Action.BlockUndoClicked(
                    conversationId = ConversationId("a"),
                    destination = DESTINATION,
                    wasPinned = false,
                ),
            )
            advanceUntilIdle()

            coVerify { actionsDelegate.unblock(ConversationId("a"), DESTINATION) }
            coVerify(exactly = 0) { actionsDelegate.setArchived(any(), any()) }
            coVerify(exactly = 0) { actionsDelegate.setPinned(any(), any()) }
        }
    }

    private fun createViewModel(): ConversationListViewModel {
        every { conversationListRepository.refresh() } just runs
        every { conversationListRepository.setNewestConversationVisible(any()) } just runs

        every { optimisticSnapshotDelegate.snapshot } returns snapshotFlow
        every { optimisticSnapshotDelegate.bind(any(), any()) } just runs
        every { optimisticSnapshotDelegate.remove(any()) } just runs
        every { optimisticSnapshotDelegate.discardRemoval(any()) } just runs
        every { optimisticSnapshotDelegate.restore(any()) } just runs
        every { optimisticSnapshotDelegate.markRead(any(), any()) } just runs
        every { optimisticSnapshotDelegate.pin(any(), any()) } just runs

        every { selectionDelegate.selectedIds } returns selectedIdsFlow
        every { selectionDelegate.bind(any(), any()) } just runs
        every { selectionDelegate.selectAll(any()) } just runs
        every { selectionDelegate.toggle(any()) } just runs
        every { selectionDelegate.clear() } just runs

        every { searchDelegate.isActive } returns MutableStateFlow(value = false)
        every {
            searchDelegate.observeState(capture(searchOpenedConversationIds))
        } returns searchStateFlow
        every { searchDelegate.open() } just runs
        every { searchDelegate.close() } just runs
        every { searchDelegate.setQuery(any()) } just runs

        coEvery { actionsDelegate.setArchived(any(), any()) } just runs
        coEvery { actionsDelegate.setPinned(any(), any()) } just runs
        coEvery { actionsDelegate.setRead(any(), any()) } just runs
        every { actionsDelegate.snooze(any(), any()) } just runs
        every { actionsDelegate.unsnooze(any()) } just runs
        every { actionsDelegate.delete(any()) } just runs
        coEvery { actionsDelegate.block(any(), any()) } returns false
        coEvery { actionsDelegate.unblock(any(), any()) } just runs

        every { debugFeaturesProvider.isEnabled() } returns false
        every { resolveContactAction(any(), any(), any()) } returns
            ResolveContactActionResult.Unavailable
        coEvery { appSettingsRepository.getConversationSwipeSettings() } returns
            ConversationSwipeSettings.Default

        return ConversationListViewModel(
            conversationListRepository = conversationListRepository,
            appSettingsRepository = appSettingsRepository,
            uiStateMapper = uiStateMapper,
            selectionDelegate = selectionDelegate,
            actionsDelegate = actionsDelegate,
            optimisticSnapshotDelegate = optimisticSnapshotDelegate,
            searchDelegate = searchDelegate,
            debugFeaturesProvider = debugFeaturesProvider,
            resolveContactAction = resolveContactAction,
            conversationArchiveEvents = conversationArchiveEvents,
            defaultDispatcher = mainDispatcherRule.testDispatcher,
            mainDispatcher = mainDispatcherRule.testDispatcher,
        )
    }

    private companion object {
        const val DESTINATION = "+15551234567"
    }
}
