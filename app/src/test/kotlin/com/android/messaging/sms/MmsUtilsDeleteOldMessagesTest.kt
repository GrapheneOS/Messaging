package com.android.messaging.sms

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.net.Uri
import com.android.messaging.testutil.installTestFactory
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowContentResolver

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
internal class MmsUtilsDeleteOldMessagesTest {

    private val sms = RecordingProvider()
    private val mms = RecordingProvider(deletedRows = 2)

    @Before
    fun setUp() {
        val context = RuntimeEnvironment.getApplication().applicationContext
        installTestFactory(context = context)
        ShadowContentResolver.registerProviderInternal("sms", sms)
        ShadowContentResolver.registerProviderInternal("mms", mms)
    }

    @After
    fun tearDown() {
        ShadowContentResolver.reset()
    }

    @Test
    fun deleteOldMessages_deletesSmsInMillisecondsAndMmsInSeconds() {
        val deleted = MmsUtils.deleteOldMessages(CUTOFF_MILLIS)

        assertEquals(3, deleted) // one SMS and two MMS
        assertEquals(
            listOf(
                RecordedDelete(
                    uri = "content://sms",
                    selection = "date<=?",
                    args = listOf("$CUTOFF_MILLIS"),
                ),
            ),
            sms.deletes,
        )
        assertEquals(
            listOf(
                RecordedDelete(
                    uri = "content://mms",
                    selection = "date<=?",
                    args = listOf("$CUTOFF_SECONDS"),
                ),
            ),
            mms.deletes,
        )
    }

    private class RecordingProvider(
        private val deletedRows: Int = 1,
    ) : ContentProvider() {
        val deletes = mutableListOf<RecordedDelete>()

        override fun onCreate(): Boolean = true

        override fun delete(
            uri: Uri,
            selection: String?,
            selectionArgs: Array<out String>?,
        ): Int {
            deletes += RecordedDelete(
                uri = uri.toString(),
                selection = selection,
                args = selectionArgs?.toList(),
            )
            return deletedRows
        }

        override fun getType(uri: Uri): String? = null

        override fun query(
            uri: Uri,
            projection: Array<out String>?,
            selection: String?,
            selectionArgs: Array<out String>?,
            sortOrder: String?,
        ): Cursor? = null

        override fun insert(uri: Uri, values: ContentValues?): Uri? = null

        override fun update(
            uri: Uri,
            values: ContentValues?,
            selection: String?,
            selectionArgs: Array<out String>?,
        ): Int = 0
    }

    private data class RecordedDelete(
        val uri: String,
        val selection: String?,
        val args: List<String>?,
    )

    private companion object {
        private const val CUTOFF_MILLIS = 1_800_000_000_000L
        private const val CUTOFF_SECONDS = CUTOFF_MILLIS / 1000
    }
}
