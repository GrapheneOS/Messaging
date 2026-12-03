package com.android.messaging.ui.conversationlist.chats

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.android.common.test.helpers.targetContext
import com.android.messaging.FactoryTestAccess
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.ui.conversationlist.chats.model.ConversationListAction as Action
import com.android.messaging.ui.conversationlist.common.support.CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG
import com.android.messaging.ui.conversationlist.common.support.conversationListItemTestTag
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchConversationUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchMessageUiModel
import com.android.messaging.ui.core.AppTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationListSearchContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val emittedActions = mutableListOf<Action>()

    @Before
    fun setUp() {
        installTestFactory(context = targetContext)
    }

    @After
    fun tearDown() {
        FactoryTestAccess.reset()
    }

    @Test
    fun results_showTheConversationsUnderTheirHeading() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(
                    searchConversation(
                        titleMatchRanges = persistentListOf(0..1),
                        isArchived = true,
                    ),
                ),
            ),
        )

        composeTestRule.onNodeWithTag(CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG).assertIsDisplayed()
        composeTestRule
            .onNodeWithText(string(R.string.conversation_list_search_conversations_header))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithTag(conversationListItemTestTag(CONVERSATION_ID))
            .assertIsDisplayed()
    }

    @Test
    fun result_clicked_opensItsConversation() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(searchConversation()),
            ),
        )

        composeTestRule.onNodeWithTag(conversationListItemTestTag(CONVERSATION_ID)).performClick()

        assertEquals(listOf(Action.SearchConversationClicked(CONVERSATION_ID)), emittedActions)
    }

    @Test
    fun result_clicked_hidesTheKeyboard() {
        var hideCount = 0
        val keyboardController = object : SoftwareKeyboardController {
            override fun show() {}

            override fun hide() {
                hideCount++
            }
        }
        composeTestRule.setContent {
            CompositionLocalProvider(LocalSoftwareKeyboardController provides keyboardController) {
                AppTheme {
                    ConversationListSearchContent(
                        content = ConversationListSearchContentUiState.Results(
                            conversations = persistentListOf(searchConversation()),
                        ),
                        scaffoldContentPadding = PaddingValues(),
                        onAction = { action -> emittedActions += action },
                    )
                }
            }
        }

        composeTestRule.onNodeWithTag(conversationListItemTestTag(CONVERSATION_ID)).performClick()

        assertEquals(1, hideCount)
        assertEquals(listOf(Action.SearchConversationClicked(CONVERSATION_ID)), emittedActions)
    }

    @Test
    fun result_offersNoLongPress() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(searchConversation()),
            ),
        )

        rowClickTarget(CONVERSATION_ID)
            .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnLongClick))
    }

    @Test
    fun result_archived_isDescribedAsArchived() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(
                    searchConversation(isArchived = true),
                    searchConversation(conversationId = OTHER_CONVERSATION_ID),
                ),
            ),
        )

        val archived = string(R.string.conversation_list_status_archived)
        rowClickTarget(CONVERSATION_ID).assert(isDescribedAs(archived))
        rowClickTarget(OTHER_CONVERSATION_ID).assert(!isDescribedAs(archived))
    }

    @Test
    fun messageResults_showUnderTheirHeadingInTheirConversationsRows() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(),
                messages = persistentListOf(groupMessage()),
            ),
        )

        composeTestRule
            .onNodeWithText(string(R.string.conversation_list_search_messages_header))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithText(string(R.string.conversation_list_search_conversations_header))
            .assertDoesNotExist()
        composeTestRule
            .onNode(hasContentDescription(value = MESSAGE_TEXT, substring = true))
            .assertIsDisplayed()
    }

    @Test
    fun messageResult_clicked_opensItsConversationAtTheMessage() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(),
                messages = persistentListOf(groupMessage()),
            ),
        )

        composeTestRule.onNodeWithTag(conversationListItemTestTag(CONVERSATION_ID)).performClick()

        assertEquals(
            listOf(
                Action.SearchMessageClicked(
                    conversationId = CONVERSATION_ID,
                    messageId = MESSAGE_ID,
                ),
            ),
            emittedActions,
        )
    }

    @Test
    fun messageResult_archived_isDescribedAsArchivedWithoutALongPress() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(),
                messages = persistentListOf(groupMessage(isArchived = true)),
            ),
        )

        rowClickTarget(CONVERSATION_ID)
            .assert(isDescribedAs(string(R.string.conversation_list_status_archived)))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnLongClick))
    }

    @Test
    fun noResults_saysSo() {
        setContent(content = ConversationListSearchContentUiState.NoResults)

        composeTestRule
            .onNodeWithText(string(R.string.conversation_list_search_no_results))
            .assertIsDisplayed()
    }

    @Test
    fun idle_showsNothing() {
        setContent(content = ConversationListSearchContentUiState.Idle)

        composeTestRule
            .onNodeWithTag(CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG)
            .assertDoesNotExist()
        composeTestRule
            .onNodeWithText(string(R.string.conversation_list_search_no_results))
            .assertDoesNotExist()
    }

    private fun setContent(content: ConversationListSearchContentUiState) {
        composeTestRule.setContent {
            AppTheme {
                ConversationListSearchContent(
                    content = content,
                    scaffoldContentPadding = PaddingValues(),
                    onAction = { action -> emittedActions += action },
                )
            }
        }
    }

    private fun searchConversation(
        conversationId: ConversationId = CONVERSATION_ID,
        titleMatchRanges: ImmutableList<IntRange> = persistentListOf(),
        isArchived: Boolean = false,
    ): ConversationListSearchConversationUiModel {
        return ConversationListSearchConversationUiModel(
            item = previewConversationListItem(
                conversationId = conversationId,
                title = TITLE,
                snippetText = null,
            ),
            titleMatchRanges = titleMatchRanges,
            isArchived = isArchived,
        )
    }

    private fun groupMessage(isArchived: Boolean = false): ConversationListSearchMessageUiModel {
        return ConversationListSearchMessageUiModel(
            messageId = MESSAGE_ID,
            item = previewConversationListItem(
                conversationId = CONVERSATION_ID,
                title = TITLE,
                snippetText = MESSAGE_TEXT,
                senderName = SENDER_NAME,
                isGroup = true,
            ),
            snippetMatchRanges = persistentListOf(0..4),
            isArchived = isArchived,
        )
    }

    private fun rowClickTarget(conversationId: ConversationId): SemanticsNodeInteraction {
        return composeTestRule.onNode(
            hasParent(hasTestTag(conversationListItemTestTag(conversationId))) and hasClickAction(),
        )
    }

    private fun isDescribedAs(text: String): SemanticsMatcher {
        return SemanticsMatcher(description = "described as $text") { node ->
            node.config
                .getOrElse(SemanticsProperties.ContentDescription) { emptyList() }
                .any { description -> text in description }
        }
    }

    private fun string(resId: Int): String {
        return targetContext.getString(resId)
    }

    private companion object {
        private const val TITLE = "Anna"
        private const val SENDER_NAME = "Bob"
        private const val MESSAGE_TEXT = "Lunch at noon"
        private val CONVERSATION_ID = ConversationId("1")
        private val OTHER_CONVERSATION_ID = ConversationId("2")
        private val MESSAGE_ID = MessageId("10")
    }
}
