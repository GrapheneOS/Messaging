package com.android.messaging.ui.appsettings.privacy.ui

import androidx.activity.ComponentActivity
import androidx.annotation.StringRes
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.android.messaging.R
import com.android.messaging.data.appsettings.model.LinkOpeningMode
import com.android.messaging.data.appsettings.model.MessageRetention
import com.android.messaging.ui.appsettings.general.model.AppSettingsAction as Action
import com.android.messaging.ui.appsettings.general.model.AppSettingsUiState
import com.android.messaging.ui.appsettings.general.model.MessageRetentionConfirmation
import com.android.messaging.ui.core.AppTheme
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class PrivacySettingsScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var onAction: (Action) -> Unit

    @Before
    fun setup() {
        onAction = mockk(relaxed = true)
    }

    @Test
    fun youTubeLinkPreviewsToggle_displaysTitleSummaryAndDefaultsToOff() {
        setContent()

        val title = composeTestRule.activity.getString(
            R.string.youtube_link_previews_pref_title,
        )
        val summary = composeTestRule.activity.getString(
            R.string.youtube_link_previews_pref_summary,
        )
        composeTestRule.onNodeWithText(title).assertIsDisplayed()
        composeTestRule.onNodeWithText(summary).assertIsDisplayed()
        composeTestRule.onNode(isToggleable()).assertIsOff()
    }

    @Test
    fun youTubeLinkPreviewsToggle_delegatesToScreenModel() {
        setContent()

        val title = composeTestRule.activity.getString(
            R.string.youtube_link_previews_pref_title,
        )
        composeTestRule.onNodeWithText(title).performClick()

        verify(exactly = 1) {
            onAction(Action.YouTubeLinkPreviewsChanged(true))
        }
    }

    @Test
    fun linkOpeningItem_showsCurrentMode() {
        setContent(appSettings = AppSettingsUiState(linkOpeningMode = LinkOpeningMode.DoNotOpen))

        composeTestRule.onNodeWithText(string(R.string.link_opening_pref_title))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(string(R.string.link_opening_off)).assertIsDisplayed()
    }

    @Test
    fun linkOpeningDialog_selectsCurrentModeAndConfirmsNewMode() {
        setContent()

        composeTestRule.onNodeWithText(string(R.string.link_opening_pref_title)).performClick()
        composeTestRule.onNode(linkOpeningOption(titleResId = R.string.link_opening_ask))
            .assertIsSelected()
        composeTestRule.onNode(linkOpeningOption(titleResId = R.string.link_opening_open))
            .performClick()
        composeTestRule.onNodeWithText(string(android.R.string.ok)).performClick()

        verify(exactly = 1) {
            onAction(Action.LinkOpeningModeChanged(LinkOpeningMode.OpenOnTap))
        }
        composeTestRule.onNodeWithText(string(android.R.string.ok)).assertDoesNotExist()
    }

    @Test
    fun linkOpeningDialog_cancelKeepsMode() {
        setContent()

        composeTestRule.onNodeWithText(string(R.string.link_opening_pref_title)).performClick()
        composeTestRule.onNode(linkOpeningOption(titleResId = R.string.link_opening_off))
            .performClick()
        composeTestRule.onNodeWithText(string(android.R.string.cancel)).performClick()

        verify(exactly = 0) { onAction(any<Action.LinkOpeningModeChanged>()) }
        composeTestRule.onNodeWithText(string(android.R.string.cancel)).assertDoesNotExist()
    }

    @Test
    fun messageRetentionItem_showsTitleAndDefaultsToOff() {
        setContent(appSettings = AppSettingsUiState(isDefaultSmsApp = true))

        composeTestRule.onNodeWithText(string(R.string.message_retention_pref_title))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(string(R.string.message_retention_off)).assertIsDisplayed()
    }

    @Test
    fun messageRetentionItem_showsTheConfiguredAge() {
        setContent(
            appSettings = AppSettingsUiState(
                isDefaultSmsApp = true,
                messageRetention = MessageRetention.ThirtyDays,
            ),
        )

        composeTestRule.onNodeWithText(string(R.string.message_retention_pref_title))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(
            string(
                R.string.message_retention_delete_older_than,
                string(R.string.message_retention_30_days),
            ),
        ).assertIsDisplayed()
    }

    @Test
    fun messageRetentionItem_whenNotDefaultSmsApp_isDisabledWithAnExplanation() {
        setContent(
            appSettings = AppSettingsUiState(
                isDefaultSmsApp = false,
                messageRetention = MessageRetention.ThirtyDays,
            ),
        )

        composeTestRule.onNodeWithText(string(R.string.message_retention_pref_title))
            .assertIsNotEnabled()
        composeTestRule.onNodeWithText(string(R.string.message_retention_requires_default_sms_app))
            .assertIsDisplayed()
    }

    @Test
    fun messageRetentionDialog_selectsCurrentRetentionAndConfirmsTheNewOne() {
        setContent(appSettings = AppSettingsUiState(isDefaultSmsApp = true))

        composeTestRule.onNodeWithText(string(R.string.message_retention_pref_title)).performClick()
        composeTestRule.onNode(retentionOption(R.string.message_retention_off)).assertIsSelected()
        composeTestRule.onNode(retentionOption(R.string.message_retention_90_days))
            .performClick()
        composeTestRule.onNodeWithText(string(android.R.string.ok)).performClick()

        verify(exactly = 1) {
            onAction(Action.MessageRetentionChange.Selected(MessageRetention.NinetyDays))
        }
        composeTestRule.onNodeWithText(string(android.R.string.ok)).assertDoesNotExist()
    }

    @Test
    fun messageRetentionDialog_cancelKeepsRetention() {
        setContent(appSettings = AppSettingsUiState(isDefaultSmsApp = true))

        composeTestRule.onNodeWithText(string(R.string.message_retention_pref_title)).performClick()
        composeTestRule.onNode(retentionOption(R.string.message_retention_30_days)).performClick()
        composeTestRule.onNodeWithText(string(android.R.string.cancel)).performClick()

        verify(exactly = 0) { onAction(any<Action.MessageRetentionChange.Selected>()) }
        composeTestRule.onNodeWithText(string(android.R.string.cancel)).assertDoesNotExist()
    }

    @Test
    fun messageRetentionConfirmation_showsTheCountAndConfirms() {
        setContent(
            appSettings = AppSettingsUiState(
                isDefaultSmsApp = true,
                messageRetention = MessageRetention.NinetyDays,
                messageRetentionConfirmation = MessageRetentionConfirmation(
                    retention = MessageRetention.ThirtyDays,
                    affectedMessageCount = 5,
                ),
            ),
        )

        composeTestRule.onNodeWithText(
            string(
                R.string.message_retention_confirm_title,
                string(R.string.message_retention_30_days),
            ),
        ).assertIsDisplayed()
        composeTestRule.onNodeWithText(quantity(R.plurals.message_retention_confirm_text, 5))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(string(R.string.delete_message_confirmation_button))
            .performClick()

        verify(exactly = 1) { onAction(Action.MessageRetentionChange.Confirmed) }
    }

    @Test
    fun messageRetentionConfirmation_cancelDismisses() {
        setContent(
            appSettings = AppSettingsUiState(
                isDefaultSmsApp = true,
                messageRetentionConfirmation = MessageRetentionConfirmation(
                    retention = MessageRetention.ThirtyDays,
                    affectedMessageCount = 5,
                ),
            ),
        )

        composeTestRule.onNodeWithText(string(android.R.string.cancel)).performClick()

        verify(exactly = 1) { onAction(Action.MessageRetentionChange.Dismissed) }
        verify(exactly = 0) { onAction(Action.MessageRetentionChange.Confirmed) }
    }

    private fun retentionOption(@StringRes labelResId: Int): SemanticsMatcher {
        return isSelectable() and hasText(string(labelResId))
    }

    private fun linkOpeningOption(@StringRes titleResId: Int): SemanticsMatcher {
        return isSelectable() and hasText(string(titleResId))
    }

    private fun string(@StringRes resId: Int, vararg formatArgs: Any): String {
        return composeTestRule.activity.getString(resId, *formatArgs)
    }

    private fun quantity(pluralResId: Int, count: Int): String {
        return composeTestRule.activity.resources.getQuantityString(pluralResId, count, count)
    }

    private fun setContent(appSettings: AppSettingsUiState = AppSettingsUiState()) {
        composeTestRule.setContent {
            AppTheme {
                PrivacySettingsScreen(
                    appSettings = appSettings,
                    onAction = onAction,
                    onNavigateBack = {},
                )
            }
        }
    }
}
