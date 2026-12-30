package com.android.messaging.ui.common.components.selection

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.text.TextLayoutResult
import com.android.messaging.ui.core.AppTheme
import kotlin.math.abs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
internal class SelectionListItemTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var isSelected by mutableStateOf(false)
    private var isIndicatorVisible by mutableStateOf(false)
    private lateinit var colors: SelectionListItemColors

    @Test
    fun selectionChange_recolorsTheRowAndBringsTheColorsBack() {
        setContent()
        assertRowColors(isSelected = false)

        select(isSelected = true)
        row().assertIsSelected()
        assertRowColors(isSelected = true)

        select(isSelected = false)
        row().assertIsNotSelected()
        assertRowColors(isSelected = false)
    }

    @Test
    fun selectedFromTheStart_hasTheColorsOfASelectedRow() {
        isSelected = true
        setContent()
        assertRowColors(isSelected = true)

        select(isSelected = false)
        assertRowColors(isSelected = false)
    }

    @Test
    fun selectionChange_fadesTheColorsInsteadOfSwitchingThem() {
        setContent()
        composeTestRule.mainClock.autoAdvance = false

        isSelected = true
        val containerColors = List(size = SAMPLE_COUNT) {
            advanceTime(frames = 2)
            containerColor()
        }

        val distances = containerColors.map { color ->
            distance(from = colors.containerColor, to = color)
        }
        assertEquals(distances.sorted(), distances)
        assertTrue("$containerColors", containerColors.toSet().size > SAMPLE_COUNT / 2)
        assertColor(expected = colors.selectedContainerColor, actual = containerColors.last())
    }

    @Test
    fun selectionTakenBackDuringTheFade_turnsAroundWithoutAJump() {
        setContent()
        composeTestRule.mainClock.autoAdvance = false

        isSelected = true
        advanceTime(frames = HALF_OF_FADE_FRAMES)
        val colorBefore = containerColor()
        isSelected = false
        advanceTime(frames = 1)

        val quarterOfTheWay = lerp(
            start = colors.containerColor,
            stop = colors.selectedContainerColor,
            fraction = 0.25f,
        )
        val largestStep = distance(from = colors.containerColor, to = quarterOfTheWay)
        assertTrue(distance(from = colors.containerColor, to = colorBefore) > 0f)
        assertTrue(distance(from = colorBefore, to = containerColor()) < largestStep)

        composeTestRule.mainClock.autoAdvance = true
        composeTestRule.waitForIdle()
        assertRowColors(isSelected = false)
    }

    @Test
    fun trailingIndicator_comesAndGoes() {
        setContent()
        indicator().assertDoesNotExist()

        isIndicatorVisible = true
        composeTestRule.mainClock.autoAdvance = false
        advanceTime(frames = INDICATOR_ANIMATION_FRAMES)
        indicator().assertIsDisplayed()

        isIndicatorVisible = false
        advanceTime(frames = HALF_OF_FADE_FRAMES)
        indicator().assertExists()
        advanceTime(frames = INDICATOR_ANIMATION_FRAMES)
        indicator().assertDoesNotExist()
    }

    private fun setContent() {
        composeTestRule.setContent {
            AppTheme {
                colors = currentSelectionListItemColors()

                SelectionListItem(
                    modifier = Modifier.testTag(ROW_TAG),
                    primaryText = PRIMARY_TEXT,
                    secondaryText = SECONDARY_TEXT,
                    isSelected = isSelected,
                    enabled = true,
                    shape = SelectionListItemTokens.singleShape,
                    onClick = {},
                    onLongClick = null,
                    leadingContent = {},
                    trailingContent = {
                        SelectionListTrailingIndicator(
                            visible = isIndicatorVisible,
                            testTag = INDICATOR_TAG,
                        )
                    },
                )
            }
        }
        composeTestRule.waitForIdle()
    }

    private fun select(isSelected: Boolean) {
        this.isSelected = isSelected
        composeTestRule.waitForIdle()
    }

    private fun advanceTime(frames: Int) {
        composeTestRule.waitForIdle()

        repeat(times = frames) {
            composeTestRule.mainClock.advanceTimeByFrame()
            composeTestRule.waitForIdle()
        }
    }

    private fun assertRowColors(isSelected: Boolean) {
        val (container, primaryText, secondaryText) = when {
            isSelected -> {
                Triple(
                    colors.selectedContainerColor,
                    colors.selectedPrimaryTextColor,
                    colors.selectedSecondaryTextColor,
                )
            }

            else -> {
                Triple(colors.containerColor, colors.primaryTextColor, colors.secondaryTextColor)
            }
        }

        assertColor(expected = container, actual = containerColor())
        assertColor(expected = primaryText, actual = textColor(text = PRIMARY_TEXT))
        assertColor(expected = secondaryText, actual = textColor(text = SECONDARY_TEXT))
    }

    private fun assertColor(expected: Color, actual: Color) {
        assertTrue("$expected $actual", distance(from = expected, to = actual) < COLOR_TOLERANCE)
    }

    private fun distance(from: Color, to: Color): Float {
        return abs(from.red - to.red) +
            abs(from.green - to.green) +
            abs(from.blue - to.blue) +
            abs(from.alpha - to.alpha)
    }

    private fun containerColor(): Color {
        val pixels = row().captureToImage().toPixelMap()

        return pixels[pixels.width / 2, 2]
    }

    private fun textColor(text: String): Color {
        val layoutResults = mutableListOf<TextLayoutResult>()
        composeTestRule
            .onNodeWithText(text = text, useUnmergedTree = true)
            .fetchSemanticsNode()
            .config[SemanticsActions.GetTextLayoutResult]
            .action
            ?.invoke(layoutResults)

        return layoutResults.single().layoutInput.style.color
    }

    private fun row(): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithTag(testTag = ROW_TAG)
    }

    private fun indicator(): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithTag(testTag = INDICATOR_TAG, useUnmergedTree = true)
    }

    private companion object {
        private const val COLOR_TOLERANCE = 0.02f
        private const val HALF_OF_FADE_FRAMES = 6
        private const val INDICATOR_ANIMATION_FRAMES = 60
        private const val INDICATOR_TAG = "indicator"
        private const val PRIMARY_TEXT = "Name"
        private const val ROW_TAG = "row"
        private const val SAMPLE_COUNT = 10
        private const val SECONDARY_TEXT = "Number"
    }
}
