package com.android.messaging.ui.conversationlist.delegate

import androidx.lifecycle.SavedStateHandle
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.matcher.ConversationSearchMatcherImpl
import com.android.messaging.data.conversationlist.model.ConversationListItem
import com.android.messaging.data.conversationlist.model.SearchableConversation
import com.android.messaging.data.conversationlist.repository.ConversationListSearchRepository
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.conversationItem
import com.android.messaging.ui.conversationlist.mapper.ConversationListItemUiMapper
import com.android.messaging.ui.conversationlist.mapper.ConversationListSearchUiStateMapperImpl
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchUiState
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
internal class ConversationListSearchDelegateImplTest {

    private val conversations = MutableStateFlow<ImmutableList<SearchableConversation>>(
        persistentListOf(
            searchable(conversationId = ANNA_ID, title = "Anna"),
            searchable(conversationId = BOB_ID, title = "Bob"),
        ),
    )
    private val repository = mockk<ConversationListSearchRepository> {
        every { observeSearchableConversations() } returns conversations
    }
    private val itemUiMapper = mockk<ConversationListItemUiMapper> {
        every { map(any(), any(), any()) } answers {
            val item = firstArg<ConversationListItem>()

            previewConversationListItem(
                conversationId = item.conversationId,
                title = item.title.orEmpty(),
                snippetText = null,
            ).copy(isOpened = thirdArg())
        }
    }
    private val savedStateHandle = SavedStateHandle()
    private val openedConversationId = MutableStateFlow<ConversationId?>(value = null)

    @Test
    fun observeState_searchClosed_isInactiveWithoutReadingConversations() {
        runTest {
            val delegate = createDelegate()

            val states = observe(delegate)
            runCurrent()

            assertEquals(listOf(ConversationListSearchUiState()), states)
            assertFalse(delegate.isActive.value)
            verify(exactly = 0) { repository.observeSearchableConversations() }
        }
    }

    @Test
    fun open_conversationsNotReadYet_turnsSearchOnBeforeAnyResultArrives() {
        every { repository.observeSearchableConversations() } returns flow {
            awaitCancellation()
        }

        runTest {
            val delegate = createDelegate()
            val states = observe(delegate)
            runCurrent()

            delegate.open()

            assertTrue(delegate.isActive.value)
            assertEquals(true, savedStateHandle.get<Boolean>(SEARCH_ACTIVE_KEY))

            runCurrent()

            assertEquals(ConversationListSearchUiState(isActive = true), states.last())
        }
    }

