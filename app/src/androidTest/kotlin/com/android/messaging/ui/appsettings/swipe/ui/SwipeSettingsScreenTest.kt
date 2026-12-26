package com.android.messaging.ui.appsettings.swipe.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isDialog
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.android.messaging.R
import com.android.messaging.data.appsettings.model.ConversationSwipeOption
import com.android.messaging.data.appsettings.model.ConversationSwipeSettings
import com.android.messaging.ui.appsettings.general.model.AppSettingsAction as Action
import com.android.messaging.ui.appsettings.general.model.AppSettingsUiState
import com.android.messaging.ui.core.AppTheme
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SwipeSettingsScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var onAction: (Action) -> Unit

    @Before
    fun setup() {
        onAction = mockk(relaxed = true)
    }

    @Test
    fun conversationListSection_showsSelectedOptionForEachDirection() {
        val appSettings = AppSettingsUiState(
            conversationSwipeSettings = ConversationSwipeSettings(
                startToEnd = ConversationSwipeOption.Delete,
                endToStart = ConversationSwipeOption.ToggleRead,
            ),
        )

        setContent(appSettings = appSettings)

        composeTestRule
            .onNode(
                hasText(string(R.string.swipe_start_to_end_pref_title)) and
                    hasText(string(R.string.action_delete)),
            )
            .assertIsDisplayed()
        composeTestRule
            .onNode(
                hasText(string(R.string.swipe_end_to_start_pref_title)) and
                    hasText(string(R.string.swipe_action_toggle_read)),
            )
            .assertIsDisplayed()
    }

    @Test
    fun swipeOptionDialog_selectingOptionDoesNotSaveUntilOk() {
        setContent()

        openDialog(titleResId = R.string.swipe_start_to_end_pref_title)

        composeTestRule.onNode(isDialog()).assertIsDisplayed()
        optionNode(R.string.swipe_action_toggle_read).assertIsSelected()

        optionNode(R.string.action_delete).performClick()

        composeTestRule.onNode(isDialog()).assertIsDisplayed()
        optionNode(R.string.action_delete).assertIsSelected()
        optionNode(R.string.swipe_action_toggle_read).assertIsNotSelected()
        verify(exactly = 0) {
            onAction(any<Action.ConversationSwipeStartToEndOptionChanged>())
        }
    }

    @Test
    fun swipeStartToEndSelection_delegatesToScreenModelOnOk() {
        setContent()

        openDialog(titleResId = R.string.swipe_start_to_end_pref_title)

        optionNode(R.string.action_delete).performClick()
        composeTestRule.onNodeWithText(string(android.R.string.ok)).performClick()

        verify(exactly = 1) {
            onAction(
                Action.ConversationSwipeStartToEndOptionChanged(ConversationSwipeOption.Delete),
            )
        }
        composeTestRule.onNode(isDialog()).assertDoesNotExist()
    }

    @Test
    fun swipeEndToStartSelection_delegatesToScreenModelOnOk() {
        setContent()

        openDialog(titleResId = R.string.swipe_end_to_start_pref_title)

        optionNode(R.string.swipe_action_toggle_read).performClick()
        composeTestRule.onNodeWithText(string(android.R.string.ok)).performClick()

        verify(exactly = 1) {
            onAction(
                Action.ConversationSwipeEndToStartOptionChanged(ConversationSwipeOption.ToggleRead),
            )
        }
        composeTestRule.onNode(isDialog()).assertDoesNotExist()
    }

    @Test
    fun swipeOptionDialog_cancelClosesWithoutChangingOption() {
        setContent()

        openDialog(titleResId = R.string.swipe_end_to_start_pref_title)
        optionNode(R.string.action_delete).performClick()
        composeTestRule.onNodeWithText(string(android.R.string.cancel)).performClick()

        composeTestRule.onNode(isDialog()).assertDoesNotExist()
        verify(exactly = 0) {
            onAction(any<Action.ConversationSwipeEndToStartOptionChanged>())
        }
    }

    @Test
    fun swipeOptionDialog_reopeningAfterCancelShowsSavedOption() {
        setContent()

        openDialog(titleResId = R.string.swipe_end_to_start_pref_title)
        optionNode(R.string.action_delete).performClick()
        composeTestRule.onNodeWithText(string(android.R.string.cancel)).performClick()

        openDialog(titleResId = R.string.swipe_end_to_start_pref_title)

        optionNode(R.string.action_archive).assertIsSelected()
        optionNode(R.string.action_delete).assertIsNotSelected()
    }

    private fun openDialog(titleResId: Int) {
        composeTestRule.onNodeWithText(string(titleResId)).performClick()
    }

    private fun optionNode(labelResId: Int) =
        composeTestRule.onNode(isSelectable() and hasText(string(labelResId)))

    private fun string(resId: Int): String {
        return composeTestRule.activity.getString(resId)
    }

    private fun setContent(
        appSettings: AppSettingsUiState = AppSettingsUiState(),
    ) {
        composeTestRule.setContent {
            AppTheme {
                SwipeSettingsScreen(
                    appSettings = appSettings,
                    onAction = onAction,
                    onNavigateBack = {},
                )
            }
        }
    }
}
