package com.android.messaging.ui.conversation.screen.viewmodel

import app.cash.turbine.test
import com.android.messaging.datamodel.MessagingContentProvider
import com.android.messaging.testutil.TEST_CONVERSATION_ID as CONVERSATION_ID
import com.android.messaging.ui.conversation.composer.model.ComposerAttachmentUiModel
import com.android.messaging.ui.conversation.entry.model.ConversationEntryStartupAttachment
import com.android.messaging.ui.conversation.screen.model.ConversationScreenEffect
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
internal class ConversationViewModelAttachmentPreviewTest : BaseConversationViewModelTest() {

    @Test
    fun onOpenStartupAttachment_emitsAttachmentPreviewForConversationImages() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()

            viewModel.effects.test {
                viewModel.onOpenStartupAttachment(
                    conversationId = CONVERSATION_ID,
                    startupAttachment = ConversationEntryStartupAttachment(
                        contentType = "image/jpeg",
                        contentUri = "content://mms/part/1",
                    ),
                )
                advanceUntilIdle()

                assertEquals(
                    ConversationScreenEffect.OpenAttachmentPreview(
                        contentType = "image/jpeg",
                        contentUri = "content://mms/part/1",
                        imageCollectionUri = MessagingContentProvider
                            .buildConversationImagesUri(CONVERSATION_ID.value)
                            .toString(),
                    ),
                    awaitItem(),
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun onOpenStartupAttachment_ignoresAnythingButAConversationImage() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            val untrustedStartupAttachments = listOf(
                ConversationEntryStartupAttachment(
                    contentType = "application/x-custom",
                    contentUri = "file:///data/user/0/com.android.messaging/databases/bugle_db",
                ),
                ConversationEntryStartupAttachment(
                    contentType = "image/jpeg",
                    contentUri = "file:///data/user/0/com.android.messaging/databases/bugle_db",
                ),
                ConversationEntryStartupAttachment(
                    contentType = "image/jpeg",
                    contentUri = "content://com.android.contacts/contacts",
                ),
                ConversationEntryStartupAttachment(
                    contentType = "application/x-custom",
                    contentUri = "content://mms/part/1",
                ),
                ConversationEntryStartupAttachment(
                    contentType = "video/mp4",
                    contentUri = "content://mms/part/1",
                ),
                ConversationEntryStartupAttachment(
                    contentType = "text/x-vcard",
                    contentUri = "content://mms/part/1",
                ),
            )

            viewModel.effects.test {
                untrustedStartupAttachments.forEach { startupAttachment ->
                    viewModel.onOpenStartupAttachment(
                        conversationId = CONVERSATION_ID,
                        startupAttachment = startupAttachment,
                    )
                }
                advanceUntilIdle()

                expectNoEvents()
            }
        }
    }

    @Test
    fun attachmentPreviewEvents_useDraftAndConversationImageCollections() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onConversationIdChanged(conversationId = CONVERSATION_ID)

            viewModel.effects.test {
                viewModel.onAttachmentClicked(
                    attachment = ComposerAttachmentUiModel.Resolved.VisualMedia.Image(
                        key = "attachment-1",
                        contentType = "image/jpeg",
                        contentUri = "content://media/image/1",
                        captionText = "",
                        width = 640,
                        height = 480,
                    ),
                )
                advanceUntilIdle()
                assertEquals(
                    ConversationScreenEffect.OpenAttachmentPreview(
                        contentType = "image/jpeg",
                        contentUri = "content://media/image/1",
                        imageCollectionUri = MessagingContentProvider
                            .buildDraftImagesUri(CONVERSATION_ID.value)
                            .toString(),
                    ),
                    awaitItem(),
                )

                viewModel.onMessageAttachmentClicked(
                    contentType = "image/png",
                    contentUri = "content://media/image/2",
                    partId = "part-1",
                )
                advanceUntilIdle()
                assertEquals(
                    ConversationScreenEffect.OpenAttachmentPreview(
                        contentType = "image/png",
                        contentUri = "content://media/image/2",
                        imageCollectionUri = MessagingContentProvider
                            .buildConversationImagesUri(CONVERSATION_ID.value)
                            .toString(),
                        initialPartId = "part-1",
                    ),
                    awaitItem(),
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun onMessageAttachmentClicked_forVCard_emitsNavigateToVCardDetail() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val viewModel = createViewModel()
            viewModel.onConversationIdChanged(conversationId = CONVERSATION_ID)

            viewModel.effects.test {
                viewModel.onMessageAttachmentClicked(
                    contentType = "text/x-vcard",
                    contentUri = "content://attachments/contact-card",
                    partId = "part-1",
                )
                advanceUntilIdle()

                assertEquals(
                    ConversationScreenEffect.NavigateToVCardDetail(
                        uri = "content://attachments/contact-card",
                    ),
                    awaitItem(),
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }
}
