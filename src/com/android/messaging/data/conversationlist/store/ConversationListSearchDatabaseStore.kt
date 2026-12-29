package com.android.messaging.data.conversationlist.store

import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversationlist.matcher.messageIndexText
import com.android.messaging.data.conversationlist.matcher.messageIndexTokens
import com.android.messaging.data.conversationlist.matcher.messageSearchWords
import com.android.messaging.data.conversationlist.model.SearchableMessage
import com.android.messaging.data.conversationlist.model.SearchableParticipant
import com.android.messaging.datamodel.DataModel
import com.android.messaging.datamodel.DatabaseHelper
import com.android.messaging.datamodel.DatabaseHelper.ConversationParticipantsColumns
import com.android.messaging.datamodel.DatabaseHelper.MessageColumns
import com.android.messaging.datamodel.DatabaseHelper.PartColumns
import com.android.messaging.datamodel.DatabaseHelper.ParticipantColumns
import com.android.messaging.datamodel.data.MessageData
import com.android.messaging.util.LogUtil
import com.android.messaging.util.db.ext.getInt
import com.android.messaging.util.db.ext.getLong
import com.android.messaging.util.db.ext.getStringOrNull
import com.android.messaging.util.db.ext.withTransaction
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap

internal interface ConversationListSearchDatabaseStore {

    fun readParticipants(): ImmutableMap<ConversationId, ImmutableList<SearchableParticipant>>

    /**
     * The newest messages with a word starting with each word of the query, drafts left out.
     */
    fun findMessages(query: String): ImmutableList<SearchableMessage>

    /**
     * Indexes the text of up to [limit] parts that changed since they were last indexed, and
     * tells whether any may be left.
     */
    fun indexChangedParts(limit: Int): Boolean
}

