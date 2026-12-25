package com.android.messaging.ui.conversationlist.common.list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import com.android.common.test.helpers.targetContext
import com.android.messaging.FactoryTestAccess
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.ui.conversationlist.common.item.ConversationSwipeKind
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.core.AppTheme
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentSetOf
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationListItemsQuickActionsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val resolvedItems = mutableListOf<ConversationListItemUiModel>()

    @Before
    fun setUp() {
        installTestFactory(context = targetContext)
    }

    @After
    fun tearDown() {
        FactoryTestAccess.reset()
    }

    @Test
    fun avatarTap_showsTheQuickActionsOfTheTappedConversation() {
        val tappedItem = item(title = "Bob")
        setListContent(item(title = "Alice"), tappedItem)

        composeTestRule
            .onNodeWithContentDescription(
                targetContext.getString(
                    R.string.conversation_list_show_conversation_actions,
                    tappedItem.title,
                ),
            )
            .performClick()

        composeTestRule.onNodeWithText(SUBTITLE).assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(targetContext.getString(R.string.action_call))
            .assertIsDisplayed()
        assertEquals(listOf(tappedItem), resolvedItems)
    }

    private fun setListContent(vararg items: ConversationListItemUiModel) {
        composeTestRule.setContent {
            AppTheme {
                ConversationListItems(
                    items = persistentListOf(*items),
                    restoredConversationIds = persistentSetOf(),
                    listState = rememberLazyListState(),
                    isSelectionMode = false,
                    scaffoldContentPadding = PaddingValues(),
                    fabBottomReserve = 0.dp,
                    pinAnimationController = null,
                    swipeSpec = ConversationListSwipeSpec(
                        startToEnd = ConversationSwipeKind.ToggleRead,
                        endToStart = ConversationSwipeKind.Archive,
                    ),
                    resolveQuickActions = { item ->
                        resolvedItems += item
                        ConversationListQuickActionsUiModel(subtitle = SUBTITLE, canCall = true)
                    },
                    onItemEvent = {},
                )
            }
        }
    }

    private fun item(title: String): ConversationListItemUiModel {
        return previewConversationListItem(
            conversationId = ConversationId(title),
            title = title,
            snippetText = title,
        )
    }

    private companion object {
        private const val SUBTITLE = "+1 555 0100"
    }
}
