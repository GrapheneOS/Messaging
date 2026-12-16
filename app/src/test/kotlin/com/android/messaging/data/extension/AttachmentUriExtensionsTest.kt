package com.android.messaging.data.extension

import android.net.Uri
import com.android.messaging.datamodel.MediaScratchFileProvider
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class AttachmentUriExtensionsTest {

    @Test
    fun isMessageAttachmentUri_acceptsScratchSpaceAndMmsPartUris() {
        listOf(
            "content://${MediaScratchFileProvider.AUTHORITY}/12345",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=jpg",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=3gp",
            "content://mms/part/7",
        ).forEach { uriString ->
            val isAttachmentUri = Uri.parse(uriString).isMessageAttachmentUri()

            assertTrue(uriString, isAttachmentUri)
            assertTrue(uriString, uriString.isMessageAttachmentUri())
        }
    }

    @Test
    fun isMessageAttachmentUri_rejectsEverythingElse() {
        listOf(
            "file:///data/user/0/com.android.messaging/databases/bugle_db",
            "file:///data/user/0/com.android.messaging/shared_prefs/bugle.xml",
            "content://com.android.contacts/contacts",
            "content://sms/1",
            "content://mms/7",
            "content://mms/part",
            "content://mms/part/7/extra",
            "content://mms/part/abc",
            "content://mms/inbox/part/7",
            "content://mms-sms/conversations",
            "file://mms/part/7",
            "content://${MediaScratchFileProvider.AUTHORITY}/../databases/bugle_db",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=/../../../databases/bugle_db",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=..",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=jpg/../png",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=",
            "content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=jpg&ext=png",
            "content://${MediaScratchFileProvider.AUTHORITY}/",
            "content://${MediaScratchFileProvider.AUTHORITY}/\u0661\u0662\u0663",
            "content://${MediaScratchFileProvider.AUTHORITY}/1/2",
            "content://${MediaScratchFileProvider.AUTHORITY}.evil/12345",
            "https://example.com/image.jpg",
            "android.resource://com.android.messaging/1",
            "",
        ).forEach { uriString ->
            val isAttachmentUri = Uri.parse(uriString).isMessageAttachmentUri()

            assertFalse(uriString, isAttachmentUri)
            assertFalse(uriString, uriString.isMessageAttachmentUri())
        }
    }
}
