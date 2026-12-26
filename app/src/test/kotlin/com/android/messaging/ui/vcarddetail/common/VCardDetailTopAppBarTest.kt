package com.android.messaging.ui.vcarddetail.common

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
internal class VCardDetailTopAppBarTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun title_usesTheDefaultTopAppBarTitleFont() {
        lateinit var defaultTitleStyle: TextStyle

        composeTestRule.setContent {
            AppTheme {
                defaultTitleStyle = MaterialTheme.typography.titleLarge

                VCardDetailTopAppBar(
                    onNavigateBack = {},
                    canAddToContacts = true,
                    onAddToContactsClick = {},
                )
            }
        }

        val titleStyle = composeTestRule.textStyleOf(
            text = targetContext.getString(R.string.vcard_detail_activity_title),
        )

        assertEquals(defaultTitleStyle.fontSize, titleStyle.fontSize)
        assertEquals(defaultTitleStyle.fontWeight, titleStyle.fontWeight)
    }
}
