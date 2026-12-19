package com.android.messaging.ui.conversation.mediapicker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.click
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.percentOffset
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import com.android.common.test.helpers.targetContext
import com.android.messaging.R
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationMediaPickerScaffoldTest : BaseConversationMediaPickerTest() {

    private var screenBehindClickCount = 0

    @Test
    fun captureModeRendersCameraPermissionFallbackAndForwardsPermissionAction() {
        setScaffoldContent(
            isReviewVisible = false,
            cameraPermissionGranted = false,
        )

        composeTestRule
            .onNodeWithText(string(R.string.conversation_media_picker_camera_permission_message))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithText(string(R.string.conversation_media_picker_allow_camera))
            .performClick()

        composeTestRule.runOnIdle {
            verify(exactly = 1) {
                onRequestCameraPermission.invoke()
            }
            verify(exactly = 0) {
                onClearReview.invoke()
            }
        }
    }

    @Test
    fun reviewModeRendersAttachmentReviewInsteadOfCaptureFallback() {
        setScaffoldContent(
            isReviewVisible = true,
            cameraPermissionGranted = false,
        )

        composeTestRule
            .onNodeWithText(IMAGE_CAPTION)
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithText(string(R.string.conversation_media_picker_camera_permission_message))
            .assertDoesNotExist()
    }

    @Test
    fun reviewModeSend_forwardsSendAndClosesPicker() {
        setScaffoldContent(
            isReviewVisible = true,
        )

        composeTestRule
            .onNodeWithContentDescription(string(R.string.sendButtonContentDescription))
            .performClick()

        composeTestRule.runOnIdle {
            verify(exactly = 1) {
                onSendClick.invoke()
            }
            verify(exactly = 1) {
                onClose.invoke()
            }
        }
    }

    @Test
    fun reviewModeAddMore_clearsReview() {
        setScaffoldContent(
            isReviewVisible = true,
        )

        composeTestRule
            .onNodeWithContentDescription(
                string(R.string.conversation_media_picker_add_more_content_description),
            )
            .performClick()

        composeTestRule.runOnIdle {
            verify(exactly = 1) {
                onClearReview.invoke()
            }
            verify(exactly = 0) {
                onClose.invoke()
            }
        }
    }

    @Test
    fun captureMode_tapOnAnEmptySpotDoesNotReachTheScreenBehind() {
        setScaffoldContent(
            isReviewVisible = false,
            screenBehind = { ScreenBehind() },
        )

        tapNearTheTopCenter()

        composeTestRule.runOnIdle {
            assertEquals(0, screenBehindClickCount)
        }
    }

    @Test
    fun reviewMode_tapOnAnEmptySpotDoesNotReachTheScreenBehind() {
        setScaffoldContent(
            isReviewVisible = true,
            screenBehind = { ScreenBehind() },
        )

        tapNearTheTopCenter()

        composeTestRule.runOnIdle {
            assertEquals(0, screenBehindClickCount)
        }
    }

    @Composable
    private fun ScreenBehind() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable { screenBehindClickCount++ },
        )
    }

    private fun tapNearTheTopCenter() {
        composeTestRule.onRoot().performTouchInput {
            click(position = percentOffset(x = 0.5f, y = 0.05f))
        }
    }

    private fun string(resourceId: Int): String {
        return targetContext.getString(resourceId)
    }
}