internal class ConversationListSearchDatabaseStoreImpl @Inject constructor() :
    ConversationListSearchDatabaseStore {

    override fun readParticipants():
        ImmutableMap<ConversationId, ImmutableList<SearchableParticipant>> {
        val rows = DataModel.get().database.rawQuery(PARTICIPANTS_SQL, null).use { cursor ->
            buildList {
                while (cursor.moveToNext()) {
                    val conversationId = ConversationId.fromOrNull(
                        value = cursor.getStringOrNull(
                            ConversationParticipantsColumns.CONVERSATION_ID,
                        ),
                    ) ?: continue

                    add(conversationId to cursor.toSearchableParticipant())
                }
            }
        }

        return rows
            .groupBy(
                keySelector = { (conversationId, _) -> conversationId },
                valueTransform = { (_, participant) -> participant },
            )
            .mapValues { (_, participants) -> participants.toImmutableList() }
            .toImmutableMap()
    }

    private fun Cursor.toSearchableParticipant(): SearchableParticipant {
        return SearchableParticipant(
            fullName = getStringOrNull(ParticipantColumns.FULL_NAME),
            firstName = getStringOrNull(ParticipantColumns.FIRST_NAME),
            displayDestination = getStringOrNull(ParticipantColumns.DISPLAY_DESTINATION),
            normalizedDestination = getStringOrNull(ParticipantColumns.NORMALIZED_DESTINATION),
        )
    }

    override fun findMessages(query: String): ImmutableList<SearchableMessage> {
        val database = DataModel.get().database

        return try {
            val messageQuery = when {
                DatabaseHelper.hasPartsTextIndex(database.database) -> textIndexQuery(query = query)

                else -> {
                    LogUtil.w(TAG, "Searching the messages without the parts text index")
                    textScanQuery(query = query)
                }
            } ?: return persistentListOf()

            database.rawQuery(messageQuery.sql, messageQuery.args).use { cursor ->
                buildList {
                    while (cursor.moveToNext()) {
                        cursor.toSearchableMessage()?.let(::add)
                    }
                }.toImmutableList()
            }
        } catch (exception: SQLiteException) {
            LogUtil.w(TAG, "Couldn't search the messages", exception)
            persistentListOf()
        }
    }

    private fun textIndexQuery(query: String): MessageQuery? {
        val words = buildList {
            var tokenCount = 0

            for (word in messageSearchWords(query).distinct()) {
                val tokens = messageIndexTokens(word).take(MAX_QUERY_TOKENS - tokenCount)
                if (tokens.isEmpty()) {
                    break
                }

                add(tokens)
                tokenCount += tokens.size
            }
        }

        if (words.isEmpty()) {
            return null
        }

        val match = words.joinToString(separator = " ") { tokens ->
            tokens.joinToString(separator = " ", prefix = "\"", postfix = "*\"")
        }

        return MessageQuery(
            sql = messagesSql(
                source = "${DatabaseHelper.PARTS_TEXT_INDEX_TABLE} " +
                    "JOIN ${DatabaseHelper.PARTS_TABLE} AS part " +
                    "ON part.${PartColumns._ID} = ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}.docid",
                condition = "${DatabaseHelper.PARTS_TEXT_INDEX_TABLE} MATCH ?",
            ),
            args = arrayOf(match),
        )
    }

    private fun textScanQuery(query: String): MessageQuery? {
        val words = query
            .split(NON_WORD_REGEX)
            .filter { word -> word.any(Char::isLetterOrDigit) }
            .take(MAX_QUERY_TOKENS)

        if (words.isEmpty()) {
            return null
        }

        // LIKE ignores case only in ASCII, which is what the index is for. The words hold no
        // LIKE wildcards: they consist of letters, digits and marks
        return MessageQuery(
            sql = messagesSql(
                source = "${DatabaseHelper.PARTS_TABLE} AS part",
                condition = words.joinToString(separator = " AND ") {
                    "part.${PartColumns.TEXT} LIKE ?"
                },
            ),
            args = words
                .map { word -> "%$word%" }
                .toTypedArray(),
        )
    }

    override fun indexChangedParts(limit: Int): Boolean {
        val database = DataModel.get().database.database

        return try {
            if (!DatabaseHelper.hasPartsTextIndex(database)) {
                return false
            }

            var indexedCount = 0
            database.withTransaction {
                val parts = readChangedParts(limit = limit)
                parts.forEach { part -> index(part = part) }
                indexedCount = parts.size
            }

            indexedCount == limit
        } catch (exception: SQLiteException) {
            LogUtil.w(TAG, "Couldn't index the text of the changed parts", exception)
            false
        }
    }

    private fun SQLiteDatabase.readChangedParts(limit: Int): List<ChangedPart> {
        return rawQuery(CHANGED_PARTS_SQL, arrayOf(limit.toString())).use { cursor ->
            buildList {
                while (cursor.moveToNext()) {
                    add(
                        ChangedPart(
                            id = cursor.getLong(0),
                            text = cursor.getString(1),
                        ),
                    )
                }
            }
        }
    }

    private fun SQLiteDatabase.index(part: ChangedPart) {
        val indexText = part.text?.let(::messageIndexText).orEmpty()

        if (indexText.isNotEmpty()) {
            execSQL(ADD_TO_TEXT_INDEX_SQL, arrayOf<Any>(part.id, indexText))
        }
        execSQL(REMOVE_FROM_QUEUE_SQL, arrayOf<Any>(part.id))
    }

    private fun messagesSql(
        source: String,
        condition: String,
    ): String {
        return """
            SELECT message.${MessageColumns._ID} AS $MESSAGE_ID_COLUMN,
                message.${MessageColumns.CONVERSATION_ID} AS $CONVERSATION_ID_COLUMN,
                part.${PartColumns.TEXT} AS $TEXT_COLUMN,
                MIN(part.${PartColumns._ID}) AS $FIRST_PART_ID_COLUMN,
                message.${MessageColumns.RECEIVED_TIMESTAMP} AS $TIMESTAMP_COLUMN,
                message.${MessageColumns.STATUS} AS $STATUS_COLUMN,
                sender.${ParticipantColumns.FIRST_NAME} AS $SENDER_FIRST_NAME_COLUMN,
                sender.${ParticipantColumns.FULL_NAME} AS $SENDER_FULL_NAME_COLUMN,
                sender.${ParticipantColumns.DISPLAY_DESTINATION}
                    AS $SENDER_DISPLAY_DESTINATION_COLUMN
            FROM $source
            JOIN ${DatabaseHelper.MESSAGES_TABLE} AS message
                ON message.${MessageColumns._ID} = part.${PartColumns.MESSAGE_ID}
            LEFT JOIN ${DatabaseHelper.PARTICIPANTS_TABLE} AS sender
                ON sender.${ParticipantColumns._ID} = message.${MessageColumns.SENDER_PARTICIPANT_ID}
            WHERE $condition
                AND message.${MessageColumns.STATUS} != ${MessageData.BUGLE_STATUS_OUTGOING_DRAFT}
            GROUP BY message.${MessageColumns._ID}
            ORDER BY message.${MessageColumns.RECEIVED_TIMESTAMP} DESC,
                message.${MessageColumns._ID} DESC
            LIMIT $MESSAGE_RESULTS_LIMIT
        """.trimIndent()
    }

    private fun Cursor.toSearchableMessage(): SearchableMessage? {
        val messageId = MessageId.fromOrNull(value = getStringOrNull(MESSAGE_ID_COLUMN))
        val conversationId = ConversationId.fromOrNull(
            value = getStringOrNull(CONVERSATION_ID_COLUMN),
        )
        val text = getStringOrNull(TEXT_COLUMN)

        if (messageId == null || conversationId == null || text == null) {
            return null
        }

        return SearchableMessage(
            messageId = messageId,
            conversationId = conversationId,
            text = text,
            receivedTimestamp = getLong(TIMESTAMP_COLUMN),
            isIncoming = MessageData.getIsIncoming(getInt(STATUS_COLUMN)),
            // The same name the conversation list shows for a group's latest message
            senderName = listOf(
                SENDER_FIRST_NAME_COLUMN,
                SENDER_FULL_NAME_COLUMN,
                SENDER_DISPLAY_DESTINATION_COLUMN,
            ).firstNotNullOfOrNull { column ->
                getStringOrNull(column)?.takeIf(String::isNotEmpty)
            },
        )
    }

    private class MessageQuery(
        val sql: String,
        val args: Array<String>,
    )

    private class ChangedPart(
        val id: Long,
        val text: String?,
    )

    private companion object {
        private const val TAG = "ConvListSearchStore"

        private const val MESSAGE_RESULTS_LIMIT = 200

        private const val MAX_QUERY_TOKENS = 64

        private const val MESSAGE_ID_COLUMN = "message_id"
        private const val CONVERSATION_ID_COLUMN = "conversation_id"
        private const val TEXT_COLUMN = "text"
        private const val FIRST_PART_ID_COLUMN = "first_part_id"
        private const val TIMESTAMP_COLUMN = "received_timestamp"
        private const val STATUS_COLUMN = "message_status"
        private const val SENDER_FIRST_NAME_COLUMN = "sender_first_name"
        private const val SENDER_FULL_NAME_COLUMN = "sender_full_name"
        private const val SENDER_DISPLAY_DESTINATION_COLUMN = "sender_display_destination"

        private val NON_WORD_REGEX = Regex("""[^\p{L}\p{N}\p{M}]+""")

        private const val QUEUE_PART_ID =
            "${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE}.${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_PART_ID}"

        private const val CHANGED_PARTS_SQL =
            "SELECT $QUEUE_PART_ID, part.${PartColumns.TEXT} " +
                "FROM ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE} " +
                "LEFT JOIN ${DatabaseHelper.PARTS_TABLE} AS part " +
                "ON part.${PartColumns._ID} = $QUEUE_PART_ID " +
                "LIMIT ?"

        private const val ADD_TO_TEXT_INDEX_SQL =
            "INSERT OR REPLACE INTO ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}" +
                "(docid, ${PartColumns.TEXT}) VALUES (?, ?)"

        private const val REMOVE_FROM_QUEUE_SQL =
            "DELETE FROM ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE} " +
                "WHERE ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_PART_ID} = ?"

        private val PARTICIPANTS_SQL = """
            SELECT member.${ConversationParticipantsColumns.CONVERSATION_ID},
                participant.${ParticipantColumns.FULL_NAME},
                participant.${ParticipantColumns.FIRST_NAME},
                participant.${ParticipantColumns.DISPLAY_DESTINATION},
                participant.${ParticipantColumns.NORMALIZED_DESTINATION}
            FROM ${DatabaseHelper.CONVERSATION_PARTICIPANTS_TABLE} AS member
            JOIN ${DatabaseHelper.PARTICIPANTS_TABLE} AS participant
                ON participant.${ParticipantColumns._ID} =
                    member.${ConversationParticipantsColumns.PARTICIPANT_ID}
        """.trimIndent()
    }
}
