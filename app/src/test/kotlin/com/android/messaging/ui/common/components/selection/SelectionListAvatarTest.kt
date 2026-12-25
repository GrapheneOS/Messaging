package com.android.messaging.ui.common.components.selection

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.android.messaging.ui.core.AppTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
internal class SelectionListAvatarTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var isSelected by mutableStateOf(false)

    @Test
    fun selectionChange_replacesTheAvatarAndBringsItBack() {
        setContent()
        composeTestRule.onNodeWithText(LABEL).assertIsDisplayed()

        select(isSelected = true)
        composeTestRule.onNodeWithText(LABEL).assertDoesNotExist()

        select(isSelected = false)
        composeTestRule.onNodeWithText(LABEL).assertIsDisplayed()
    }

    @Test
    fun selectedFromTheStart_hidesTheAvatarUntilDeselected() {
        isSelected = true
        setContent()
        composeTestRule.onNodeWithText(LABEL).assertDoesNotExist()

        select(isSelected = false)
        composeTestRule.onNodeWithText(LABEL).assertIsDisplayed()
    }

    @Test
    fun selectionChange_fadesTheOldAvatarOutInsteadOfDroppingIt() {
        setContent()
        composeTestRule.mainClock.autoAdvance = false

        isSelected = true
        advanceToTheMiddleOfTheAnimation()
        composeTestRule.onNodeWithText(LABEL).assertExists()

        composeTestRule.mainClock.autoAdvance = true
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText(LABEL).assertDoesNotExist()
    }

    @Test
    fun selectionTakenBackDuringTheAnimation_leavesOneAvatar() {
        setContent()
        composeTestRule.mainClock.autoAdvance = false

        isSelected = true
        advanceToTheMiddleOfTheAnimation()
        isSelected = false
        advanceToTheMiddleOfTheAnimation()

        composeTestRule.mainClock.autoAdvance = true
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText(LABEL).assertIsDisplayed()
    }

    private fun setContent() {
        composeTestRule.setContent {
            AppTheme {
                SelectionListAvatar(
                    avatarUri = null,
                    fallbackLabel = LABEL,
                    colorSeedCode = null,
                    isSelected = isSelected,
                )
            }
        }
        composeTestRule.waitForIdle()
    }

    private fun select(isSelected: Boolean) {
        this.isSelected = isSelected
        composeTestRule.waitForIdle()
    }

    private fun advanceToTheMiddleOfTheAnimation() {
        // One frame to recompose, one to start the animation
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.waitForIdle()
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeBy(milliseconds = HALF_OF_FADE_OUT_MILLIS)
    }

    private companion object {
        private const val HALF_OF_FADE_OUT_MILLIS = 75L
        private const val LABEL = "A"
    }
}
