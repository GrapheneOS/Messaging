package com.android.messaging.domain.photoviewer.usecase

import android.net.Uri
import com.android.messaging.datamodel.MediaScratchFileProvider
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class PreparePhotoViewerSendUriImplTest {

    private val useCase = PreparePhotoViewerSendUriImpl()

    @Test
    fun invoke_whenUriIsScratchSpaceUri_emitsOriginalUri() {
        runTest {
            val uri = Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345")

            val result = useCase(uri = uri).single()

            assertEquals(uri, result)
        }
    }

    @Test
    fun invoke_whenUriIsMmsPartUri_emitsOriginalUri() {
        runTest {
            val uri = Uri.parse("content://mms/part/7")

            val result = useCase(uri = uri).single()

            assertEquals(uri, result)
        }
    }

    @Test
    fun invoke_whenUriIsNotAMessageAttachment_emitsNoUri() {
        listOf(
            "file:///data/user/0/com.android.messaging/databases/bugle_db",
            "content://com.android.contacts/contacts",
            "content://example/image/1",
        ).forEach { uriString ->
            runTest {
                val result = useCase(uri = Uri.parse(uriString)).toList()

                assertTrue(uriString, result.isEmpty())
            }
        }
    }
}
