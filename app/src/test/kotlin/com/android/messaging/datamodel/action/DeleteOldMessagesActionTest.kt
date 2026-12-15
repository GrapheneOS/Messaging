package com.android.messaging.datamodel.action

import android.app.job.JobScheduler
import android.content.Context
import androidx.core.content.contentValuesOf
import com.android.messaging.FactoryTestAccess
import com.android.messaging.R
import com.android.messaging.datamodel.BugleNotifications
import com.android.messaging.datamodel.DataModel
import com.android.messaging.datamodel.DatabaseHelper
import com.android.messaging.datamodel.DatabaseHelper.ConversationColumns
import com.android.messaging.datamodel.DatabaseHelper.MessageColumns
import com.android.messaging.datamodel.DatabaseHelper.PartColumns
import com.android.messaging.datamodel.DatabaseHelper.ParticipantColumns
import com.android.messaging.datamodel.DatabaseWrapper
import com.android.messaging.datamodel.MessagingContentProvider
import com.android.messaging.datamodel.createInMemoryActionSyncTestDatabase
import com.android.messaging.datamodel.data.MessageData
import com.android.messaging.sms.MmsUtils
import com.android.messaging.testutil.FakeBuglePrefs
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.util.BuglePrefsKeys
import com.android.messaging.util.NotificationChannelUtil
import com.android.messaging.util.PhoneUtils
import com.android.messaging.widget.WidgetConversationProvider
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.mockkStatic
import io.mockk.slot
import io.mockk.unmockkAll
import io.mockk.verify
import io.mockk.verifyOrder
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
internal class DeleteOldMessagesActionTest {

    private lateinit var context: Context
    private lateinit var database: DatabaseWrapper
    private lateinit var prefs: FakeBuglePrefs

    private val actionService = mockk<ActionService>()
    private val startedAction = slot<Action>()
    private var isDefaultSmsApp = true

    @Before
    fun setUp() {
        context = RuntimeEnvironment.getApplication().applicationContext
        prefs = FakeBuglePrefs()
        val dataModel = mockk<DataModel>(relaxed = true)
        val phoneUtils = mockk<PhoneUtils>(relaxed = true)
        every { phoneUtils.isDefaultSmsApp } answers { isDefaultSmsApp }
        installTestFactory(
            context = context,
            dataModel = dataModel,
            prefs = prefs,
            phoneUtils = phoneUtils,
        )
        every { dataModel.actionService } returns actionService
        every { actionService.startAction(capture(startedAction)) } just Runs
        database = createInMemoryActionSyncTestDatabase(context)
        every { dataModel.database } returns database

        mockkStatic(MmsUtils::class)
        every { MmsUtils.deleteOldMessages(any()) } returns 0
        mockkStatic(MessagingContentProvider::class)
        every { MessagingContentProvider.notifyMessagesChanged(any()) } just Runs
        every { MessagingContentProvider.notifyConversationListChanged() } just Runs
        mockkStatic(WidgetConversationProvider::class)
        every { WidgetConversationProvider.notifyConversationDeleted(any(), any()) } just Runs
        mockkStatic(BugleNotifications::class)
        every { BugleNotifications.update(any(), any()) } just Runs
        mockkObject(NotificationChannelUtil)
        every { NotificationChannelUtil.deleteChannel(any()) } just Runs
    }

    @After
    fun tearDown() {
        unmockkAll()
        FactoryTestAccess.reset()
    }

    @Test
    fun executeAction_whenRetentionIsOff_doesNotRequestBackgroundWork() {
        setRetentionDays(days = 0)

        DeleteOldMessagesAction.deleteOldMessagesNow()

        assertFalse(startedAction.captured.executeAndRequestWork())
    }

    @Test
    fun executeAction_whenNotTheDefaultSmsApp_doesNotRequestBackgroundWork() {
        setRetentionDays(days = 30)
        isDefaultSmsApp = false

        DeleteOldMessagesAction.deleteOldMessagesNow()

        assertFalse(startedAction.captured.executeAndRequestWork())
    }

    @Test
    fun executeAction_whenAPassRanRecently_skipsTheAutomaticPass() {
        setRetentionDays(days = 30)
        stampLastRunAt(System.currentTimeMillis())

        DeleteOldMessagesAction.deleteOldMessages()

        assertFalse(startedAction.captured.executeAndRequestWork())
    }

