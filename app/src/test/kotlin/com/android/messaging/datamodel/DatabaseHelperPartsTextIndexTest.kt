package com.android.messaging.datamodel

import android.database.sqlite.SQLiteDatabase
import androidx.core.content.contentValuesOf
import com.android.messaging.FactoryTestAccess
import com.android.messaging.datamodel.DatabaseHelper.ConversationColumns
import com.android.messaging.datamodel.DatabaseHelper.MessageColumns
import com.android.messaging.datamodel.DatabaseHelper.PartColumns
import com.android.messaging.testutil.installTestFactory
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
internal class DatabaseHelperPartsTextIndexTest {

    private val applicationContext
        get() = RuntimeEnvironment.getApplication().applicationContext

    @Before
    fun setUp() {
        installTestFactory(context = applicationContext)
    }

    @After
    fun tearDown() {
        FactoryTestAccess.reset()
    }

    @Test
    fun ensurePartsTextIndex_queuesEveryPartWithText() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            val withText = db.insertPart(text = "See you at the café")
            db.insertPart(text = null)

            DatabaseHelper.ensurePartsTextIndex(db)

            assertTrue(DatabaseHelper.hasPartsTextIndex(db))
            assertEquals(listOf(withText), db.queuedPartIds())
        }
    }

    @Test
    fun partsTextIndex_queuesInsertedAndEditedPartsAndForgetsDeletedOnes() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            DatabaseHelper.ensurePartsTextIndex(db)
            val edited = db.insertPart(text = "Draft wording")
            val deleted = db.insertPart(text = "Delete this one")
            db.addToIndex(partId = edited, text = "draft wording")
            db.addToIndex(partId = deleted, text = "delete this one")
            db.execSQL("DELETE FROM ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE}")

            db.insertPart(text = null)
            db.execSQL(
                "UPDATE ${DatabaseHelper.PARTS_TABLE} SET ${PartColumns.TEXT} = 'Final wording' " +
                    "WHERE ${PartColumns._ID} = $edited",
            )
            db.execSQL(
                "DELETE FROM ${DatabaseHelper.PARTS_TABLE} WHERE ${PartColumns._ID} = $deleted",
            )

            assertEquals(listOf(edited), db.queuedPartIds())
            assertEquals(emptyList<Long>(), db.indexedPartIds())
        }
    }

    @Test
    fun partsTextIndex_deletedQueuedPart_leavesTheQueue() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            DatabaseHelper.ensurePartsTextIndex(db)
            val kept = db.insertPart(text = "Kept")
            val deleted = db.insertPart(text = "Deleted")

            db.execSQL(
                "DELETE FROM ${DatabaseHelper.PARTS_TABLE} WHERE ${PartColumns._ID} = $deleted",
            )

            assertEquals(listOf(kept), db.queuedPartIds())
        }
    }

    @Test
    fun ensurePartsTextIndex_whenInPlace_keepsWhatItHolds() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            DatabaseHelper.ensurePartsTextIndex(db)
            val indexed = db.insertPart(text = "Already indexed")
            db.addToIndex(partId = indexed, text = "already indexed")
            db.execSQL("DELETE FROM ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE}")

            DatabaseHelper.ensurePartsTextIndex(db)

            assertEquals(listOf(indexed), db.indexedPartIds())
            assertEquals(emptyList<Long>(), db.queuedPartIds())
        }
    }

    @Test
    fun ensurePartsTextIndex_afterADowngradeDroppedItsTriggers_queuesEveryPartAgain() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            DatabaseHelper.ensurePartsTextIndex(db)
            val indexed = db.insertPart(text = "Old news")
            db.addToIndex(partId = indexed, text = "old news")
            db.execSQL("DELETE FROM ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE}")
            db.partsTextIndexTriggers().forEach { trigger -> db.execSQL("DROP TRIGGER $trigger") }
            val insertedMeanwhile = db.insertPart(text = "Fresh news")

            DatabaseHelper.ensurePartsTextIndex(db)

            assertEquals(emptyList<Long>(), db.indexedPartIds())
            assertEquals(listOf(indexed, insertedMeanwhile), db.queuedPartIds())
        }
    }

    @Test
    fun ensurePartsTextIndex_replacesTheTriggersOfAnEarlierIndex() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            db.execSQL(
                "CREATE VIRTUAL TABLE ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE} USING fts4(" +
                    "content=\"${DatabaseHelper.PARTS_TABLE}\", ${PartColumns.TEXT})",
            )
            db.execSQL(
                "CREATE TRIGGER ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}_after_insert " +
                    "AFTER INSERT ON ${DatabaseHelper.PARTS_TABLE} BEGIN " +
                    "INSERT INTO ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}" +
                    "(docid, ${PartColumns.TEXT}) VALUES (NEW._id, NEW.${PartColumns.TEXT}); END",
            )

            DatabaseHelper.ensurePartsTextIndex(db)
            val inserted = db.insertPart(text = "After the upgrade")

            assertEquals(CURRENT_TRIGGERS, db.partsTextIndexTriggers())
            assertEquals(emptyList<Long>(), db.indexedPartIds())
            assertEquals(listOf(inserted), db.queuedPartIds())
        }
    }

    @Test
    fun onOpen_diskFillingUpWhileQueueingTheParts_keepsTheDatabaseAsItWasUntilTheNextOpen() {
        SQLiteDatabase.create(null).use { db ->
            DatabaseHelper.rebuildTables(db)
            val parts = db.insertManyParts()
            db.leaveFreePages(count = FREE_PAGE_COUNT)
            db.simulateFullDisk()

            DatabaseHelper.getInstance(applicationContext).onOpen(db)

            assertFalse(DatabaseHelper.hasPartsTextIndex(db))
            assertEquals(emptySet<String>(), db.partsTextIndexTriggers())
            assertEquals(emptySet<String>(), db.partsTextIndexTables())
            assertEquals(parts, db.partIds())

            db.freeDisk()
            DatabaseHelper.getInstance(applicationContext).onOpen(db)

            assertTrue(DatabaseHelper.hasPartsTextIndex(db))
            assertEquals(parts, db.queuedPartIds())
        }
    }

    private fun SQLiteDatabase.insertPart(text: String?): Long {
        val conversationId = insertOrThrow(
            DatabaseHelper.CONVERSATIONS_TABLE,
            null,
            contentValuesOf(ConversationColumns.PARTICIPANT_COUNT to 0),
        )
        val messageId = insertOrThrow(
            DatabaseHelper.MESSAGES_TABLE,
            null,
            contentValuesOf(MessageColumns.CONVERSATION_ID to conversationId),
        )

        return insertOrThrow(
            DatabaseHelper.PARTS_TABLE,
            null,
            contentValuesOf(
                PartColumns.MESSAGE_ID to messageId,
                PartColumns.CONVERSATION_ID to conversationId,
                PartColumns.TEXT to text,
            ),
        )
    }

    private fun SQLiteDatabase.insertManyParts(): List<Long> {
        val conversationId = insertOrThrow(
            DatabaseHelper.CONVERSATIONS_TABLE,
            null,
            contentValuesOf(ConversationColumns.PARTICIPANT_COUNT to 0),
        )
        val messageId = insertOrThrow(
            DatabaseHelper.MESSAGES_TABLE,
            null,
            contentValuesOf(MessageColumns.CONVERSATION_ID to conversationId),
        )

        beginTransaction()
        try {
            val partIds = List(FULL_DISK_PART_COUNT) { index ->
                insertOrThrow(
                    DatabaseHelper.PARTS_TABLE,
                    null,
                    contentValuesOf(
                        PartColumns.MESSAGE_ID to messageId,
                        PartColumns.CONVERSATION_ID to conversationId,
                        PartColumns.TEXT to "Part $index",
                    ),
                )
            }
            setTransactionSuccessful()
            return partIds
        } finally {
            endTransaction()
        }
    }

    private fun SQLiteDatabase.leaveFreePages(count: Int) {
        val pageSize = rawQuery("PRAGMA page_size", null).use { cursor ->
            cursor.moveToFirst()
            cursor.getLong(0)
        }
        execSQL("CREATE TABLE scratch (data BLOB)")
        execSQL("INSERT INTO scratch VALUES (zeroblob(${count * pageSize}))")
        execSQL("DROP TABLE scratch")
    }

    private fun SQLiteDatabase.addToIndex(partId: Long, text: String) {
        execSQL(
            "INSERT INTO ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}(docid, ${PartColumns.TEXT}) " +
                "VALUES (?, ?)",
            arrayOf<Any>(partId, text),
        )
    }

    private fun SQLiteDatabase.queuedPartIds(): List<Long> {
        return readIds(
            sql = "SELECT ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_PART_ID} " +
                "FROM ${DatabaseHelper.PARTS_TEXT_INDEX_QUEUE_TABLE}",
        )
    }

    private fun SQLiteDatabase.indexedPartIds(): List<Long> {
        return readIds(sql = "SELECT docid FROM ${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}")
    }

    private fun SQLiteDatabase.partIds(): List<Long> {
        return readIds(sql = "SELECT ${PartColumns._ID} FROM ${DatabaseHelper.PARTS_TABLE}")
    }

    private fun SQLiteDatabase.readIds(sql: String): List<Long> {
        return rawQuery("$sql ORDER BY 1", null).use { cursor ->
            buildList {
                while (cursor.moveToNext()) {
                    add(cursor.getLong(0))
                }
            }
        }
    }

    private fun SQLiteDatabase.partsTextIndexTriggers(): Set<String> {
        return namesStartingWithTheIndexTable(type = "trigger")
    }

    private fun SQLiteDatabase.partsTextIndexTables(): Set<String> {
        return namesStartingWithTheIndexTable(type = "table")
    }

    private fun SQLiteDatabase.namesStartingWithTheIndexTable(type: String): Set<String> {
        return rawQuery(
            "SELECT name FROM sqlite_master WHERE type = ? AND name LIKE ?",
            arrayOf(type, "${DatabaseHelper.PARTS_TEXT_INDEX_TABLE}%"),
        ).use { cursor ->
            buildSet {
                while (cursor.moveToNext()) {
                    add(cursor.getString(0))
                }
            }
        }
    }

    private companion object {
        private const val FULL_DISK_PART_COUNT = 20_000
        private const val FREE_PAGE_COUNT = 16

        private val CURRENT_TRIGGERS = setOf(
            "parts_fts_after_delete",
            "parts_fts_queue_after_insert",
            "parts_fts_queue_after_update",
        )
    }
}
