package com.android.messaging.ui.conversation.composer.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import com.android.messaging.ui.conversation.composer.model.ConversationSendActionButtonMode
import com.android.messaging.ui.core.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationSendActionButtonTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var isRecordingActive by mutableStateOf(false)

    @Test
    fun button_pulsesOnlyWhileARecordingIsActive() {
        composeTestRule.mainClock.autoAdvance = false
        setButtonContent()
        val idleWidth = buttonWidth()

        changeRecording(isActive = true)
        val pulseStartWidth = buttonWidth()
        advanceTime(millis = PULSE_GROWTH_MILLIS)
        assertTrue(buttonWidth() > pulseStartWidth)

        changeRecording(isActive = false)
        assertEquals(idleWidth, buttonWidth(), WIDTH_TOLERANCE)
        advanceTime(millis = PULSE_GROWTH_MILLIS)
        assertEquals(idleWidth, buttonWidth(), WIDTH_TOLERANCE)
    }

    private fun setButtonContent() {
        composeTestRule.setContent {
            AppTheme {
                ConversationSendActionButton(
                    modifier = Modifier.padding(all = 32.dp),
                    enabled = true,
                    mode = ConversationSendActionButtonMode.Stop,
                    isRecordingActive = isRecordingActive,
                    isRecordingLocked = true,
                    onClick = {},
                    onLockedStopClick = {},
                    onRecordGestureStart = {},
                    onRecordGestureMove = {},
                    onRecordGestureLock = { true },
                    onRecordGestureFinish = {},
                    onSendActionLongClick = {},
                )
            }
        }
    }

    private fun changeRecording(isActive: Boolean) {
        isRecordingActive = isActive
        // Without this the button would notice the change only after the time has passed.
        composeTestRule.waitForIdle()
        advanceTime(millis = SCALE_CHANGE_MILLIS)
    }

    private fun buttonWidth(): Float {
        return composeTestRule
            .onNode(hasClickAction())
            .fetchSemanticsNode()
            .boundsInRoot
            .width
    }

    private fun advanceTime(millis: Long) {
        composeTestRule.mainClock.advanceTimeBy(milliseconds = millis)
        composeTestRule.waitForIdle()
    }

    private companion object {
        private const val SCALE_CHANGE_MILLIS = 500L
        private const val PULSE_GROWTH_MILLIS = 400L
        private const val WIDTH_TOLERANCE = 0.5f
    }
}
