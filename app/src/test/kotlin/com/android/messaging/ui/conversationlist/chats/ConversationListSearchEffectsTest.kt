package com.android.messaging.ui.conversationlist.chats

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.android.messaging.ui.conversationlist.chats.model.ConversationListAction as Action
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class ConversationListSearchEffectsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val emittedActions = mutableListOf<Action>()

    @Test
    fun queryTyped_isSentAsItChanges() {
        val searchState = setContent()

        composeTestRule.runOnIdle {
            searchState.setTextAndPlaceCursorAtEnd(QUERY)
        }
        composeTestRule.waitForIdle()

        assertEquals(
            listOf(Action.SearchQueryChanged(""), Action.SearchQueryChanged(QUERY)),
            emittedActions,
        )
    }

    @Test
    fun recreated_sendsTheRestoredQueryAgain() {
        val restorationTester = StateRestorationTester(composeTestRule)
        lateinit var searchState: TextFieldState
        restorationTester.setContent {
            searchState = rememberTextFieldState()

            ConversationListSearchEffects(
                searchState = searchState,
                isBackHandlerEnabled = false,
                onAction = { action -> emittedActions += action },
            )
        }
        composeTestRule.runOnIdle {
            searchState.setTextAndPlaceCursorAtEnd(QUERY)
        }
        composeTestRule.waitForIdle()
        emittedActions.clear()

        restorationTester.emulateSavedInstanceStateRestore()
        composeTestRule.waitForIdle()

        assertEquals(listOf(Action.SearchQueryChanged(QUERY)), emittedActions)
    }

    private fun setContent(): TextFieldState {
        val searchState = TextFieldState()

        composeTestRule.setContent {
            ConversationListSearchEffects(
                searchState = searchState,
                isBackHandlerEnabled = false,
                onAction = { action -> emittedActions += action },
            )
        }

        return searchState
    }

    private companion object {
        private const val QUERY = "anna"
    }
}
