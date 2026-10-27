package com.android.messaging.data.conversationlist.store

import android.database.Cursor
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.SearchableParticipant
import com.android.messaging.datamodel.DataModel
import com.android.messaging.datamodel.DatabaseHelper
import com.android.messaging.datamodel.DatabaseHelper.ConversationParticipantsColumns
import com.android.messaging.datamodel.DatabaseHelper.ParticipantColumns
import com.android.messaging.util.db.ext.getStringOrNull
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap

internal interface ConversationListSearchDatabaseStore {

    fun readParticipants(): ImmutableMap<ConversationId, ImmutableList<SearchableParticipant>>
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

    private companion object {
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