    @Test
    fun executeAction_runNowIgnoresTheRecentPassStamp() {
        setRetentionDays(days = 30)
        stampLastRunAt(System.currentTimeMillis())

        DeleteOldMessagesAction.deleteOldMessagesNow()

        assertTrue(startedAction.captured.executeAndRequestWork())
    }

    @Test
    fun executeAction_runNowStillRequiresRetentionToBeOn() {
        setRetentionDays(days = 0)

        DeleteOldMessagesAction.deleteOldMessagesNow()

        assertFalse(startedAction.captured.executeAndRequestWork())
    }

    @Test
    fun executeAction_afterTheMinimumInterval_runsTheAutomaticPass() {
        setRetentionDays(days = 30)
        val interval = DeleteOldMessagesAction.MIN_AUTOMATIC_RUN_INTERVAL_MILLIS
        stampLastRunAt(System.currentTimeMillis() - interval)

        DeleteOldMessagesAction.deleteOldMessages()

        assertTrue(startedAction.captured.executeAndRequestWork())
    }

    @Test
    fun doBackgroundWork_deletesOldMessagesKeepsNewOnesAndDraftsAndCleansUpAfterwards() {
        val now = System.currentTimeMillis()
        val cutoff = slot<Long>()
        every { MmsUtils.deleteOldMessages(capture(cutoff)) } returns 2
        setRetentionDays(days = 30)
        queuePassWithRetentionOn()
        val seeded = runOnWorkerResult {
            seedConversations().also { startedAction.captured.doBackgroundWork() }
        }

        // The new message and the draft stay, the old message goes
        assertEquals(2L, countMessages(seeded.mixed))
        assertEquals(1L, countRows(DatabaseHelper.CONVERSATIONS_TABLE, seeded.mixed))
        assertEquals(0L, countMessages(seeded.emptied))
        assertEquals(0L, countRows(DatabaseHelper.CONVERSATIONS_TABLE, seeded.emptied))
        assertEquals(0L, countRows(DatabaseHelper.PARTS_TABLE))
        assertEquals(1L, countMessages(seeded.untouched))
        assertEquals(1L, countRows(DatabaseHelper.CONVERSATIONS_TABLE, seeded.untouched))
        // A draft keeps its conversation alive
        assertEquals(1L, countMessages(seeded.draftOnly))
        assertEquals(1L, countRows(DatabaseHelper.CONVERSATIONS_TABLE, seeded.draftOnly))
        // The cutoff falls on a whole second so that it converts exactly for MMS
        assertEquals(0L, cutoff.captured % 1000)
        val earliestCutoff = now - 30 * DAY_MILLIS - SECOND_MILLIS
        val latestCutoff = now - 30 * DAY_MILLIS + MINUTE_MILLIS
        assertTrue(cutoff.captured in earliestCutoff..latestCutoff)
        verify(exactly = 1) { MmsUtils.deleteOldMessages(cutoff.captured) }
        verify(exactly = 1) {
            MessagingContentProvider.notifyMessagesChanged(seeded.mixed.toString())
        }
        verify(exactly = 1) {
            MessagingContentProvider.notifyMessagesChanged(seeded.emptied.toString())
        }
        verify(exactly = 1) {
            MessagingContentProvider.notifyMessagesChanged(seeded.draftOnly.toString())
        }
        verify(exactly = 0) {
            MessagingContentProvider.notifyMessagesChanged(seeded.untouched.toString())
        }
        // The UI learns about the deletion before telephony, which can take seconds
        verifyOrder {
            MessagingContentProvider.notifyMessagesChanged(any())
            MmsUtils.deleteOldMessages(any())
        }
        verify(exactly = 1) {
            WidgetConversationProvider.notifyConversationDeleted(context, seeded.emptied.toString())
        }
        verify(exactly = 0) {
            WidgetConversationProvider.notifyConversationDeleted(
                context,
                seeded.draftOnly.toString(),
            )
        }
        verify(exactly = 1) { NotificationChannelUtil.deleteChannel(seeded.emptied.toString()) }
        verify(exactly = 0) { NotificationChannelUtil.deleteChannel(seeded.mixed.toString()) }
        verify(exactly = 1) { BugleNotifications.update(any(), any()) }
        val stamp = prefs.getLong(BuglePrefsKeys.LAST_MESSAGE_RETENTION_RUN_TIME, -1L)
        assertTrue(stamp in now..(now + MINUTE_MILLIS))
    }

