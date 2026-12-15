package com.android.messaging.datamodel

import androidx.core.content.contentValuesOf
import com.android.messaging.datamodel.DatabaseHelper.ConversationColumns
import com.android.messaging.datamodel.DatabaseHelper.MessageColumns
import com.android.messaging.datamodel.DatabaseHelper.ParticipantColumns
import com.android.messaging.datamodel.data.MessageData
import com.android.messaging.testutil.installTestFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
internal class BugleDatabaseOperationsDeleteOldMessagesTest {

    private lateinit var database: DatabaseWrapper

    @Before
    fun setUp() {
        val context = RuntimeEnvironment.getApplication().applicationContext
        installTestFactory(context = context)
        database = createInMemoryActionSyncTestDatabase(context)
    }

    @Test
    fun countMessagesOlderThan_countsMessagesUpToTheCutoffExceptDrafts() {
        val conversation = seedConversation()
        seedMessage(conversation, status = INCOMING, ageMillis = CUTOFF - 1L) // younger
        seedMessage(conversation, status = INCOMING, ageMillis = CUTOFF) // exactly at the cutoff
        seedMessage(conversation, status = INCOMING, ageMillis = CUTOFF + 1L) // older
        seedMessage(
            conversation,
            status = MessageData.BUGLE_STATUS_OUTGOING_DRAFT,
            ageMillis = CUTOFF + 1L, // older, but drafts are never counted
        )

        assertEquals(2L, countOldMessages())
    }

    @Test
    fun deleteOldMessages_reportsWhichConversationsLostMessagesAndWhichWereRemoved() {
        val mixed = seedConversation()
        seedMessage(mixed, status = INCOMING, ageMillis = CUTOFF + 1)
        seedMessage(mixed, status = INCOMING, ageMillis = CUTOFF - 1)
        val emptied = seedConversation()
        seedMessage(emptied, status = INCOMING, ageMillis = CUTOFF + 1)
        val draftOnly = seedConversation()
        seedMessage(draftOnly, status = INCOMING, ageMillis = CUTOFF + 1)
        seedMessage(
            draftOnly,
            status = MessageData.BUGLE_STATUS_OUTGOING_DRAFT,
            ageMillis = CUTOFF + 1,
        )
        val untouched = seedConversation()
        seedMessage(untouched, status = INCOMING, ageMillis = CUTOFF - 1)

        val deletion = deleteOldMessages()

        assertEquals(
            setOf(mixed.toString(), emptied.toString(), draftOnly.toString()),
            deletion.affectedConversationIds,
        )
        assertEquals(setOf(emptied.toString()), deletion.deletedConversationIds)
        assertEquals(1L, countRows(DatabaseHelper.MESSAGES_TABLE, mixed))
        assertEquals(0L, countRows(DatabaseHelper.MESSAGES_TABLE, emptied))
        assertEquals(0L, countRows(DatabaseHelper.CONVERSATIONS_TABLE, emptied))
        assertEquals(1L, countRows(DatabaseHelper.MESSAGES_TABLE, draftOnly))
        assertEquals(1L, countRows(DatabaseHelper.CONVERSATIONS_TABLE, draftOnly))
        assertEquals(1L, countRows(DatabaseHelper.MESSAGES_TABLE, untouched))
    }

    @Test
    fun deleteOldMessages_whenNothingIsOld_changesNothing() {
        val conversation = seedConversation()
        seedMessage(conversation, status = INCOMING, ageMillis = CUTOFF - 1)

        val deletion = deleteOldMessages()

        assertTrue(deletion.affectedConversationIds.isEmpty())
        assertTrue(deletion.deletedConversationIds.isEmpty())
        assertEquals(1L, countRows(DatabaseHelper.MESSAGES_TABLE, conversation))
    }

    /** Database work is only allowed off the main thread. */
    private fun <T> onWorker(block: () -> T): T {
        var result: Result<T>? = null
        val thread = Thread({ result = runCatching(block) }, "old-messages-test-worker")
        thread.start()
        thread.join()
        return requireNotNull(result).getOrThrow()
    }

    private fun countOldMessages(): Long =
        onWorker { BugleDatabaseOperations.countMessagesOlderThan(database, NOW - CUTOFF) }

    private fun deleteOldMessages(): BugleDatabaseOperations.OldMessageDeletion =
        onWorker { BugleDatabaseOperations.deleteOldMessages(database, NOW - CUTOFF) }

    private fun seedConversation(): Long {
        val conversationId = database.insert(
            DatabaseHelper.CONVERSATIONS_TABLE,
            null,
            contentValuesOf(ConversationColumns.NAME to "conversation"),
        )
        assertTrue(conversationId >= 0)
        return conversationId
    }

    private fun seedMessage(conversationId: Long, status: Int, ageMillis: Long): Long {
        val messageId = database.insert(
            DatabaseHelper.MESSAGES_TABLE,
            null,
            contentValuesOf(
                MessageColumns.CONVERSATION_ID to conversationId,
                MessageColumns.SENDER_PARTICIPANT_ID to participantId(),
                MessageColumns.STATUS to status,
                MessageColumns.RECEIVED_TIMESTAMP to NOW - ageMillis,
                MessageColumns.SENT_TIMESTAMP to NOW - ageMillis,
            ),
        )
        assertTrue(messageId >= 0)
        return messageId
    }

    private var nextRecipient = 0

    /** Participants are unique per destination, so each message gets its own. */
    private fun participantId(): Long {
        val destination = "+1555550%03d".format(nextRecipient++)
        val participantId = database.insert(
            DatabaseHelper.PARTICIPANTS_TABLE,
            null,
            contentValuesOf(ParticipantColumns.NORMALIZED_DESTINATION to destination),
        )
        assertTrue("participant insert failed", participantId >= 0)
        return participantId
    }

    private fun countRows(table: String, conversationId: Long): Long {
        val idColumn = if (table == DatabaseHelper.CONVERSATIONS_TABLE) "_id" else "conversation_id"
        return database.queryNumEntries(table, "$idColumn=?", arrayOf(conversationId.toString()))
    }

    private companion object {
        private const val INCOMING = MessageData.BUGLE_STATUS_INCOMING_COMPLETE
        private const val CUTOFF = 30L * 24 * 60 * 60 * 1000
        private val NOW = 1_800_000_000_000L
    }
}
