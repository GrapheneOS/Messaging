package com.android.messaging.ui.conversationlist.common.item

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.filterToOne
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onChildren
import androidx.compose.ui.test.onNodeWithTag
import com.android.common.test.helpers.targetContext
import com.android.messaging.FactoryTestAccess
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.ui.conversationlist.common.support.conversationListItemTestTag
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.core.AppTheme
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationListItemRowContentDescriptionTest {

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
    fun draftWithOnlyASubject_readsTheSubject() {
        val description = rowContentDescription(
            item = previewConversationListItem(
                conversationId = ROW_ID,
                title = "Maria Tamm",
                snippetText = null,
                subject = "Meeting agenda",
                status = ConversationListMessageStatus.Draft,
                isDraft = true,
            ),
        )

        assertStartsWith(
            expectedPrefix = "Unsent message to Maria Tamm: Meeting agenda. Time:",
            actual = description,
        )
    }

    @Test
    fun receivedMessageWithASubject_readsTheSubjectThenTheText() {
        val description = rowContentDescription(
            item = previewConversationListItem(
                conversationId = ROW_ID,
                title = "Maria Tamm",
                snippetText = "Check out the details below",
                senderName = "Maria Tamm",
                subject = "Meeting agenda",
            ),
        )

        assertStartsWith(
            expectedPrefix = "Message from Maria Tamm: Meeting agenda. " +
                "Check out the details below. Time:",
            actual = description,
        )
    }

    @Test
    fun messageWithoutASubject_readsOnlyTheText() {
        val description = rowContentDescription(
            item = previewConversationListItem(
                conversationId = ROW_ID,
                title = "Maria Tamm",
                snippetText = "Check out the details below",
                senderName = "Maria Tamm",
            ),
        )

        assertStartsWith(
            expectedPrefix = "Message from Maria Tamm: Check out the details below. Time:",
            actual = description,
        )
    }

    private fun rowContentDescription(item: ConversationListItemUiModel): String {
        composeTestRule.setContent {
            AppTheme {
                ConversationListItemRow(
                    item = item,
                    onClick = {},
                    onLongClick = {},
                )
            }
        }

        return composeTestRule
            .onNodeWithTag(conversationListItemTestTag(ROW_ID))
            .onChildren()
            .filterToOne(SemanticsMatcher.keyIsDefined(SemanticsProperties.ContentDescription))
            .fetchSemanticsNode()
            .config[SemanticsProperties.ContentDescription]
            .joinToString()
    }

    private fun assertStartsWith(expectedPrefix: String, actual: String) {
        assertTrue(
            "Expected <$actual> to start with <$expectedPrefix>",
            actual.startsWith(expectedPrefix),
        )
    }

    private companion object {
        val ROW_ID = ConversationId("row")
    }
}
