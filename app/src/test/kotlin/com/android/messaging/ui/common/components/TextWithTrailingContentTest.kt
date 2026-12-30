package com.android.messaging.ui.common.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.android.messaging.ui.core.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
internal class TextWithTrailingContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var text by mutableStateOf(SHORT_TEXT)

    @Test
    fun trailingContent_staysRightAfterTheTextWhenTheTextChanges() {
        setContent()
        val leftAfterShortText = assertTrailingContentFollows(text = SHORT_TEXT)

        text = LONG_TEXT
        composeTestRule.waitForIdle()
        val leftAfterLongText = assertTrailingContentFollows(text = LONG_TEXT)

        assertTrue(leftAfterLongText > leftAfterShortText)
    }

    @Test
    fun trailingContent_followsTheFirstLineWhenOnlyThatLineChanges() {
        text = "$SHORT_TEXT\n$LONG_TEXT"
        setContent(maxLines = 2)
        val leftAfterShortLine = trailingContentLeft()

        text = "$SHORT_TEXT!!!\n$LONG_TEXT"
        composeTestRule.waitForIdle()

        assertTrue(trailingContentLeft() > leftAfterShortLine)
    }

    @Test
    fun trailingContent_isMeasuredOnce() {
        var measureCount = 0

        setContent(
            modifier = Modifier.layout { measurable, constraints ->
                measureCount++
                val placeable = measurable.measure(constraints = constraints)

                layout(width = placeable.width, height = placeable.height) {
                    placeable.place(x = 0, y = 0)
                }
            },
        )

        assertEquals(1, measureCount)
    }

    @Test
    fun noTrailingContent_showsTheText() {
        setContent(hasTrailingContent = false)

        composeTestRule.onNodeWithText(SHORT_TEXT).assertIsDisplayed()
        composeTestRule.onNodeWithTag(TRAILING_TAG).assertDoesNotExist()
    }

    private fun setContent(
        modifier: Modifier = Modifier,
        hasTrailingContent: Boolean = true,
        maxLines: Int = 1,
    ) {
        composeTestRule.setContent {
            AppTheme {
                TextWithTrailingContent(
                    text = AnnotatedString(text),
                    modifier = modifier,
                    trailingSpacing = SPACING,
                    trailingContent = when {
                        hasTrailingContent -> {
                            { Box(modifier = Modifier.size(8.dp).testTag(TRAILING_TAG)) }
                        }

                        else -> null
                    },
                    maxLines = maxLines,
                )
            }
        }
        composeTestRule.waitForIdle()
    }

    private fun assertTrailingContentFollows(text: String): Float {
        val textRight = composeTestRule.onNodeWithText(text).getBoundsInRoot().right
        val trailingLeft = trailingContentLeft()

        assertEquals((textRight + SPACING).value, trailingLeft, PIXEL_TOLERANCE_DP)

        return trailingLeft
    }

    private fun trailingContentLeft(): Float {
        return composeTestRule.onNodeWithTag(TRAILING_TAG).getBoundsInRoot().left.value
    }

    private companion object {
        private const val SHORT_TEXT = "Hi"
        private const val LONG_TEXT = "Hi, are you there?"
        private const val TRAILING_TAG = "trailing"
        private const val PIXEL_TOLERANCE_DP = 1f
        private val SPACING = 4.dp
    }
}
