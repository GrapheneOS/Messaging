package com.android.messaging.ui.appsettings.general.ui

import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isDialog
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import com.android.common.test.helpers.targetContext
import com.android.messaging.R
import com.android.messaging.data.appsettings.model.ConversationSwipeOption
import com.android.messaging.ui.appsettings.general.model.AppSettingsAction as Action
import com.android.messaging.ui.appsettings.general.model.AppSettingsUiState
import com.android.messaging.ui.core.AppTheme
import io.mockk.mockk
import io.mockk.verify
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w640dp-h320dp-land", fontScale = 2.0f)
internal class AppSettingsSwipeOptionDialogSmallWindowTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val onAction: (Action) -> Unit = mockk(relaxed = true)

    @Test
    fun swipeOptionDialog_lastOptionIsReachableInShortWindowWithLargeFont() {
        setContent()

        val title = targetContext.getString(R.string.swipe_start_to_end_pref_title)
        composeTestRule.onNode(hasScrollAction()).performScrollToNode(hasText(title))
        composeTestRule.onNodeWithText(title).performClick()

        val lastOption = ConversationSwipeOption.entries.last()
        composeTestRule
            .onNode(isSelectable() and hasText(targetContext.getString(lastOption.labelRes)))
            .performScrollTo()
            .performClick()

        verify(exactly = 1) {
            onAction(Action.ConversationSwipeStartToEndOptionChanged(lastOption))
        }
        composeTestRule.onNode(isDialog()).assertDoesNotExist()
    }

    private fun setContent(
        appSettings: AppSettingsUiState = AppSettingsUiState(),
    ) {
        composeTestRule.setContent {
            AppTheme {
                AppSettingsScreen(
                    appSettings = appSettings,
                    onAction = onAction,
                    onNavigateBack = {},
                    onPrivacyClick = {},
                )
            }
        }
    }
}
