package com.android.messaging.data.conversationlist.repository

import android.content.ContentResolver
import android.database.ContentObserver
import app.cash.turbine.test
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversationlist.model.ConversationListItem
import com.android.messaging.data.conversationlist.model.ConversationListMode
import com.android.messaging.data.conversationlist.model.ConversationListSnapshot
import com.android.messaging.data.conversationlist.model.SearchableConversation
import com.android.messaging.data.conversationlist.model.SearchableMessage
import com.android.messaging.data.conversationlist.model.SearchableParticipant
import com.android.messaging.data.conversationlist.store.ConversationListSearchDatabaseStore
import com.android.messaging.datamodel.MessagingContentProvider
import com.android.messaging.testutil.MainDispatcherRule
import com.android.messaging.ui.conversationlist.conversationItem
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.slot
import io.mockk.verify
import io.mockk.verifySequence
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationListSearchRepositoryImplTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val contentResolver = mockk<ContentResolver>()
    private val conversationListRepository = mockk<ConversationListRepository>()
    private val databaseStore = mockk<ConversationListSearchDatabaseStore>()
    private val registeredObserver = slot<ContentObserver>()

    @Before
    fun setUp() {
        every {
            contentResolver.registerContentObserver(any(), true, capture(registeredObserver))
        } just runs
        every { contentResolver.unregisterContentObserver(any()) } just runs
        every { databaseStore.readParticipants() } returns persistentMapOf()
        every { databaseStore.indexChangedParts(limit = any()) } returns false
    }

    @Test
    fun observeSearchableConversations_listsInboxThenArchivedWithTheirParticipants() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val inboxItem = conversationItem(conversationId = INBOX_ID)
            val archivedItem = conversationItem(conversationId = ARCHIVED_ID, isArchived = true)
            stubSnapshot(snapshot(archivedItem, inboxItem))
            every { databaseStore.readParticipants() } returns persistentMapOf(
                INBOX_ID to persistentListOf(ANNA),
            )

            createRepository().observeSearchableConversations().test {
                assertEquals(
                    listOf(
                        SearchableConversation(
                            item = inboxItem,
                            participants = persistentListOf(ANNA),
                        ),
                        SearchableConversation(
                            item = archivedItem,
                            participants = persistentListOf(),
                        ),
                    ),
                    awaitItem(),
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun observeSearchableConversations_directChatWithBlockedSender_isListedLikeInTheArchive() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val blockedItem = conversationItem(conversationId = BLOCKED_ID, isArchived = true)
            val blockedDestination = blockedItem.participant.otherNormalizedDestination.orEmpty()
            stubSnapshot(snapshot(blockedItem, blockedDestinations = setOf(blockedDestination)))

            createRepository().observeSearchableConversations().test {
                assertEquals(
                    listOf(BLOCKED_ID),
                    awaitItem().map { conversation -> conversation.item.conversationId },
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun observeSearchableConversations_changeLeavesTheConversationsAsTheyWere_listsThemOnce() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            stubSnapshot(snapshot(conversationItem(conversationId = INBOX_ID)))

            createRepository().observeSearchableConversations().test {
                awaitItem()

                registeredObserver.captured.onChange(false)
                runCurrent()

                expectNoEvents()
            }

            verify(exactly = 2) { databaseStore.readParticipants() }
        }
    }

    @Test
    fun observeSearchableConversations_conversationsOrParticipantsChange_readsParticipantsAgain() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            stubSnapshot(snapshot(conversationItem(conversationId = INBOX_ID)))

            createRepository().observeSearchableConversations().test {
                awaitItem()

                every { databaseStore.readParticipants() } returns persistentMapOf(
                    INBOX_ID to persistentListOf(ANNA),
                )
                registeredObserver.captured.onChange(false)

                assertEquals(persistentListOf(ANNA), awaitItem().single().participants)
                cancelAndIgnoreRemainingEvents()
            }

            verify {
                contentResolver.registerContentObserver(
                    MessagingContentProvider.CONVERSATIONS_URI,
                    true,
                    any(),
                )
            }
            verify {
                contentResolver.registerContentObserver(
                    MessagingContentProvider.PARTICIPANTS_URI,
                    true,
                    any(),
                )
            }
        }
    }

    @Test
    fun observeSearchableConversations_conversationLeavesTheArchive_listsItOnce() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val archivedItem = conversationItem(conversationId = ARCHIVED_ID, isArchived = true)
            val inboxItem = archivedItem.copy(isArchived = false)
            val snapshots = MutableStateFlow(snapshot(archivedItem))
            every {
                conversationListRepository.observeSnapshot(mode = ConversationListMode.All)
            } returns snapshots

            createRepository().observeSearchableConversations().test {
                awaitItem()

                snapshots.value = snapshot(inboxItem)

                assertEquals(
                    listOf(inboxItem),
                    awaitItem().map { conversation -> conversation.item },
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun observeMessages_messagesChange_findsThemAgain() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            every { databaseStore.findMessages(query = "lunch") } returns persistentListOf()

            createRepository().observeMessages(query = "lunch").test {
                assertEquals(emptyList<SearchableMessage>(), awaitItem())

                every { databaseStore.findMessages(query = "lunch") } returns persistentListOf(
                    LUNCH_MESSAGE,
                )
                registeredObserver.captured.onChange(false)

                assertEquals(listOf(LUNCH_MESSAGE), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }

            verify {
                contentResolver.registerContentObserver(
                    MessagingContentProvider.CONVERSATION_MESSAGES_URI,
                    true,
                    any(),
                )
            }
            verify { contentResolver.unregisterContentObserver(registeredObserver.captured) }
        }
    }

    @Test
    fun observeMessages_fewChangedParts_indexesThemBeforeSearching() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            every { databaseStore.findMessages(query = "lunch") } returns persistentListOf(
                LUNCH_MESSAGE,
            )

            createRepository().observeMessages(query = "lunch").test {
                assertEquals(listOf(LUNCH_MESSAGE), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }

            verifySequence {
                databaseStore.indexChangedParts(limit = any())
                databaseStore.findMessages(query = "lunch")
            }
        }
    }

    @Test
    fun observeMessages_manyChangedParts_findsWhatIsIndexedThenEverything() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            every {
                databaseStore.indexChangedParts(limit = any())
            } returnsMany listOf(true, true, false)
            every { databaseStore.findMessages(query = "lunch") } returnsMany listOf(
                persistentListOf(),
                persistentListOf(LUNCH_MESSAGE),
            )

            createRepository().observeMessages(query = "lunch").test {
                assertEquals(emptyList<SearchableMessage>(), awaitItem())
                assertEquals(listOf(LUNCH_MESSAGE), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }

            verifySequence {
                databaseStore.indexChangedParts(limit = any())
                databaseStore.findMessages(query = "lunch")
                databaseStore.indexChangedParts(limit = any())
                databaseStore.indexChangedParts(limit = any())
                databaseStore.findMessages(query = "lunch")
            }
        }
    }

    @Test
    fun indexMessages_indexesUntilNoChangedPartIsLeft() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            every { databaseStore.indexChangedParts(limit = any()) } returnsMany listOf(true, false)

            createRepository().indexMessages()

            verify(exactly = 2) { databaseStore.indexChangedParts(limit = any()) }
        }
    }

    @Test
    fun indexMessages_cancelled_stopsBeforeTheNextBatch() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            var batches = 0
            lateinit var indexing: Job
            every { databaseStore.indexChangedParts(limit = any()) } answers {
                batches++
                if (batches == CANCELLED_AT_BATCH) {
                    indexing.cancel()
                }
                batches < MAX_BATCHES
            }

            indexing = launch { createRepository().indexMessages() }
            indexing.join()

            assertEquals(CANCELLED_AT_BATCH, batches)
        }
    }

    private fun stubSnapshot(snapshot: ConversationListSnapshot) {
        every {
            conversationListRepository.observeSnapshot(mode = ConversationListMode.All)
        } returns flowOf(snapshot)
    }

    private fun snapshot(
        vararg items: ConversationListItem,
        blockedDestinations: Set<String> = emptySet(),
    ): ConversationListSnapshot {
        return ConversationListSnapshot(
            items = items.toList().toImmutableList(),
            blockedDestinations = persistentSetOf<String>().addAll(blockedDestinations),
            hasFirstSyncCompleted = true,
        )
    }

    private fun createRepository(): ConversationListSearchRepositoryImpl {
        return ConversationListSearchRepositoryImpl(
            contentResolver = contentResolver,
            conversationListRepository = conversationListRepository,
            databaseStore = databaseStore,
            messagingDbDispatcher = mainDispatcherRule.testDispatcher,
        )
    }

    private companion object {
        private const val CANCELLED_AT_BATCH = 3
        private const val MAX_BATCHES = 10

        private val INBOX_ID = ConversationId("1")
        private val ARCHIVED_ID = ConversationId("2")
        private val BLOCKED_ID = ConversationId("3")

        private val LUNCH_MESSAGE = SearchableMessage(
            messageId = MessageId("10"),
            conversationId = INBOX_ID,
            text = "Lunch?",
            receivedTimestamp = 1L,
            isIncoming = true,
            senderName = "Anna",
        )

        private val ANNA = SearchableParticipant(
            fullName = "Anna Smith",
            firstName = "Anna",
            displayDestination = "+15550100",
            normalizedDestination = "+15550100",
        )
    }
}
