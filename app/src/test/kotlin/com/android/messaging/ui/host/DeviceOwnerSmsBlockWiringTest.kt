package com.android.messaging.ui.host

import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.android.common.test.helpers.targetContext
import com.android.messaging.R
import com.android.messaging.data.devicepolicy.SmsRestrictionChecker
import com.android.messaging.domain.onboarding.usecase.SelfPhoneNumberPermissionPrompt
import com.android.messaging.ui.BugleActivityContent
import com.android.messaging.ui.conversation.entry.ConversationEntryScreenModel
import com.android.messaging.ui.core.AppTheme
import com.android.messaging.ui.license.navigation.LicenseNavKey
import io.mockk.mockk
import kotlinx.coroutines.flow.emptyFlow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class DeviceOwnerSmsBlockWiringTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val message = targetContext.getString(R.string.requires_sms_permissions_message)

    @Test
    fun appNavGraph_blocksTheAppWhileSmsIsDisallowed() {
        composeTestRule.setContent {
            AppTheme {
                AppNavGraph(
                    startDestinations = listOf(LicenseNavKey),
                    isLaunchedFromBubble = false,
                    additionalSceneStrategies = emptyList(),
                    showsTwoPanes = false,
                    launchDestinations = emptyFlow(),
                    shouldShowOnboarding = { false },
                    selfPhoneNumberPermissionPrompt = NoSelfPhoneNumberPermissionPrompt,
                    onAppResumed = {},
                    onFinish = {},
                    conversationEntryModel = mockk<ConversationEntryScreenModel>(relaxed = true),
                    deviceOwnerSmsBlockModel = smsDisallowedModel(),
                )
            }
        }

        composeTestRule.onNodeWithText(message).assertIsDisplayed()
    }

    @Test
    fun bugleActivityContent_blocksTheAppWhileSmsIsDisallowed() {
        composeTestRule.setContent {
            AppTheme {
                BugleActivityContent(deviceOwnerSmsBlockModel = smsDisallowedModel()) {
                    Text(text = ACTIVITY_CONTENT)
                }
            }
        }

        composeTestRule.onNodeWithText(ACTIVITY_CONTENT).assertExists()
        composeTestRule.onNodeWithText(message).assertIsDisplayed()
    }

    private fun smsDisallowedModel(): DeviceOwnerSmsBlockModel {
        return DeviceOwnerSmsBlockViewModel(
            smsRestrictionChecker = object : SmsRestrictionChecker {
                override fun isSmsDisallowed(): Boolean = true
            },
        )
    }

    private object NoSelfPhoneNumberPermissionPrompt : SelfPhoneNumberPermissionPrompt {
        override fun consume(): Boolean = false

        override fun onGranted() = Unit
    }

    private companion object {
        const val ACTIVITY_CONTENT = "Activity content"
    }
}
