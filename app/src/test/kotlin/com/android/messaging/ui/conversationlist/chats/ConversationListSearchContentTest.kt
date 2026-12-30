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
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.android.common.test.helpers.targetContext
import com.android.messaging.FactoryTestAccess
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.ui.conversationlist.chats.model.ConversationListAction as Action
import com.android.messaging.ui.conversationlist.common.support.CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG
import com.android.messaging.ui.conversationlist.common.support.conversationListItemTestTag
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchConversationUiModel
import com.android.messaging.ui.core.AppTheme
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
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
    private val resolveQuickActions =
        mockk<(ConversationListItemUiModel) -> ConversationListQuickActionsUiModel>()

    @Before
    fun setUp() {
        installTestFactory(context = targetContext)
        every { resolveQuickActions(any()) } returns
            ConversationListQuickActionsUiModel(subtitle = SUBTITLE, canCall = true)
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
                        resolveQuickActions = resolveQuickActions,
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
    fun result_avatarTapped_asksForItsQuickActionsOnlyThenAndShowsThem() {
        val tappedConversation = searchConversation()
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(
                    tappedConversation,
                    searchConversation(conversationId = OTHER_CONVERSATION_ID),
                ),
            ),
        )
        composeTestRule.waitForIdle()
        verify(exactly = 0) { resolveQuickActions(any()) }

        tapAvatar(CONVERSATION_ID)

        composeTestRule.onNodeWithText(SUBTITLE).assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(string(R.string.action_call))
            .assertIsDisplayed()
        verify(exactly = 1) { resolveQuickActions(any()) }
        verify(exactly = 1) { resolveQuickActions(tappedConversation.item) }
    }

    @Test
    fun result_callTapped_callsItsNumber() {
        val conversation = searchConversation()
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(conversation),
            ),
        )

        tapAvatar(CONVERSATION_ID)
        composeTestRule.onNodeWithContentDescription(string(R.string.action_call)).performClick()

        val destination = conversation.item.avatar.normalizedDestination!!
        assertEquals(listOf(Action.AvatarCallClicked(destination)), emittedActions)
    }

    @Test
    fun result_thatCannotBeCalled_offersNoCall() {
        every { resolveQuickActions(any()) } returns
            ConversationListQuickActionsUiModel(subtitle = null, canCall = false)
        setContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = persistentListOf(searchConversation()),
            ),
        )

        tapAvatar(CONVERSATION_ID)

        composeTestRule
            .onNodeWithContentDescription(string(R.string.action_send_message))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(string(R.string.action_call))
            .assertDoesNotExist()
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
                    resolveQuickActions = resolveQuickActions,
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

    private fun tapAvatar(conversationId: ConversationId) {
        val avatarDescription = targetContext.getString(
            R.string.conversation_list_show_conversation_actions,
            TITLE,
        )

        composeTestRule
            .onNode(
                hasContentDescription(avatarDescription) and
                    hasAnyAncestor(hasTestTag(conversationListItemTestTag(conversationId))),
            )
            .performClick()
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
        private const val SUBTITLE = "+1 555-0123"
        private val CONVERSATION_ID = ConversationId("1")
        private val OTHER_CONVERSATION_ID = ConversationId("2")
    }
}
