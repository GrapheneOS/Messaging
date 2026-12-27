package com.android.messaging.ui.conversationpicker.common

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import com.android.common.test.helpers.targetContext
import com.android.messaging.R
import com.android.messaging.testutil.textStyleOf
import com.android.messaging.ui.core.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class PickerTopAppBarTitleTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun forwardTitle_usesTheDefaultTopAppBarTitleFont() {
        val defaultTitleStyle = setTitleBar {
            ForwardPickerTopAppBar(inSelectionMode = false)
        }

        assertTitleFont(
            expected = defaultTitleStyle,
            actual = composeTestRule.textStyleOf(
                text = targetContext.getString(R.string.forward_message_activity_title),
            ),
        )
    }

    @Test
    fun selectionTitle_usesTheDefaultTopAppBarTitleFont() {
        val defaultTitleStyle = setTitleBar {
            ForwardPickerTopAppBar(inSelectionMode = true)
        }

        assertTitleFont(
            expected = defaultTitleStyle,
            actual = composeTestRule.textStyleOf(
                text = targetContext.getString(R.string.share_selection_count, SELECTED_COUNT),
            ),
        )
    }

    @Test
    fun reviewTitle_usesTheDefaultTopAppBarTitleFont() {
        val defaultTitleStyle = setTitleBar {
            PickerReviewTopAppBar(
                title = R.string.forward_message_activity_title,
                onBack = {},
            )
        }

        assertTitleFont(
            expected = defaultTitleStyle,
            actual = composeTestRule.textStyleOf(
                text = targetContext.getString(R.string.forward_message_activity_title),
            ),
        )
    }

    private fun setTitleBar(content: @Composable () -> Unit): TextStyle {
        lateinit var defaultTitleStyle: TextStyle

        composeTestRule.setContent {
            AppTheme {
                defaultTitleStyle = MaterialTheme.typography.titleLarge

                content()
            }
        }

        return defaultTitleStyle
    }

    @Composable
    private fun ForwardPickerTopAppBar(inSelectionMode: Boolean) {
        PickerTopAppBar(
            isSearchActive = false,
            inSelectionMode = inSelectionMode,
            selectedCount = SELECTED_COUNT,
            searchState = TextFieldState(),
            title = R.string.forward_message_activity_title,
            searchHint = R.string.share_search_hint,
            onNavigateBack = {},
            onSearchOpen = {},
            onSearchClose = {},
            onSelectionClear = {},
        )
    }

    private fun assertTitleFont(expected: TextStyle, actual: TextStyle) {
        assertEquals(expected.fontSize, actual.fontSize)
        assertEquals(expected.fontWeight, actual.fontWeight)
    }

    private companion object {
        const val SELECTED_COUNT = 2
    }
}
