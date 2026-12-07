package com.android.messaging.ui.conversation.screen.effects

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.android.messaging.R
import com.android.messaging.ui.conversation.screen.openShareSheet
import com.android.messaging.util.UiUtils
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.runs
import io.mockk.slot
import io.mockk.unmockkAll
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationShareSheetEffectTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = mockk(relaxed = true)
        mockkStatic(UiUtils::class)
        every { UiUtils.showToastAtBottom(any<Int>()) } just runs
        every { context.getText(R.string.action_share) } returns "Share"
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun openShareSheet_sharesAttachmentWithReadGrant() {
        runTest {
            val attachmentUri = Uri.parse("content://mms/part/1")
            val chooserIntentSlot = slot<Intent>()
            every { context.startActivity(capture(chooserIntentSlot)) } just runs

            openShareSheet(
                context = context,
                attachmentContentType = "image/png",
                attachmentContentUri = attachmentUri.toString(),
                text = "ignored",
            )

            val sendIntent = chooserIntentSlot.captured
                .getParcelableExtra(Intent.EXTRA_INTENT, Intent::class.java)

            assertEquals(Intent.ACTION_CHOOSER, chooserIntentSlot.captured.action)
            assertEquals(
                "Share",
                chooserIntentSlot.captured.getCharSequenceExtra(Intent.EXTRA_TITLE),
            )
            assertEquals(Intent.ACTION_SEND, sendIntent?.action)
            assertEquals("image/png", sendIntent?.type)
            assertEquals(
                attachmentUri,
                sendIntent?.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java),
            )
            assertNull(sendIntent?.getStringExtra(Intent.EXTRA_TEXT))
            assertTrue(
                requireNotNull(sendIntent).flags and Intent.FLAG_GRANT_READ_URI_PERMISSION != 0,
            )
        }
    }

    @Test
    fun openShareSheet_fallsBackToTextWhenAttachmentFieldsAreBlank() {
        runTest {
            val chooserIntentSlot = slot<Intent>()
            every { context.startActivity(capture(chooserIntentSlot)) } just runs

            openShareSheet(
                context = context,
                attachmentContentType = " ",
                attachmentContentUri = "content://mms/part/1",
                text = null,
            )

            val sendIntent = chooserIntentSlot.captured
                .getParcelableExtra(Intent.EXTRA_INTENT, Intent::class.java)

            assertEquals(Intent.ACTION_SEND, sendIntent?.action)
            assertEquals("text/plain", sendIntent?.type)
            assertEquals("", sendIntent?.getStringExtra(Intent.EXTRA_TEXT))
            assertNull(sendIntent?.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java))
        }
    }

    @Test
    fun openShareSheet_refusesAttachmentThatIsNotAMessageAttachment() {
        listOf(
            "file:///data/user/0/com.android.messaging/databases/bugle_db",
            "content://com.android.contacts/contacts/as_vcard",
            "content://media/external/images/media/1",
        ).forEach { attachmentContentUri ->
            openShareSheet(
                context = context,
                attachmentContentType = "image/png",
                attachmentContentUri = attachmentContentUri,
                text = "ignored",
            )
        }

        verify(exactly = 0) { context.startActivity(any()) }
        verify(exactly = 3) {
            UiUtils.showToastAtBottom(R.string.activity_not_found_message)
        }
    }
}
