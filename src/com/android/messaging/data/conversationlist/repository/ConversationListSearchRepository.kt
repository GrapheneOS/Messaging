package com.android.messaging.data.conversationlist.repository

import android.content.ContentResolver
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListMode
import com.android.messaging.data.conversationlist.model.SearchableConversation
import com.android.messaging.data.conversationlist.model.SearchableMessage
import com.android.messaging.data.conversationlist.model.SearchableParticipant
import com.android.messaging.data.conversationlist.store.ConversationListSearchDatabaseStore
import com.android.messaging.data.extension.observeChanges
import com.android.messaging.datamodel.MessagingContentProvider
import com.android.messaging.di.core.MessagingDbDispatcher
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.withContext
import kotlinx.coroutines.yield

internal interface ConversationListSearchRepository {

    /**
     * Every conversation search can find, archived ones included, with the participants whose
     * names and numbers it can be found by.
     */
    fun observeSearchableConversations(): Flow<ImmutableList<SearchableConversation>>

    /**
     * The newest messages whose text matches the query, found again whenever messages change.
     * While the text index catches up with many changed messages, what it already holds is found
     * first.
     */
    fun observeMessages(query: String): Flow<ImmutableList<SearchableMessage>>

    /**
     * Brings the text index messages are found by up to date with the messages' text.
     */
    suspend fun indexMessages()
}

internal class ConversationListSearchRepositoryImpl @Inject constructor(
    private val contentResolver: ContentResolver,
    private val conversationListRepository: ConversationListRepository,
    private val databaseStore: ConversationListSearchDatabaseStore,
    @param:MessagingDbDispatcher
    private val messagingDbDispatcher: CoroutineDispatcher,
) : ConversationListSearchRepository {

    override fun observeSearchableConversations(): Flow<ImmutableList<SearchableConversation>> {
        return combine(
            conversationListRepository.observeSnapshot(mode = ConversationListMode.All),
            observeParticipants(),
        ) { snapshot, participantsByConversation ->
            snapshot.items
                .sortedBy { item -> item.isArchived }
                .map { item ->
                    SearchableConversation(
                        item = item,
                        participants = participantsByConversation[item.conversationId]
                            ?: persistentListOf(),
                    )
                }
                .toImmutableList()
        }.distinctUntilChanged()
    }

    override fun observeMessages(query: String): Flow<ImmutableList<SearchableMessage>> {
        return contentResolver
            .observeChanges(uris = listOf(MessagingContentProvider.CONVERSATION_MESSAGES_URI))
            .conflate()
            .transform {
                if (databaseStore.indexChangedParts(limit = INDEX_BATCH_SIZE)) {
                    emit(databaseStore.findMessages(query = query))
                    indexMessages()
                }

                emit(databaseStore.findMessages(query = query))
            }
            .flowOn(messagingDbDispatcher)
    }

    override suspend fun indexMessages() {
        withContext(messagingDbDispatcher) {
            while (databaseStore.indexChangedParts(limit = INDEX_BATCH_SIZE)) {
                yield()
            }
        }
    }

    private fun observeParticipants():
        Flow<ImmutableMap<ConversationId, ImmutableList<SearchableParticipant>>> {
        return contentResolver
            .observeChanges(
                uris = listOf(
                    MessagingContentProvider.CONVERSATIONS_URI,
                    MessagingContentProvider.PARTICIPANTS_URI,
                ),
            )
            .conflate()
            .map { databaseStore.readParticipants() }
            .flowOn(messagingDbDispatcher)
    }

    private companion object {
        private const val INDEX_BATCH_SIZE = 200
    }
}
