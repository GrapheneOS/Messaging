package com.android.messaging.ui.conversationlist.common.item

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.font.FontStyle
import com.android.common.test.helpers.targetContext
import com.android.messaging.FactoryTestAccess
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.core.AppTheme
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationListItemRowSubjectTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setUp() {
        installTestFactory(context = targetContext)
    }

    @After
    fun tearDown() {
        FactoryTestAccess.reset()
    }

    @Test
    fun draftWithOnlyASubject_showsTheSubjectInItalics() {
        setContent(isDraft = true)

        assertEquals(FontStyle.Italic, fontStyleOf(text = SUBJECT))
    }

    @Test
    fun sentMessageWithASubject_showsTheSubjectUpright() {
        setContent(isDraft = false)

        assertNotEquals(FontStyle.Italic, fontStyleOf(text = SUBJECT))
    }

    private fun setContent(isDraft: Boolean) {
        composeTestRule.setContent {
            AppTheme {
                ConversationListItemRow(
                    item = previewConversationListItem(
                        conversationId = ConversationId("subject"),
                        title = "Bob",
                        snippetText = null,
                        status = when {
                            isDraft -> ConversationListMessageStatus.Draft
                            else -> ConversationListMessageStatus.Normal
                        },
                        subject = SUBJECT,
                        isOutgoing = true,
                        isDraft = isDraft,
                    ),
                    onClick = {},
                    onLongClick = null,
                )
            }
        }
    }

    private fun fontStyleOf(text: String): FontStyle? {
        val layoutResults = mutableListOf<TextLayoutResult>()

        composeTestRule
            .onNodeWithText(text = text, useUnmergedTree = true)
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { getLayoutResult ->
                getLayoutResult(layoutResults)
            }

        return layoutResults.single().layoutInput.style.fontStyle
    }

    private companion object {
        const val SUBJECT = "Meeting agenda"
    }
}