    @Test
    fun doBackgroundWork_whenNothingIsOld_stillSweepsTelephonyButDoesNotNotify() {
        setRetentionDays(days = 30)
        queuePassWithRetentionOn()

        runOnWorker {
            seedConversation(name = "C", newMessage())
            startedAction.captured.doBackgroundWork()
        }

        verify(exactly = 1) { MmsUtils.deleteOldMessages(any()) }
        verify(exactly = 0) { MessagingContentProvider.notifyConversationListChanged() }
        verify(exactly = 0) { MessagingContentProvider.notifyMessagesChanged(any()) }
        verify(exactly = 0) { BugleNotifications.update(any(), any()) }
        verify(exactly = 0) { NotificationChannelUtil.deleteChannel(any()) }
        assertTrue(prefs.getLong(BuglePrefsKeys.LAST_MESSAGE_RETENTION_RUN_TIME, -1L) > 0)
    }

    @Test
    fun doBackgroundWork_whenRetentionWasTurnedOffAfterQueuing_doesNothing() {
        setRetentionDays(days = 30)
        queuePassWithRetentionOn()
        setRetentionDays(days = 0)
        val conversation = runOnWorkerResult {
            seedConversation(name = "A", oldMessage()).also {
                startedAction.captured.doBackgroundWork()
            }
        }

        assertEquals(1L, countMessages(conversation))
        verify(exactly = 0) { MmsUtils.deleteOldMessages(any()) }
        verify(exactly = 0) { MessagingContentProvider.notifyConversationListChanged() }
    }

    @Test
    fun doBackgroundWork_leavesTheLatestMessageOfASurvivingConversationAndDropsItForADraft() {
        setRetentionDays(days = 30)
        queuePassWithRetentionOn()
        val seeded = runOnWorkerResult {
            seedConversations().also { startedAction.captured.doBackgroundWork() }
        }

        // Still has a newest message: its metadata still points at it
        assertEquals(
            onlyMessageId(seeded.mixed, excludeDrafts = true).toString(),
            conversationValue(seeded.mixed, ConversationColumns.LATEST_MESSAGE_ID),
        )
        assertEquals("snippet", conversationValue(seeded.mixed, ConversationColumns.SNIPPET_TEXT))
        // Only a draft left: it looks like a conversation that never held a message
        assertNull(conversationValue(seeded.draftOnly, ConversationColumns.LATEST_MESSAGE_ID))
        assertNull(conversationValue(seeded.draftOnly, ConversationColumns.SNIPPET_TEXT))
        assertEquals(
            conversationValue(seeded.draftOnly, ConversationColumns.SORT_TIMESTAMP),
            databaseValue(
                DatabaseHelper.MESSAGES_TABLE,
                MessageColumns.RECEIVED_TIMESTAMP,
                seeded.draftOnly,
            ),
        )
    }

    @Test
    fun doBackgroundWork_deletesFailedMessagesButNeverDrafts() {
        setRetentionDays(days = 30)
        queuePassWithRetentionOn()
        val conversation = runOnWorkerResult {
            seedConversation(
                name = "F",
                SeedMessage(MessageData.BUGLE_STATUS_OUTGOING_FAILED, 40 * DAY_MILLIS),
                SeedMessage(MessageData.BUGLE_STATUS_OUTGOING_DRAFT, 40 * DAY_MILLIS),
            ).also { startedAction.captured.doBackgroundWork() }
        }

        assertEquals(1L, countMessages(conversation))
        assertEquals(
            MessageData.BUGLE_STATUS_OUTGOING_DRAFT,
            onlyMessageStatus(conversation),
        )
    }

    @Test
    fun doBackgroundWork_whenTheSmsRoleMovedOnAfterQueuing_doesNothing() {
        setRetentionDays(days = 30)
        queuePassWithRetentionOn()
        isDefaultSmsApp = false
        val conversation = runOnWorkerResult {
            seedConversation(name = "A", oldMessage()).also {
                startedAction.captured.doBackgroundWork()
            }
        }

        assertEquals(1L, countMessages(conversation))
        verify(exactly = 0) { MmsUtils.deleteOldMessages(any()) }
        verify(exactly = 0) { MessagingContentProvider.notifyMessagesChanged(any()) }
    }

    @Test
    fun executeAction_keepsTheDailyJobInStepWithTheSetting() {
        val jobScheduler = context.getSystemService(JobScheduler::class.java)
        setRetentionDays(days = 0)
        DeleteOldMessagesAction.deleteOldMessages()
        assertNull(shadowOf(jobScheduler).getPendingJob(RETENTION_JOB_ID))

        setRetentionDays(days = 30)
        DeleteOldMessagesAction.deleteOldMessages()
        assertTrue(startedAction.captured.executeAndRequestWork())
        assertNotNull(shadowOf(jobScheduler).getPendingJob(RETENTION_JOB_ID))
    }