    @Test
    fun setQuery_findsMatchesOnlyOnceTypingPauses() {
        runTest {
            val (delegate, states) = createOpenDelegate()

            delegate.setQuery(query = "ann")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS - 1)
            runCurrent()

            assertEquals(ConversationListSearchContentUiState.Idle, states.last().content)

            advanceTimeBy(delayTimeMillis = 1)
            runCurrent()

            assertEquals(listOf(ANNA_ID), resultIds(states))
        }
    }

    @Test
    fun setQuery_typedOverSeveralKeystrokes_mapsEachConversationOncePerChange() {
        runTest {
            val (delegate, states) = createOpenDelegate()

            listOf("a", "an", "ann", "b", "bo", "bob").forEach { query ->
                delegate.setQuery(query = query)
                advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
                runCurrent()
            }

            assertEquals(listOf(BOB_ID), resultIds(states))
            verify(exactly = 2) { itemUiMapper.map(any(), any(), any()) }

            conversations.value = persistentListOf(
                searchable(conversationId = BOB_ID, title = "Bob"),
            )
            runCurrent()

            verify(exactly = 3) { itemUiMapper.map(any(), any(), any()) }
        }
    }

    @Test
    fun setQuery_cleared_returnsToIdleWithoutWaiting() {
        runTest {
            val (delegate, states) = createOpenDelegate()
            delegate.setQuery(query = "ann")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            delegate.setQuery(query = "")
            runCurrent()

            assertEquals(ConversationListSearchContentUiState.Idle, states.last().content)
        }
    }

    @Test
    fun setQuery_nothingMatches_hasNoResults() {
        runTest {
            val (delegate, states) = createOpenDelegate()

            delegate.setQuery(query = "zed")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            assertEquals(ConversationListSearchContentUiState.NoResults, states.last().content)
        }
    }

    @Test
    fun setQuery_doesNotKeepTheQueryInSavedState() {
        runTest {
            val (delegate, _) = createOpenDelegate()

            delegate.setQuery(query = "ann")
            runCurrent()

            assertEquals(setOf(SEARCH_ACTIVE_KEY), savedStateHandle.keys())
        }
    }

    @Test
    fun conversationsChange_whileSearching_updatesResults() {
        runTest {
            val (delegate, states) = createOpenDelegate()
            delegate.setQuery(query = "b")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            conversations.value = persistentListOf(
                searchable(conversationId = BOB_ID, title = "Bob"),
                searchable(conversationId = BEA_ID, title = "Bea"),
            )
            runCurrent()

            assertEquals(listOf(BOB_ID, BEA_ID), resultIds(states))
        }
    }

    @Test
    fun close_turnsSearchOffAndForgetsTheQuery() {
        runTest {
            val (delegate, states) = createOpenDelegate()
            delegate.setQuery(query = "ann")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            delegate.close()

            assertFalse(delegate.isActive.value)
            assertEquals(false, savedStateHandle.get<Boolean>(SEARCH_ACTIVE_KEY))

            runCurrent()

            assertEquals(ConversationListSearchUiState(), states.last())

            delegate.open()
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            assertEquals(ConversationListSearchUiState(isActive = true), states.last())
        }
    }

    @Test
    fun closeAndReopen_withoutAPause_showsNoResultsOfTheEarlierQuery() {
        runTest {
            val (delegate, states) = createOpenDelegate()
            delegate.setQuery(query = "ann")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()
            val statesBeforeClose = states.size

            delegate.close()
            delegate.open()
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            val statesAfterClose = states.drop(statesBeforeClose)
            assertTrue(statesAfterClose.isNotEmpty())
            assertTrue(
                statesAfterClose.none { state ->
                    state.content is ConversationListSearchContentUiState.Results
                },
            )
            assertEquals(ConversationListSearchUiState(isActive = true), states.last())
        }
    }

    @Test
    fun open_twice_keepsTheResults() {
        runTest {
            val (delegate, states) = createOpenDelegate()
            delegate.setQuery(query = "ann")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            delegate.open()
            runCurrent()

            assertEquals(listOf(ANNA_ID), resultIds(states))
            verify(exactly = 1) { repository.observeSearchableConversations() }
        }
    }

    @Test
    fun openedConversationChanges_highlightsItsResult() {
        runTest {
            conversations.value = persistentListOf(
                searchable(conversationId = BOB_ID, title = "Bob"),
                searchable(conversationId = BEA_ID, title = "Bea"),
            )
            val (delegate, states) = createOpenDelegate()
            delegate.setQuery(query = "b")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()
            assertEquals(listOf(false, false), openedFlags(states))

            openedConversationId.value = BEA_ID
            runCurrent()

            assertEquals(listOf(false, true), openedFlags(states))
        }
    }

    @Test
    fun restoredSearch_isActiveAtOnceAndSearchesTheQueryItIsGiven() {
        runTest {
            savedStateHandle[SEARCH_ACTIVE_KEY] = true
            val delegate = createDelegate()

            assertTrue(delegate.isActive.value)

            val states = observe(delegate)
            delegate.setQuery(query = "bob")
            advanceTimeBy(delayTimeMillis = DEBOUNCE_MILLIS)
            runCurrent()

            assertEquals(listOf(BOB_ID), resultIds(states))
        }
    }

    private fun TestScope.createOpenDelegate():
        Pair<ConversationListSearchDelegate, List<ConversationListSearchUiState>> {
        val delegate = createDelegate()
        val states = observe(delegate)
        delegate.open()
        runCurrent()

        return delegate to states
    }

    private fun TestScope.createDelegate(): ConversationListSearchDelegate {
        return ConversationListSearchDelegateImpl(
            repository = repository,
            matcher = ConversationSearchMatcherImpl(),
            uiStateMapper = ConversationListSearchUiStateMapperImpl(itemUiMapper = itemUiMapper),
            savedStateHandle = savedStateHandle,
            defaultDispatcher = StandardTestDispatcher(testScheduler),
        )
    }

    private fun TestScope.observe(
        delegate: ConversationListSearchDelegate,
    ): List<ConversationListSearchUiState> {
        val states = mutableListOf<ConversationListSearchUiState>()

        backgroundScope.launch {
            delegate
                .observeState(openedConversationId = openedConversationId)
                .collect(states::add)
        }

        return states
    }

    private fun resultIds(states: List<ConversationListSearchUiState>): List<ConversationId> {
        val content = states.last().content as ConversationListSearchContentUiState.Results

        return content.conversations.map { conversation -> conversation.item.conversationId }
    }

    private fun openedFlags(states: List<ConversationListSearchUiState>): List<Boolean> {
        val content = states.last().content as ConversationListSearchContentUiState.Results

        return content.conversations.map { conversation -> conversation.item.isOpened }
    }

    private fun searchable(
        conversationId: ConversationId,
        title: String,
    ): SearchableConversation {
        return SearchableConversation(
            item = conversationItem(conversationId = conversationId).copy(title = title),
            participants = persistentListOf(),
        )
    }

    private companion object {
        private const val SEARCH_ACTIVE_KEY = "conversation_list_search_active"
        private const val DEBOUNCE_MILLIS = 150L

        private val ANNA_ID = ConversationId("1")
        private val BOB_ID = ConversationId("2")
        private val BEA_ID = ConversationId("3")
    }
}
