package com.android.messaging.domain.conversationlist.usecase

import com.android.messaging.data.conversationlist.repository.ConversationListSearchRepository
import javax.inject.Inject

internal fun interface IndexMessagesForSearch {
    suspend operator fun invoke()
}

internal class IndexMessagesForSearchImpl @Inject constructor(
    private val conversationListSearchRepository: ConversationListSearchRepository,
) : IndexMessagesForSearch {

    override suspend fun invoke() {
        conversationListSearchRepository.indexMessages()
    }
}
