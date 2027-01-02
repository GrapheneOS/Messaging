package com.android.messaging.ui.conversationpicker.common

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.messaging.ui.common.components.attachment.VCardAttachmentKind
import com.android.messaging.ui.conversationpicker.model.AttachmentUiModel
import com.android.messaging.ui.core.AppTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class PickerReviewAttachmentsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun removingAttachmentsUntilOneRemains_keepsItsPreviewInPlace() {
        setReviewContent(firstContact, secondContact)
        val positionWithDots = verticalPosition(attachment = secondContact)

        remove(attachment = firstContact)

        assertEquals(positionWithDots, verticalPosition(attachment = secondContact))
    }

    @Test
    fun openingTheReviewWithSeveralAttachments_leavesSpaceForTheDots() {
        setReviewContent(firstContact, secondContact)

        assertEquals(32.dp, spaceBelowPreviews())
    }

    @Test
    fun openingTheReviewWithOneAttachment_leavesNoSpaceForTheDots() {
        setReviewContent(firstContact)

        assertEquals(0.dp, spaceBelowPreviews())
    }

    private fun setReviewContent(vararg initialAttachments: AttachmentUiModel) {
        composeTestRule.setContent {
            var attachments by remember {
                mutableStateOf<ImmutableList<AttachmentUiModel>>(
                    persistentListOf(*initialAttachments),
                )
            }

            AppTheme {
                PickerReviewAttachments(
                    attachments = attachments,
                    pagerState = rememberPagerState(pageCount = { attachments.size }),
                    onAttachmentClick = {},
                    onAttachmentRemove = { id ->
                        attachments = attachments
                            .filterNot { attachment -> attachment.id == id }
                            .toImmutableList()
                    },
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }

    private fun remove(attachment: AttachmentUiModel) {
        composeTestRule
            .onNodeWithTag(attachmentRemoveButtonTestTag(id = attachment.id))
            .performClick()
        composeTestRule
            .onNodeWithTag(attachmentItemTestTag(id = attachment.id))
            .assertDoesNotExist()
    }

    private fun verticalPosition(attachment: AttachmentUiModel): Pair<Dp, Dp> {
        val bounds = composeTestRule
            .onNodeWithTag(attachmentItemTestTag(id = attachment.id))
            .getUnclippedBoundsInRoot()

        return bounds.top to bounds.bottom
    }

    private fun spaceBelowPreviews(): Dp {
        val previewsBottom = composeTestRule
            .onNodeWithTag(ATTACHMENT_PREVIEW_LIST_TEST_TAG)
            .getBoundsInRoot()
            .bottom

        return composeTestRule.onRoot().getBoundsInRoot().bottom - previewsBottom
    }

    private companion object {
        private val firstContact = contact(name = "First")
        private val secondContact = contact(name = "Second")

        private fun contact(name: String): AttachmentUiModel {
            return AttachmentUiModel.VCard(
                id = "content://com.android.messaging.test/$name.vcf",
                title = name,
                kind = VCardAttachmentKind.Contact,
            )
        }
    }
}
