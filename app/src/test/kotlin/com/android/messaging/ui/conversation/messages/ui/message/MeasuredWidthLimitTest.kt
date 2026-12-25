package com.android.messaging.ui.conversation.messages.ui.message

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LookaheadScope
import androidx.compose.ui.layout.approachLayout
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class MeasuredWidthLimitTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun widthAtMost_followsTheWidthMeasuredByTheParent() {
        var parentWidth by mutableStateOf(200.dp)

        composeTestRule.setContent {
            val limit = remember { MeasuredWidthLimit() }

            Box(
                modifier = Modifier
                    .width(parentWidth)
                    .updateWidthLimit(limit = limit) { width -> width / 2 },
            ) {
                LimitedChild(
                    limit = limit,
                    modifier = Modifier.testTag(CHILD_TAG),
                )
            }
        }

        composeTestRule.onNodeWithTag(CHILD_TAG).assertWidthIsEqualTo(100.dp)

        parentWidth = 120.dp
        composeTestRule.onNodeWithTag(CHILD_TAG).assertWidthIsEqualTo(60.dp)
    }

    @Test
    fun widthAtMost_firstLimit_measuresTheContentOnce() {
        var measureCount = 0

        composeTestRule.setContent {
            val limit = remember { MeasuredWidthLimit() }

            Box(
                modifier = Modifier.updateWidthLimit(limit = limit) { width -> width / 2 },
            ) {
                LimitedChild(
                    limit = limit,
                    modifier = Modifier.onMeasured { _, _ -> measureCount++ },
                )
            }
        }
        composeTestRule.waitForIdle()

        assertEquals(1, measureCount)
    }

    @Test
    fun widthAtMost_whileAPaneIsResized_keepsTheCurrentAndTheFinalLimitApart() {
        var currentWidth: Dp? = null
        var finalWidth: Dp? = null

        composeTestRule.setContent {
            val limit = remember { MeasuredWidthLimit() }

            LookaheadScope {
                Box(
                    modifier = Modifier
                        .width(FINAL_PANE_WIDTH)
                        .currentPaneWidth(width = CURRENT_PANE_WIDTH)
                        .updateWidthLimit(limit = limit) { width -> width / 2 },
                ) {
                    LimitedChild(
                        limit = limit,
                        modifier = Modifier.onMeasured { isLookingAhead, width ->
                            when {
                                isLookingAhead -> finalWidth = width
                                else -> currentWidth = width
                            }
                        },
                    )
                }
            }
        }
        composeTestRule.waitForIdle()

        assertEquals(FINAL_PANE_WIDTH / 2, finalWidth)
        assertEquals(CURRENT_PANE_WIDTH / 2, currentWidth)
    }

    @Composable
    private fun LimitedChild(
        limit: MeasuredWidthLimit,
        modifier: Modifier,
    ) {
        Box(
            modifier = modifier
                .widthAtMost(limit = limit)
                .fillMaxWidth()
                .height(10.dp),
        )
    }

    /** A pane that is still on its way to the size it was given. */
    private fun Modifier.currentPaneWidth(width: Dp): Modifier {
        return approachLayout(
            isMeasurementApproachInProgress = { true },
        ) { measurable, constraints ->
            val placeable = measurable.measure(
                constraints = constraints.copy(
                    minWidth = width.roundToPx(),
                    maxWidth = width.roundToPx(),
                ),
            )
            layout(width = placeable.width, height = placeable.height) {
                placeable.place(x = 0, y = 0)
            }
        }
    }

    private fun Modifier.onMeasured(onMeasured: (isLookingAhead: Boolean, Dp) -> Unit): Modifier {
        return layout { measurable, constraints ->
            val placeable = measurable.measure(constraints = constraints)
            onMeasured(isLookingAhead, placeable.width.toDp())

            layout(width = placeable.width, height = placeable.height) {
                placeable.place(x = 0, y = 0)
            }
        }
    }

    private companion object {
        private const val CHILD_TAG = "child"
        private val CURRENT_PANE_WIDTH = 120.dp
        private val FINAL_PANE_WIDTH = 200.dp
    }
}