    @Test
    fun getRetentionDays_unknownValueKeepsEverything() {
        prefs.putInt(context.getString(R.string.message_retention_pref_key), 60)

        assertEquals(0, DeleteOldMessagesAction.getRetentionDays(context))
    }

    private class SeededConversations(
        val mixed: Long,
        val emptied: Long,
        val untouched: Long,
        val draftOnly: Long,
    )

    /** Conversations that cover every shape a pass can meet. */
    private fun seedConversations(): SeededConversations {
        val mixed = seedConversation(name = "A", oldMessage(), newMessage(), oldDraft())
        val emptied = seedConversation(name = "B", oldMessage())
        val untouched = seedConversation(name = "C", newMessage())
        val draftOnly = seedConversation(name = "D", oldMessage(), oldDraft())
        seedPart(messageId = onlyMessageId(emptied), conversationId = emptied)
        return SeededConversations(mixed, emptied, untouched, draftOnly)
    }

    private fun oldMessage() =
        SeedMessage(MessageData.BUGLE_STATUS_INCOMING_COMPLETE, 40 * DAY_MILLIS)

    private fun newMessage() =
        SeedMessage(MessageData.BUGLE_STATUS_INCOMING_COMPLETE, DAY_MILLIS)

    private fun oldDraft() = SeedMessage(MessageData.BUGLE_STATUS_OUTGOING_DRAFT, 40 * DAY_MILLIS)

    private fun setRetentionDays(days: Int) {
        prefs.putInt(context.getString(R.string.message_retention_pref_key), days)
    }

    private fun stampLastRunAt(timestamp: Long) {
        prefs.putLong(BuglePrefsKeys.LAST_MESSAGE_RETENTION_RUN_TIME, timestamp)
    }

    /** Queues a pass through the action service the way the app does. */
    private fun queuePassWithRetentionOn() {
        DeleteOldMessagesAction.deleteOldMessagesNow()
        assertTrue(startedAction.captured.executeAndRequestWork())
    }

    private fun Action.executeAndRequestWork(): Boolean {
        executeAction()
        return hasBackgroundActions()
    }

    /** Database work is only allowed off the main thread. */
    private fun <T> runOnWorkerResult(block: () -> T): T {
        var result: Result<T>? = null
        val thread = Thread(
            { result = runCatching(block) },
            "retention-test-worker",
        )
        thread.start()
        thread.join()
        return requireNotNull(result).getOrThrow()
    }

    private fun runOnWorker(block: () -> Unit) {
        runOnWorkerResult(block)
    }

    private var nextRecipient = 0

    private fun seedConversation(name: String, vararg messages: SeedMessage): Long {
        // Participants are unique per destination, so each conversation gets its own
        val destination = "+1555550%03d".format(nextRecipient++)
        val participantId = database.insert(
            DatabaseHelper.PARTICIPANTS_TABLE,
            null,
            contentValuesOf(ParticipantColumns.NORMALIZED_DESTINATION to destination),
        )
        assertTrue("participant insert failed", participantId >= 0)
        val conversationId = database.insert(
            DatabaseHelper.CONVERSATIONS_TABLE,
            null,
            contentValuesOf(ConversationColumns.NAME to name),
        )
        assertTrue("conversation insert failed", conversationId >= 0)
        messages.forEach { message ->
            val timestamp = System.currentTimeMillis() - message.ageMillis
            val messageId = database.insert(
                DatabaseHelper.MESSAGES_TABLE,
                null,
                contentValuesOf(
                    MessageColumns.CONVERSATION_ID to conversationId,
                    MessageColumns.SENDER_PARTICIPANT_ID to participantId,
                    MessageColumns.SELF_PARTICIPANT_ID to participantId,
                    MessageColumns.STATUS to message.status,
                    MessageColumns.SEEN to 1,
                    MessageColumns.READ to 1,
                    MessageColumns.RECEIVED_TIMESTAMP to timestamp,
                    MessageColumns.SENT_TIMESTAMP to timestamp,
                ),
            )
            assertTrue("message insert failed", messageId >= 0)
        }
        // Describe the newest message the way inserting it would
        val (newestId, newestTimestamp) = newestMessage(conversationId)
        database.update(
            DatabaseHelper.CONVERSATIONS_TABLE,
            contentValuesOf(
                ConversationColumns.LATEST_MESSAGE_ID to newestId,
                ConversationColumns.SNIPPET_TEXT to "snippet",
                ConversationColumns.SORT_TIMESTAMP to newestTimestamp,
            ),
            "_id=?",
            arrayOf(conversationId.toString()),
        )
        return conversationId
    }

