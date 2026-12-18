package com.android.messaging.ui.conversationlist.chats

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.unit.isSpecified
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
import kotlinx.collections.immutable.toImmutableList
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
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
    private val content = mutableStateOf<ConversationListSearchContentUiState>(
        ConversationListSearchContentUiState.Idle,
    )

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
                query = QUERY,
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
                query = QUERY,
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
                            query = QUERY,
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
                query = QUERY,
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
                query = QUERY,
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
                query = QUERY,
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
    fun messageResult_inAGroup_highlightsTheMatchAfterTheSendersName() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                query = QUERY,
                conversations = persistentListOf(),
                messages = persistentListOf(groupMessage()),
            ),
        )

        val snippet = composeTestRule
            .onNodeWithText("$SENDER_NAME: $MESSAGE_TEXT", useUnmergedTree = true)
            .fetchSemanticsNode()
            .config[SemanticsProperties.Text]
            .single()

        assertEquals(
            listOf(QUERY),
            snippet.spanStyles.map { span ->
                snippet.text.substring(span.start, span.end).lowercase()
            },
        )
    }

    @Test
    fun messageResult_clicked_opensItsConversationAtTheMessage() {
        setContent(
            content = ConversationListSearchContentUiState.Results(
                query = QUERY,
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
                query = QUERY,
                conversations = persistentListOf(),
                messages = persistentListOf(groupMessage(isArchived = true)),
            ),
        )

        rowClickTarget(CONVERSATION_ID)
            .assert(isDescribedAs(string(R.string.conversation_list_status_archived)))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnLongClick))
    }

    @Test
    fun results_atTheTop_conversationsFoundAboveTheMessages_showFromTheTop() {
        setContent(content = manyMessageResults(query = QUERY, hasConversation = false))

        showContent(content = manyMessageResults(query = QUERY, hasConversation = true))

        assertIsFullyInList(composeTestRule.onNodeWithText(conversationsHeader()))
    }

    @Test
    fun results_scrolledDown_newQuery_showFromTheTop() {
        setContent(content = manyMessageResults(query = QUERY, hasConversation = true))
        scrollResultsTo(index = SCROLLED_TO_INDEX)

        showContent(content = manyMessageResults(query = LONGER_QUERY, hasConversation = true))

        assertIsFullyInList(composeTestRule.onNodeWithText(conversationsHeader()))
    }

    @Test
    fun results_scrolledDown_sameQueryChanges_staysOnTheSameMessages() {
        setContent(content = manyMessageResults(query = QUERY, hasConversation = true))
        scrollResultsTo(index = SCROLLED_TO_INDEX)
        val firstShownMessage = composeTestRule
            .onNodeWithTag(conversationListItemTestTag(messageConversationId(FIRST_SHOWN_MESSAGE)))

        showContent(
            content = manyMessageResults(
                query = QUERY,
                hasConversation = true,
                messageIndices = listOf(MESSAGE_COUNT) + (0 until MESSAGE_COUNT),
            ),
        )

        assertIsFullyInList(firstShownMessage)
        composeTestRule.onNodeWithText(conversationsHeader()).assertDoesNotExist()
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
        this.content.value = content
        composeTestRule.setContent {
            AppTheme {
                ConversationListSearchContent(
                    content = this.content.value,
                    scaffoldContentPadding = PaddingValues(),
                    onAction = { action -> emittedActions += action },
                )
            }
        }
    }

    private fun showContent(content: ConversationListSearchContentUiState) {
        composeTestRule.runOnIdle {
            this.content.value = content
        }
        composeTestRule.waitForIdle()
    }

    private fun scrollResultsTo(index: Int) {
        composeTestRule.onNode(hasScrollToIndexAction()).performScrollToIndex(index = index)
        composeTestRule.waitForIdle()
    }

    private fun assertIsFullyInList(node: SemanticsNodeInteraction) {
        val listBounds = composeTestRule
            .onNodeWithTag(CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG)
            .getUnclippedBoundsInRoot()
        val nodeBounds = node.getUnclippedBoundsInRoot()

        assertTrue(nodeBounds.top.isSpecified && nodeBounds.bottom.isSpecified)
        assertTrue(nodeBounds.top >= listBounds.top && nodeBounds.bottom <= listBounds.bottom)
    }

    private fun manyMessageResults(
        query: String,
        hasConversation: Boolean,
        messageIndices: List<Int> = (0 until MESSAGE_COUNT).toList(),
    ): ConversationListSearchContentUiState.Results {
        return ConversationListSearchContentUiState.Results(
            query = query,
            conversations = when {
                hasConversation -> persistentListOf(searchConversation())
                else -> persistentListOf()
            },
            messages = messageIndices
                .map { index ->
                    ConversationListSearchMessageUiModel(
                        messageId = MessageId("message$index"),
                        item = previewConversationListItem(
                            conversationId = messageConversationId(index = index),
                            title = "Conversation $index",
                            snippetText = "$MESSAGE_TEXT $index",
                        ),
                        snippetMatchRanges = persistentListOf(0..4),
                        isArchived = false,
                    )
                }
                .toImmutableList(),
        )
    }

    private fun messageConversationId(index: Int): ConversationId {
        return ConversationId("${MESSAGE_CONVERSATION_ID_BASE + index}")
    }

    private fun conversationsHeader(): String {
        return string(R.string.conversation_list_search_conversations_header)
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
        private const val QUERY = "lunch"
        private const val LONGER_QUERY = "lunch at"
        private const val MESSAGE_COUNT = 30
        private const val MESSAGE_CONVERSATION_ID_BASE = 100
        private const val SCROLLED_TO_INDEX = 15
        private const val ROWS_ABOVE_THE_MESSAGES = 3
        private const val FIRST_SHOWN_MESSAGE = SCROLLED_TO_INDEX - ROWS_ABOVE_THE_MESSAGES
        private val CONVERSATION_ID = ConversationId("1")
        private val OTHER_CONVERSATION_ID = ConversationId("2")
        private val MESSAGE_ID = MessageId("10")
    }
}
