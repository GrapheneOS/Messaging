package com.android.messaging.ui.conversationpicker.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.android.common.test.helpers.targetContext
import com.android.messaging.R
import com.android.messaging.testutil.contactTarget
import com.android.messaging.ui.conversationpicker.model.TargetUiState
import com.android.messaging.ui.core.AppTheme
import kotlin.math.roundToInt
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
internal class SelectedTargetsBarAnimationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun addingATargetThatFits_fadesTheNewChipIn() {
        val targets = setChangingTargetsContent(targetCount = 1)

        addTarget(targets = targets)
        val fadingFrames = recordFadingFrames(target = targets.value.last())

        assertTrue(
            "${fadingFrames.size} fading frames",
            fadingFrames.size >= MIN_FADING_FRAME_COUNT,
        )
    }

    @Test
    fun addingATargetToAFullRow_fadesTheNewChipInWhileTheRowScrolls() {
        val targets = setChangingTargetsContent(targetCount = FITTING_TARGET_COUNT)
        addTarget(targets = targets)
        waitForAnimations()

        addTarget(targets = targets)
        val addedChip = targets.value.last()
        val fadingFrames = recordFadingFrames(target = addedChip)
        val settledChipStart = chipFrame(target = addedChip).chipStart
        val scrollingFrameCount = fadingFrames.count { it.chipStart > settledChipStart }

        assertTrue(
            "${fadingFrames.size} fading frames",
            fadingFrames.size >= MIN_FADING_FRAME_COUNT,
        )
        assertTrue(
            "$scrollingFrameCount fading frames while the row scrolls",
            scrollingFrameCount >= MIN_SCROLLING_FRAME_COUNT,
        )
    }

    @Test
    fun addingATargetWhileTheRowScrolls_keepsFadingTheEarlierChipAndRevealsTheNewOne() {
        val targets = setChangingTargetsContent(targetCount = FITTING_TARGET_COUNT)
        addTarget(targets = targets)
        val earlierChip = targets.value.last()
        repeat(times = FRAME_COUNT_BETWEEN_TARGETS) {
            composeTestRule.mainClock.advanceTimeByFrame()
        }

        addTarget(targets = targets)
        val fadingFrames = recordFadingFrames(target = earlierChip)

        assertTrue(
            "${fadingFrames.size} fading frames",
            fadingFrames.size >= MIN_FADING_FRAME_COUNT,
        )
        assertEndsBeforeProceedButton(target = targets.value.last())
    }

    @Test
    fun addingATargetUnderTheProceedButton_scrollsTheNewChipClearOfIt() {
        assertAddedChipScrollsClearOfProceedButton(layoutDirection = LayoutDirection.Ltr)
    }

    @Test
    fun addingATargetUnderTheProceedButtonInRtl_scrollsTheNewChipClearOfIt() {
        assertAddedChipScrollsClearOfProceedButton(layoutDirection = LayoutDirection.Rtl)
    }

    @Test
    fun addingATargetPastTheLaidOutChips_scrollsTheRowToItOverSeveralFrames() {
        val targets = setChangingTargetsContent(targetCount = FITTING_TARGET_COUNT * 2)

        addTarget(targets = targets)
        composeTestRule.mainClock.advanceTimeByFrame()
        val addedChip = targets.value.last()
        removeBadge(target = addedChip).assertDoesNotExist()
        val chipEnds = List(size = ANIMATION_FRAME_COUNT) {
            composeTestRule.mainClock.advanceTimeByFrame()
            chipEndOrNull(target = addedChip)
        }
        waitForAnimations()
        val settledChipEnd = chipEnd(target = addedChip)
        val scrollingFrameCount = chipEnds.count { it != null && it > settledChipEnd }

        assertTrue(
            "$scrollingFrameCount frames while the row scrolls",
            scrollingFrameCount >= MIN_SCROLLING_FRAME_COUNT,
        )
        assertEndsBeforeProceedButton(target = addedChip)
    }

    private fun assertAddedChipScrollsClearOfProceedButton(layoutDirection: LayoutDirection) {
        val targets = setChangingTargetsContent(
            targetCount = FITTING_TARGET_COUNT,
            layoutDirection = layoutDirection,
        )

        addTarget(targets = targets)
        composeTestRule.mainClock.advanceTimeByFrame()
        val addedChip = targets.value.last()

        assertTrue(removeBadgeBounds(target = addedChip).overlaps(other = proceedButtonBounds()))
        waitForAnimations()

        assertFalse(removeBadgeBounds(target = addedChip).overlaps(other = proceedButtonBounds()))
    }

    private fun assertEndsBeforeProceedButton(target: TargetUiState) {
        val chipEnd = chipEnd(target = target)
        val proceedButtonStart = proceedButton().getUnclippedBoundsInRoot().left

        assertTrue("$chipEnd is past $proceedButtonStart", chipEnd <= proceedButtonStart)
    }

    private fun chipEndOrNull(target: TargetUiState): Dp? {
        val isLaidOut = composeTestRule
            .onAllNodesWithContentDescription(label = target.displayName, substring = true)
            .fetchSemanticsNodes()
            .isNotEmpty()

        return when {
            isLaidOut -> chipEnd(target = target)
            else -> null
        }
    }

    private fun chipEnd(target: TargetUiState): Dp {
        return removeBadge(target = target).getUnclippedBoundsInRoot().right
    }

    private fun addTarget(targets: MutableState<ImmutableList<TargetUiState>>) {
        composeTestRule.mainClock.autoAdvance = false
        targets.value = targets(count = targets.value.size + 1)
        composeTestRule.waitForIdle()
    }

    private fun waitForAnimations() {
        composeTestRule.mainClock.autoAdvance = true
        composeTestRule.waitForIdle()
    }

    private fun recordFadingFrames(target: TargetUiState): List<ChipFrame> {
        val frames = List(size = ANIMATION_FRAME_COUNT) {
            composeTestRule.mainClock.advanceTimeByFrame()
            chipFrame(target = target)
        }
        waitForAnimations()
        val settledPixel = chipFrame(target = target).pixel

        return frames.filter { frame ->
            !frame.isUnderProceedGradient &&
                frame.pixel != BACKGROUND_COLOR.toArgb() &&
                frame.pixel != settledPixel
        }
    }

    private fun chipFrame(target: TargetUiState): ChipFrame {
        val label = composeTestRule
            .onNodeWithText(text = target.displayName, substring = true)
            .fetchSemanticsNode()
            .boundsInRoot
        val probeX = (label.left + label.width * AVATAR_PROBE_FRACTION).roundToInt()
        val probeY = removeBadgeBounds(target = target).center.y.roundToInt()
        val pixels = composeTestRule.onRoot().captureToImage().toPixelMap()
        // Chips do not reach the bottom row, so only the proceed button's gradient colours it.
        val bottomPixel = pixels[probeX, pixels.height - 1].toArgb()

        return ChipFrame(
            chipStart = label.left,
            pixel = pixels[probeX, probeY].toArgb(),
            isUnderProceedGradient = bottomPixel != BACKGROUND_COLOR.toArgb(),
        )
    }

    private fun setChangingTargetsContent(
        targetCount: Int,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
    ): MutableState<ImmutableList<TargetUiState>> {
        val targets = mutableStateOf(value = targets(count = targetCount))

        composeTestRule.setContent {
            AppTheme {
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    Box(
                        modifier = Modifier
                            .width(width = HOST_WIDTH)
                            .background(color = BACKGROUND_COLOR),
                    ) {
                        SelectedTargetsBar(
                            targets = targets.value,
                            onRemove = {},
                            onProceed = {},
                            showProceedButton = true,
                        )
                    }
                }
            }
        }

        return targets
    }

    private fun removeBadgeBounds(target: TargetUiState): Rect {
        return removeBadge(target = target).fetchSemanticsNode().boundsInRoot
    }

    private fun removeBadge(target: TargetUiState): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithContentDescription(
            label = target.displayName,
            substring = true,
        )
    }

    private fun proceedButtonBounds(): Rect {
        return proceedButton().fetchSemanticsNode().boundsInRoot
    }

    private fun proceedButton(): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithContentDescription(
            label = targetContext.getString(R.string.share_selection_next),
        )
    }

    private class ChipFrame(
        val chipStart: Float,
        val pixel: Int,
        val isUnderProceedGradient: Boolean,
    )

    private companion object {
        private const val ANIMATION_FRAME_COUNT = 45
        private const val AVATAR_PROBE_FRACTION = 0.25f
        private const val FITTING_TARGET_COUNT = 3
        private const val FRAME_COUNT_BETWEEN_TARGETS = 3
        private const val MIN_FADING_FRAME_COUNT = 10
        private const val MIN_SCROLLING_FRAME_COUNT = 5

        private val BACKGROUND_COLOR = Color.White
        private val HOST_WIDTH = 320.dp

        private fun targets(count: Int): ImmutableList<TargetUiState> {
            return List(size = count) { index ->
                contactTarget(contactId = index + 1L, destination = "+1555010$index")
            }.toImmutableList()
        }
    }
}