    private fun seedPart(messageId: Long, conversationId: Long) {
        val partId = database.insert(
            DatabaseHelper.PARTS_TABLE,
            null,
            contentValuesOf(
                PartColumns.MESSAGE_ID to messageId,
                PartColumns.CONVERSATION_ID to conversationId,
                PartColumns.TEXT to "old",
            ),
        )
        assertTrue("part insert failed", partId >= 0)
    }

    private fun onlyMessageId(conversationId: Long, excludeDrafts: Boolean = false): Long {
        return database.query(
            DatabaseHelper.MESSAGES_TABLE,
            arrayOf(MessageColumns._ID),
            selectionFor(conversationId, excludeDrafts),
            arrayOf(conversationId.toString()),
            null,
            null,
            null,
        ).use { cursor ->
            assertTrue(cursor.moveToFirst())
            cursor.getLong(0)
        }
    }

    private fun onlyMessageStatus(conversationId: Long): Int = runOnWorkerResult {
        database.query(
            DatabaseHelper.MESSAGES_TABLE,
            arrayOf(MessageColumns.STATUS),
            selectionFor(conversationId, excludeDrafts = false),
            arrayOf(conversationId.toString()),
            null,
            null,
            null,
        ).use { cursor ->
            assertTrue(cursor.moveToFirst())
            cursor.getInt(0)
        }
    }

    private fun selectionFor(conversationId: Long, excludeDrafts: Boolean): String {
        val selection = StringBuilder("${MessageColumns.CONVERSATION_ID}=?")
        if (excludeDrafts) {
            val drafts = MessageData.BUGLE_STATUS_OUTGOING_DRAFT
            selection.append(" AND ${MessageColumns.STATUS}!=$drafts")
        }
        return selection.toString()
    }

    private fun conversationValue(conversationId: Long, column: String): String? =
        databaseValue(DatabaseHelper.CONVERSATIONS_TABLE, column, conversationId)

    /** A column of the only row of [table] whose `_id` or `conversation_id` is [id]. */
    private fun databaseValue(table: String, column: String, id: Long): String? =
        runOnWorkerResult {
            val idColumn = when (table) {
                DatabaseHelper.CONVERSATIONS_TABLE -> "_id"
                else -> "conversation_id"
            }
            database.query(
                table,
                arrayOf(column),
                "$idColumn=?",
                arrayOf(id.toString()),
                null,
                null,
                null,
            ).use { cursor ->
                if (cursor.moveToFirst()) cursor.getString(0) else null
            }
        }

    /** The newest message, which the conversation row's metadata describes. */
    private fun newestMessage(conversationId: Long): Pair<Long, Long> {
        return database.query(
            DatabaseHelper.MESSAGES_TABLE,
            arrayOf(MessageColumns._ID, MessageColumns.RECEIVED_TIMESTAMP),
            "${MessageColumns.CONVERSATION_ID}=?",
            arrayOf(conversationId.toString()),
            null,
            null,
            "${MessageColumns.RECEIVED_TIMESTAMP} DESC",
            "1",
        ).use { cursor ->
            assertTrue(cursor.moveToFirst())
            cursor.getLong(0) to cursor.getLong(1)
        }
    }

    private fun countMessages(conversationId: Long): Long {
        return countRows(
            DatabaseHelper.MESSAGES_TABLE,
            conversationId,
            idColumn = "conversation_id",
        )
    }

    private fun countRows(table: String): Long = runOnWorkerResult {
        database.queryNumEntries(table, null, null)
    }

    private fun countRows(table: String, id: Long, idColumn: String = "_id"): Long =
        runOnWorkerResult {
            database.queryNumEntries(table, "$idColumn=?", arrayOf(id.toString()))
        }

    private data class SeedMessage(
        val status: Int,
        val ageMillis: Long,
    )

    private companion object {
        private const val DAY_MILLIS = 24L * 60 * 60 * 1000
        private const val MINUTE_MILLIS = 60L * 1000
        private const val RETENTION_JOB_ID = 1002
        private const val SECOND_MILLIS = 1000L
    }
}
