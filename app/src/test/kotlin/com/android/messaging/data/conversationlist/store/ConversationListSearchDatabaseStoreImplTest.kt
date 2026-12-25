package com.android.messaging.data.conversationlist.store

import android.content.Context
import androidx.core.content.contentValuesOf
import com.android.messaging.FactoryTestAccess
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversationlist.model.SearchableMessage
import com.android.messaging.data.conversationlist.model.SearchableParticipant
import com.android.messaging.datamodel.DataModel
import com.android.messaging.datamodel.DatabaseHelper
import com.android.messaging.datamodel.DatabaseHelper.ConversationColumns
import com.android.messaging.datamodel.DatabaseHelper.ConversationParticipantsColumns
import com.android.messaging.datamodel.DatabaseHelper.MessageColumns
import com.android.messaging.datamodel.DatabaseHelper.PartColumns
import com.android.messaging.datamodel.DatabaseHelper.ParticipantColumns
import com.android.messaging.datamodel.DatabaseWrapper
import com.android.messaging.datamodel.createInMemoryActionSyncTestDatabase
import com.android.messaging.datamodel.data.MessageData
import com.android.messaging.datamodel.data.ParticipantData
import com.android.messaging.datamodel.freeDisk
import com.android.messaging.datamodel.simulateFullDisk
import com.android.messaging.testutil.installTestFactory
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkAll
import kotlinx.collections.immutable.ImmutableList
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

@RunWith(RobolectricTestRunner::class)
internal class ConversationListSearchDatabaseStoreImplTest {

    private val context: Context = RuntimeEnvironment.getApplication().applicationContext
    private lateinit var db: DatabaseWrapper
    private val store = ConversationListSearchDatabaseStoreImpl()

    @Before
    fun setUp() {
        installTestFactory(
            context = context,
            dataModel = mockk<DataModel>(relaxed = true) {
                every { database } answers { db }
            },
        )
        db = createInMemoryActionSyncTestDatabase(context = context)
        DatabaseHelper.ensurePartsTextIndex(db.database)
    }

    @After
    fun tearDown() {
        db.database.close()
        unmockkAll()
        FactoryTestAccess.reset()
    }

    @Test
    fun readParticipants_groupsEachConversationsParticipantsUnderIt() {
        val anna = db.insertParticipant(
            destination = ANNA_DESTINATION,
            fullName = "Anna Smith",
            firstName = "Anna",
        )
        val bob = db.insertParticipant(
            destination = BOB_DESTINATION,
            fullName = null,
            firstName = null,
        )
        val direct = db.insertConversation(participantIds = listOf(anna))
        val group = db.insertConversation(participantIds = listOf(anna, bob))

        val participants = store.readParticipants()

        assertEquals(
            mapOf(
                direct to listOf(annaParticipant()),
                group to listOf(annaParticipant(), bobParticipant()),
            ),
            participants,
        )
    }

    @Test
    fun readParticipants_participantInNoConversation_isLeftOut() {
        db.insertParticipant(
            destination = ANNA_DESTINATION,
            fullName = "Anna Smith",
            firstName = "Anna",
        )

        assertTrue(store.readParticipants().isEmpty())
    }

    @Test
    fun findMessages_matchesWordStartsIgnoringCaseAndAccentsNewestFirst() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val older = db.insertMessage(
            conversationId = conversation,
            text = "Café tomorrow?",
            timestamp = 1L,
        )
        val newer = db.insertMessage(
            conversationId = conversation,
            text = "CAFETERIA lunch",
            timestamp = 2L,
        )
        db.insertMessage(conversationId = conversation, text = "decaf only", timestamp = 3L)

