package com.android.messaging.ui.conversationlist.delegate

import androidx.lifecycle.SavedStateHandle
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversationlist.matcher.ConversationSearchIndex
import com.android.messaging.data.conversationlist.matcher.ConversationSearchMatcher
import com.android.messaging.data.conversationlist.model.SearchableConversation
import com.android.messaging.data.conversationlist.model.SearchableMessage
import com.android.messaging.data.conversationlist.repository.ConversationListSearchRepository
import com.android.messaging.di.core.DefaultDispatcher
import com.android.messaging.ui.conversationlist.mapper.ConversationListSearchUiStateMapper
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchUiState
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest

internal interface ConversationListSearchDelegate {
    val isActive: StateFlow<Boolean>

    fun observeState(
        openedConversationId: Flow<ConversationId?>,
        openedMessageId: Flow<MessageId?>,
    ): Flow<ConversationListSearchUiState>

    fun open()
    fun close()
    fun setQuery(query: String)
}

internal class ConversationListSearchDelegateImpl @Inject constructor(
    private val repository: ConversationListSearchRepository,
    private val matcher: ConversationSearchMatcher,
    private val uiStateMapper: ConversationListSearchUiStateMapper,
    private val savedStateHandle: SavedStateHandle,
    @param:DefaultDispatcher
    private val defaultDispatcher: CoroutineDispatcher,
) : ConversationListSearchDelegate {

    private val _isActive = MutableStateFlow(
        value = savedStateHandle.get<Boolean>(SEARCH_ACTIVE_KEY) == true,
    )
    override val isActive: StateFlow<Boolean> = _isActive.asStateFlow()

    private val query = MutableStateFlow(value = "")

    override fun observeState(
        openedConversationId: Flow<ConversationId?>,
        openedMessageId: Flow<MessageId?>,
    ): Flow<ConversationListSearchUiState> {
        return combine(
            _isActive,
            observeContent(
                openedConversationId = openedConversationId,
                openedMessageId = openedMessageId,
            ),
        ) { active, content ->
            when {
                active -> {
                    ConversationListSearchUiState(
                        isActive = true,
                        content = content,
                    )
                }

                else -> ConversationListSearchUiState()
            }
        }
    }

    override fun open() {
        setActive(isActive = true)
    }

    override fun close() {
        query.value = ""
        setActive(isActive = false)
    }

    override fun setQuery(query: String) {
        this.query.value = query
    }

    private fun setActive(isActive: Boolean) {
        _isActive.value = isActive
        savedStateHandle[SEARCH_ACTIVE_KEY] = isActive
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observeContent(
        openedConversationId: Flow<ConversationId?>,
        openedMessageId: Flow<MessageId?>,
    ): Flow<ConversationListSearchContentUiState> {
        return _isActive
            .flatMapLatest { active ->
                when {
                    active -> {
                        observeActiveContent(
                            openedConversationId = openedConversationId,
                            openedMessageId = openedMessageId,
                        )
                    }

                    else -> flowOf(ConversationListSearchContentUiState.Idle)
                }
            }
            .flowOn(defaultDispatcher)
    }

    private fun observeActiveContent(
        openedConversationId: Flow<ConversationId?>,
        openedMessageId: Flow<MessageId?>,
    ): Flow<ConversationListSearchContentUiState> {
        return combine(
            repository.observeSearchableConversations().map(::toSearchSource),
            observeFoundMessages(),
            openedConversationId,
            openedMessageId,
        ) { source, foundMessages, openedId, openedMessage ->
            uiStateMapper.map(
                query = foundMessages.query,
                conversationMatches = source.index.match(query = foundMessages.query),
                messageMatches = source.index.matchMessages(
                    query = foundMessages.query,
                    messages = foundMessages.messages,
                ),
                items = source.items,
                openedConversationId = openedId,
                openedMessageId = openedMessage,
            )
        }
    }

    // The query travels with the messages found for it, so both sections of the results
    // change to a new query together
    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observeFoundMessages(): Flow<FoundMessages> {
        return debouncedQuery().flatMapLatest { currentQuery ->
            when {
                currentQuery.isBlank() -> {
                    flowOf(
                        FoundMessages(
                            query = currentQuery,
                            messages = persistentListOf(),
                        ),
                    )
                }

                else -> {
                    repository.observeMessages(query = currentQuery).map { messages ->
                        FoundMessages(
                            query = currentQuery,
                            messages = messages,
                        )
                    }
                }
            }
        }
    }

    private fun toSearchSource(conversations: List<SearchableConversation>): SearchSource {
        return SearchSource(
            index = matcher.index(conversations),
            items = uiStateMapper.mapItems(
                items = conversations.map(SearchableConversation::item),
            ),
        )
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun debouncedQuery(): Flow<String> {
        return query.mapLatest { currentQuery ->
            // A cleared query empties the results at once; only typing waits for a pause
            if (currentQuery.isNotBlank()) {
                delay(SEARCH_DEBOUNCE_MILLIS)
            }

            currentQuery
        }
    }

    private class FoundMessages(
        val query: String,
        val messages: ImmutableList<SearchableMessage>,
    )

    private class SearchSource(
        val index: ConversationSearchIndex,
        val items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
    )

    private companion object {
        private const val SEARCH_ACTIVE_KEY = "conversation_list_search_active"
        private const val SEARCH_DEBOUNCE_MILLIS = 150L
    }
}
