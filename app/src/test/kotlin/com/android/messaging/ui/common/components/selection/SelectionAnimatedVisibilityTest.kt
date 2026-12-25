package com.android.messaging.ui.common.components.selection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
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
internal class SelectionAnimatedVisibilityTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var isVisible by mutableStateOf(false)

    @Test
    fun visibleFromTheStart_isShownWithoutAnAnimation() {
        isVisible = true
        setContent()

        assertEquals(1f, opacity(), OPACITY_TOLERANCE)
    }

    @Test
    fun visibilityChange_fadesTheContentInAndOut() {
        setContent()

        isVisible = true
        val opacitiesIn = opacitiesOfFrames(count = WHOLE_ANIMATION_FRAMES)
        isVisible = false
        val opacitiesOut = opacitiesOfFrames(count = WHOLE_ANIMATION_FRAMES)

        assertNoJumps(opacities = listOf(0f) + opacitiesIn + opacitiesOut)
        assertEquals(1f, opacitiesIn.last(), OPACITY_TOLERANCE)
        assertEquals(0f, opacitiesOut.last(), OPACITY_TOLERANCE)
    }

    @Test
    fun hiddenWhileStillComing_fadesOutFromWhereItWas() {
        setContent()

        isVisible = true
        val opacitiesIn = opacitiesOfFrames(count = PART_OF_ANIMATION_FRAMES)
        isVisible = false
        val opacitiesOut = opacitiesOfFrames(count = WHOLE_ANIMATION_FRAMES)

        assertTrue("$opacitiesIn", opacitiesIn.last() in 0.2f..0.8f)
        assertNoJumps(opacities = opacitiesIn + opacitiesOut)
        assertEquals(0f, opacitiesOut.last(), OPACITY_TOLERANCE)
    }

    @Test
    fun shownWhileStillGoing_fadesInFromWhereItWas() {
        isVisible = true
        setContent()

        isVisible = false
        val opacitiesOut = opacitiesOfFrames(count = PART_OF_ANIMATION_FRAMES)
        isVisible = true
        val opacitiesIn = opacitiesOfFrames(count = WHOLE_ANIMATION_FRAMES)

        assertTrue("$opacitiesOut", opacitiesOut.last() in 0.2f..0.8f)
        assertNoJumps(opacities = opacitiesOut + opacitiesIn)
        assertEquals(1f, opacitiesIn.last(), OPACITY_TOLERANCE)
    }

    private fun setContent() {
        composeTestRule.setContent {
            Box(
                modifier = Modifier
                    .testTag(CONTAINER_TAG)
                    .size(size = 40.dp)
                    .background(color = Color.White),
            ) {
                SelectionAnimatedVisibility(visible = isVisible) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.Black),
                    )
                }
            }
        }
        composeTestRule.waitForIdle()
        composeTestRule.mainClock.autoAdvance = false
    }

    private fun opacitiesOfFrames(count: Int): List<Float> {
        composeTestRule.waitForIdle()

        return List(size = count) {
            composeTestRule.mainClock.advanceTimeByFrame()
            composeTestRule.waitForIdle()
            opacity()
        }
    }

    private fun opacity(): Float {
        val pixels = composeTestRule
            .onNodeWithTag(testTag = CONTAINER_TAG)
            .captureToImage()
            .toPixelMap()

        return 1f - pixels[pixels.width / 2, pixels.height / 2].red
    }

    private fun assertNoJumps(opacities: List<Float>) {
        val largestStep = opacities.zipWithNext { previous, next -> abs(next - previous) }.max()

        assertTrue("$opacities", largestStep < LARGEST_SMOOTH_STEP)
    }

    private companion object {
        private const val CONTAINER_TAG = "container"
        private const val LARGEST_SMOOTH_STEP = 0.3f
        private const val OPACITY_TOLERANCE = 0.01f
        private const val PART_OF_ANIMATION_FRAMES = 6
        private const val WHOLE_ANIMATION_FRAMES = 60
    }
}