        assertEquals(listOf(newer, older), findMessages(query = "cafe").map { it.messageId })
    }

    @Test
    fun findMessages_cyrillicInAnotherCase_findsTheMessage() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = "Привет, как дела?")

        assertEquals(listOf(message), findMessages(query = "ПРИВ").map { it.messageId })
    }

    @Test
    fun findMessages_everyWordHasToMatch() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val both = db.insertMessage(conversationId = conversation, text = "Lunch at noon")
        db.insertMessage(conversationId = conversation, text = "Lunch later")

        assertEquals(listOf(both), findMessages(query = "noon lunch").map { it.messageId })
    }

    @Test
    fun findMessages_queryWithTextIndexSyntax_matchesItsWordsAsTheyAre() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val withEveryWord = db.insertMessage(conversationId = conversation, text = "Lunch or noon?")
        db.insertMessage(conversationId = conversation, text = "Lunch")

        val messages = findMessages(query = "\"lunch\" OR -noon* (")

        assertEquals(listOf(withEveryWord), messages.map { it.messageId })
    }

    @Test
    fun findMessages_queryWithoutLettersOrDigits_findsNothing() {
        val conversation = db.insertConversation(participantIds = emptyList())
        db.insertMessage(conversationId = conversation, text = "?!")

        assertTrue(findMessages(query = " ?! ").isEmpty())
    }

    @Test
    fun findMessages_leavesOutDrafts() {
        val conversation = db.insertConversation(participantIds = emptyList())
        db.insertMessage(
            conversationId = conversation,
            text = "Lunch draft",
            status = MessageData.BUGLE_STATUS_OUTGOING_DRAFT,
        )

        assertTrue(findMessages(query = "lunch").isEmpty())
    }

    @Test
    fun findMessages_namesTheSenderTheWayTheConversationListDoes() {
        val anna = db.insertParticipant(
            destination = ANNA_DESTINATION,
            fullName = "Anna Smith",
            firstName = "Anna",
        )
        val bob = db.insertParticipant(
            destination = BOB_DESTINATION,
            fullName = "Bob Jones",
            firstName = null,
        )
        val unknown = db.insertParticipant(
            destination = UNKNOWN_DESTINATION,
            fullName = null,
            firstName = null,
        )
        val conversation = db.insertConversation(participantIds = listOf(anna, bob, unknown))
        val fromAnna = db.insertMessage(
            conversationId = conversation,
            text = "lunch 1",
            senderId = anna,
        )
        db.insertMessage(
            conversationId = conversation,
            text = "lunch 2",
            senderId = bob,
            timestamp = 2L,
        )
        db.insertMessage(
            conversationId = conversation,
            text = "lunch 3",
            senderId = unknown,
            timestamp = 3L,
        )
        db.insertMessage(
            conversationId = conversation,
            text = "lunch 4",
            status = MessageData.BUGLE_STATUS_OUTGOING_COMPLETE,
            timestamp = 4L,
        )

        val messages = findMessages(query = "lunch")

        assertEquals(
            listOf(null, UNKNOWN_DESTINATION, "Bob Jones", "Anna"),
            messages.map { it.senderName },
        )
        assertEquals(listOf(false, true, true, true), messages.map { it.isIncoming })
        assertEquals(
            SearchableMessage(
                messageId = fromAnna,
                conversationId = conversation,
                text = "lunch 1",
                receivedTimestamp = 1L,
                isIncoming = true,
                senderName = "Anna",
            ),
            messages.last(),
        )
    }

    @Test
    fun findMessages_messageWithSeveralMatchingParts_isFoundOnceWithItsFirstPart() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(
            conversationId = conversation,
            text = "Lunch first",
            moreTexts = listOf("Lunch second"),
        )

        val messages = findMessages(query = "lunch")

        assertEquals(listOf(message), messages.map { it.messageId })
        assertEquals(listOf("Lunch first"), messages.map { it.text })
    }

    @Test
    fun findMessages_messagesWithSeveralMatchingParts_eachCountOnceTowardsTheLimit() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val messages = (1..RESULTS_LIMIT).map { index ->
            db.insertMessage(
                conversationId = conversation,
                text = "Lunch $index",
                timestamp = index.toLong(),
                moreTexts = listOf("Lunch again"),
            )
        }

        assertEquals(messages.reversed(), findMessages(query = "lunch").map { it.messageId })
    }

    @Test
    fun findMessages_lettersWithoutADecomposition_matchTheirPlainForms() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val lodz = db.insertMessage(conversationId = conversation, text = "Łódź tomorrow")
        val strasse = db.insertMessage(conversationId = conversation, text = "Hauptstraße 5")
        val orsted = db.insertMessage(conversationId = conversation, text = "Ørsted Park")

        assertEquals(listOf(lodz), findMessages(query = "lodz").map { it.messageId })
        assertEquals(listOf(strasse), findMessages(query = "HAUPTSTRASSE").map { it.messageId })
        assertEquals(listOf(orsted), findMessages(query = "orsted").map { it.messageId })
    }

    @Test
    fun findMessages_greekWithAccentsAndAFinalSigma_matchesInAnyCase() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = "Καλημέρα σας")

        assertEquals(
            listOf(message),
            findMessages(query = "ΚΑΛΗΜΕΡΑ ΣΑΣ").map { it.messageId },
        )
    }

    @Test
    fun findMessages_digitsOfOtherScripts_matchTheirAsciiDigits() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val arabicIndic = db.insertMessage(conversationId = conversation, text = "Room ٣٤")
        val ascii = db.insertMessage(conversationId = conversation, text = "Gate 56")

        assertEquals(listOf(arabicIndic), findMessages(query = "34").map { it.messageId })
        assertEquals(listOf(ascii), findMessages(query = "٥٦").map { it.messageId })
    }

    @Test
    fun findMessages_scriptsWrittenWithoutSpaces_matchAnywhereInASentence() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val japanese = db.insertMessage(conversationId = conversation, text = "明日東京に行きます")
        val chinese = db.insertMessage(conversationId = conversation, text = "我们明天见")
        val thai = db.insertMessage(conversationId = conversation, text = "สวัสดีครับ")

        assertEquals(listOf(japanese), findMessages(query = "東京").map { it.messageId })
        assertEquals(listOf(japanese), findMessages(query = "京に").map { it.messageId })
        assertEquals(listOf(chinese), findMessages(query = "明天").map { it.messageId })
        assertEquals(listOf(thai), findMessages(query = "ครับ").map { it.messageId })
    }

    @Test
    fun findMessages_lettersInsideAWordWithMarks_doNotStartAWord() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = "नमस्ते दोस्त")

        assertEquals(emptyList<MessageId>(), findMessages(query = "ते").map { it.messageId })
        assertEquals(listOf(message), findMessages(query = "नम").map { it.messageId })
    }

    @Test
    fun findMessages_queryOfThousandsOfWords_findsTheMessagesWithItsFirstWords() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = MANY_WORDS)

        assertEquals(
            listOf(message),
            findMessages(query = MANY_WORDS.repeatedSpaced()).map { it.messageId },
        )
    }

    @Test
    fun findMessages_repeatedWords_countOnceTowardsTheWordLimit() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val both = db.insertMessage(conversationId = conversation, text = "Lunch at noon")
        db.insertMessage(conversationId = conversation, text = "Lunch later")

        assertEquals(
            listOf(both),
            findMessages(query = "lunch ".repeat(QUERY_REPEATS * 2) + "noon").map { it.messageId },
        )
    }

    @Test
    fun findMessages_unspacedQueryOfThousandsOfCharacters_findsTheMessagesWithItsFirstOnes() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = MANY_HAN_CHARACTERS)

        assertEquals(
            listOf(message),
            findMessages(query = MANY_HAN_CHARACTERS.repeat(QUERY_REPEATS)).map { it.messageId },
        )
    }

    @Test
    fun findMessages_withoutTheIndex_queryOfThousandsOfWords_findsMessagesWithItsFirstWords() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = MANY_WORDS)
        db.execSQL("DROP TRIGGER ${DatabaseHelper.PARTS_TEXT_INDEX_INSERT_TRIGGER}")

        assertEquals(
            listOf(message),
            findMessages(query = MANY_WORDS.repeatedSpaced()).map { it.messageId },
        )
    }

    @Test
    fun findMessages_whenTheIndexCannotBeRead_findsNothing() {
        val conversation = db.insertConversation(participantIds = emptyList())
        db.insertMessage(conversationId = conversation, text = "Lunch")
        indexChangedParts()
        db.execSQL("DROP TABLE ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}")

        assertTrue(store.findMessages(query = "lunch").isEmpty())
    }

    @Test
    fun indexChangedParts_moreChangedPartsThanTheLimit_indexesThemABatchAtATime() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val (first, second, third) = (1..3).map { index ->
            db.insertMessage(
                conversationId = conversation,
                text = "Lunch $index",
                timestamp = index.toLong(),
            )
        }

        assertTrue(store.indexChangedParts(limit = 2))
        assertEquals(
            listOf(second, first),
            store.findMessages(query = "lunch").map { it.messageId },
        )

        assertFalse(store.indexChangedParts(limit = 2))
        assertEquals(
            listOf(third, second, first),
            store.findMessages(query = "lunch").map { it.messageId },
        )
    }

    @Test
    fun indexChangedParts_editedPart_isFoundByItsNewTextOnly() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = "Draft wording")
        indexChangedParts()

        db.execSQL(
            "UPDATE ${DatabaseHelper.PARTS_TABLE} SET ${PartColumns.TEXT} = 'Final wording' " +
                "WHERE ${PartColumns.MESSAGE_ID} = ${message.value}",
        )

        assertEquals(listOf(message), findMessages(query = "final").map { it.messageId })
        assertTrue(findMessages(query = "draft").isEmpty())
    }

    @Test
    fun indexChangedParts_partQueuedAgainWhileIndexed_replacesItsEntry() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = "Lunch")
        indexChangedParts()
        db.execSQL(
            "INSERT INTO ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE} " +
                "SELECT ${PartColumns._ID} FROM ${DatabaseHelper.PARTS_TABLE}",
        )

        assertTrue(store.indexChangedParts(limit = 1))
        assertFalse(store.indexChangedParts(limit = 1))
        assertEquals(listOf(message), store.findMessages(query = "lunch").map { it.messageId })
    }

    @Test
    fun indexChangedParts_withoutTheTextIndex_indexesNothing() {
        val conversation = db.insertConversation(participantIds = emptyList())
        db.insertMessage(conversationId = conversation, text = "Lunch")
        db.execSQL("DROP TRIGGER ${DatabaseHelper.PARTS_TEXT_INDEX_INSERT_TRIGGER}")

        assertFalse(store.indexChangedParts(limit = 1))
    }

    @Test
    fun indexChangedParts_onAFullDisk_keepsThePartsForTheNextTry() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val messages = (1..FULL_DISK_MESSAGE_COUNT).map { index ->
            db.insertMessage(
                conversationId = conversation,
                text = "Lunch $index " + MANY_WORDS,
                timestamp = index.toLong(),
            )
        }
        db.database.simulateFullDisk()

        assertFalse(store.indexChangedParts(limit = FULL_DISK_MESSAGE_COUNT))
        assertTrue(
            "the fixture no longer fills the disk, so the failure path never ran",
            store.findMessages(query = "lunch").isEmpty(),
        )

        db.database.freeDisk()

        assertEquals(messages.reversed(), findMessages(query = "lunch").map { it.messageId })
    }

    @Test
    fun findMessages_withoutTheTextIndex_stillFindsTheMessagesByScanningTheirText() {
        val conversation = db.insertConversation(participantIds = emptyList())
        val message = db.insertMessage(conversationId = conversation, text = "See you at LUNCH")
        db.execSQL("DROP TRIGGER ${DatabaseHelper.PARTS_TEXT_INDEX_INSERT_TRIGGER}")

        assertEquals(listOf(message), findMessages(query = "lunch").map { it.messageId })
    }

    private fun findMessages(query: String): ImmutableList<SearchableMessage> {
        indexChangedParts()
        return store.findMessages(query = query)
    }

    private fun indexChangedParts() {
        var hasMore = true
        while (hasMore) {
            hasMore = store.indexChangedParts(limit = INDEX_BATCH_LIMIT)
        }
    }

    private fun String.repeatedSpaced(): String {
        return List(QUERY_REPEATS) { this }.joinToString(separator = " ")
    }

    private fun annaParticipant(): SearchableParticipant {
        return SearchableParticipant(
            fullName = "Anna Smith",
            firstName = "Anna",
            displayDestination = ANNA_DESTINATION,
            normalizedDestination = ANNA_DESTINATION,
        )
    }

    private fun bobParticipant(): SearchableParticipant {
        return SearchableParticipant(
            fullName = null,
            firstName = null,
            displayDestination = BOB_DESTINATION,
            normalizedDestination = BOB_DESTINATION,
        )
    }

    private fun DatabaseWrapper.insertParticipant(
        destination: String,
        fullName: String?,
        firstName: String?,
    ): Long {
        return insert(
            DatabaseHelper.PARTICIPANTS_TABLE,
            null,
            contentValuesOf(
                ParticipantColumns.SUB_ID to ParticipantData.OTHER_THAN_SELF_SUB_ID,
                ParticipantColumns.NORMALIZED_DESTINATION to destination,
                ParticipantColumns.SEND_DESTINATION to destination,
                ParticipantColumns.DISPLAY_DESTINATION to destination,
                ParticipantColumns.FULL_NAME to fullName,
                ParticipantColumns.FIRST_NAME to firstName,
            ),
        )
    }

    private fun DatabaseWrapper.insertConversation(participantIds: List<Long>): ConversationId {
        val conversationId = insert(
            DatabaseHelper.CONVERSATIONS_TABLE,
            null,
            contentValuesOf(
                ConversationColumns.PARTICIPANT_COUNT to participantIds.size,
            ),
        )

        participantIds.forEach { participantId ->
            insert(
                DatabaseHelper.CONVERSATION_PARTICIPANTS_TABLE,
                null,
                contentValuesOf(
                    ConversationParticipantsColumns.CONVERSATION_ID to conversationId,
                    ConversationParticipantsColumns.PARTICIPANT_ID to participantId,
                ),
            )
        }

        return ConversationId(conversationId.toString())
    }

    private fun DatabaseWrapper.insertMessage(
        conversationId: ConversationId,
        text: String,
        timestamp: Long = 1L,
        status: Int = MessageData.BUGLE_STATUS_INCOMING_COMPLETE,
        senderId: Long? = null,
        moreTexts: List<String> = emptyList(),
    ): MessageId {
        val messageId = insert(
            DatabaseHelper.MESSAGES_TABLE,
            null,
            contentValuesOf(
                MessageColumns.CONVERSATION_ID to conversationId.value,
                MessageColumns.RECEIVED_TIMESTAMP to timestamp,
                MessageColumns.STATUS to status,
                MessageColumns.SENDER_PARTICIPANT_ID to senderId,
            ),
        )

        (listOf(text) + moreTexts).forEach { partText ->
            insert(
                DatabaseHelper.PARTS_TABLE,
                null,
                contentValuesOf(
                    PartColumns.MESSAGE_ID to messageId,
                    PartColumns.CONVERSATION_ID to conversationId.value,
                    PartColumns.TEXT to partText,
                ),
            )
        }

        return MessageId(messageId.toString())
    }

    private companion object {
        private const val ANNA_DESTINATION = "+15550100"
        private const val BOB_DESTINATION = "+15550101"
        private const val UNKNOWN_DESTINATION = "+15550102"

        private const val INDEX_BATCH_LIMIT = 50
        private const val RESULTS_LIMIT = 200
        private const val FULL_DISK_MESSAGE_COUNT = 50
        private const val QUERY_REPEATS = 50
        private const val MANY_COUNT = 100
        private const val FIRST_HAN_CHARACTER = 0x4E00

        private val MANY_WORDS = List(MANY_COUNT) { index -> "word$index" }
            .joinToString(separator = " ")
        private val MANY_HAN_CHARACTERS = List(MANY_COUNT) { index ->
            (FIRST_HAN_CHARACTER + index).toChar()
        }.joinToString(separator = "")
    }
}
