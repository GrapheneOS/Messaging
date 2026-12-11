package com.android.messaging.domain.conversationlist.usecase

import com.android.messaging.data.conversationlist.repository.ConversationListSearchRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test

internal class IndexMessagesForSearchImplTest {

    private val repository = mockk<ConversationListSearchRepository>()

    @Test
    fun invoke_indexesTheMessages() {
        runTest {
            coEvery { repository.indexMessages() } just runs

            IndexMessagesForSearchImpl(conversationListSearchRepository = repository)()

            coVerify(exactly = 1) { repository.indexMessages() }
        }
    }
}
