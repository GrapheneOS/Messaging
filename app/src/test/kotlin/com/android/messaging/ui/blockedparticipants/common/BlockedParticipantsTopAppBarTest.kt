package com.android.messaging.ui.blockedparticipants.common

import androidx.compose.material3.MaterialTheme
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
internal class BlockedParticipantsTopAppBarTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun title_usesTheDefaultTopAppBarTitleFont() {
        val defaultTitleStyle = setTopAppBar(selectedCount = 0)

        assertTitleFont(
            expected = defaultTitleStyle,
            actual = composeTestRule.textStyleOf(
                text = targetContext.getString(R.string.blocked_contacts_title),
            ),
        )
    }

    @Test
    fun selectionTitle_usesTheDefaultTopAppBarTitleFont() {
        val defaultTitleStyle = setTopAppBar(selectedCount = 2)

        assertTitleFont(
            expected = defaultTitleStyle,
            actual = composeTestRule.textStyleOf(
                text = targetContext.getString(R.string.blocked_contacts_selection_title, 2),
            ),
        )
    }

    private fun setTopAppBar(selectedCount: Int): TextStyle {
        lateinit var defaultTitleStyle: TextStyle

        composeTestRule.setContent {
            AppTheme {
                defaultTitleStyle = MaterialTheme.typography.titleLarge

                BlockedParticipantsTopAppBar(
                    onNavigateBack = {},
                    selectedCount = selectedCount,
                )
            }
        }

        return defaultTitleStyle
    }

    private fun assertTitleFont(expected: TextStyle, actual: TextStyle) {
        assertEquals(expected.fontSize, actual.fontSize)
        assertEquals(expected.fontWeight, actual.fontWeight)
    }
}
