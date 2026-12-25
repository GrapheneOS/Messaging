package com.android.messaging.ui.conversationpicker

import androidx.annotation.StringRes
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.isNotDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.longClick
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeUp
import com.android.common.test.helpers.targetContext
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.testutil.conversationTarget
import com.android.messaging.ui.conversationpicker.model.ConversationPickerAction as Action
import com.android.messaging.ui.conversationpicker.model.ConversationPickerLabels
import com.android.messaging.ui.conversationpicker.model.ConversationPickerUiState as State
import com.android.messaging.ui.conversationpicker.model.DraftUiState
import com.android.messaging.ui.conversationpicker.model.RecentTargetsUiState
import com.android.messaging.ui.conversationpicker.model.SelectionUiState
import com.android.messaging.ui.conversationpicker.model.TargetUiState
import com.android.messaging.ui.conversationpicker.model.TargetsUiState
import com.android.messaging.ui.core.AppTheme
import com.android.messaging.ui.recipientselection.component.row.MOBILE_NORMALIZED_DESTINATION
import com.android.messaging.ui.recipientselection.component.row.contactItem
import com.android.messaging.ui.recipientselection.model.picker.RecipientPickerUiState
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify
import io.mockk.verifyOrder
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emptyFlow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w360dp-h640dp")
internal class ConversationPickerRecentTargetsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val uiState = MutableStateFlow(State())
    private val screenModel = mockk<ConversationPickerScreenModel>()

    @Before
    fun setUp() {
        every { screenModel.uiState } returns uiState
        every { screenModel.effects } returns emptyFlow()
        every { screenModel.onAction(action = any()) } just runs
    }

    @Test
    fun samePersonInChatsAndContacts_isShownEachTime() {
        setScreenContent(state = contactsState())

        setRecent(
            recent = RecentTargetsUiState(
                targets = persistentListOf(
                    target(index = 1, normalizedDestination = MOBILE_NORMALIZED_DESTINATION),
                    target(index = 2, normalizedDestination = MOBILE_NORMALIZED_DESTINATION),
                ),
            ),
        )

        chat(index = 1).assertIsDisplayed()
        chat(index = 2).assertIsDisplayed()
        composeTestRule.onNodeWithText("Contact 1").assertIsDisplayed()
    }

    @Test
    fun chatsBelowTheScreen_areNotComposed() {
        setScreenContent(state = contactsState())

        listOf(contactsState(), noPermissionState()).forEach { state ->
            setState { state }
            setRecent(recent = recent(chats = 1..50))

            chat(index = 1).assertIsDisplayed()
            chat(index = 50).assertDoesNotExist()
        }
    }

    @Test
    fun chatsArrivingAboveTheContacts_showFromTheHeaderOn() {
        assertArrivingChatsShowFromTheHeaderOn(state = contactsState())
    }

    @Test
    fun chatsArrivingWithoutContactsPermission_showFromTheHeaderOn() {
        assertArrivingChatsShowFromTheHeaderOn(state = noPermissionState())
    }

    @Test
    fun searchClosedAtTheTop_showsTheChatsAgain() {
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..5))

        setSearchActive(isSearchActive = true)
        chat(index = 1).assertDoesNotExist()
        setSearchActive(isSearchActive = false)

        assertStartsWithTheHeaderAnd(firstChat = 1)
    }

    @Test
    fun matchesOfASearch_takeTheirPlacesWithoutCrossingOtherChats() {
        setScreenContent(state = noPermissionState())
        setRecent(recent = recent(chats = 1..5))
        composeTestRule.mainClock.autoAdvance = false

        setRecent(recent = recent(chats = 4..5))
        composeTestRule.mainClock.advanceTimeBy(milliseconds = 48)
        val earlyBounds = chat(index = 4).getUnclippedBoundsInRoot()
        chat(index = 1).assertDoesNotExist()

        composeTestRule.mainClock.autoAdvance = true
        val finalBounds = chat(index = 4).getUnclippedBoundsInRoot()
        assertEquals(finalBounds, earlyBounds)
    }

    @Test
    fun showMoreAtTheTopEdge_isReplacedByTheAddedChats() {
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..5, canLoadMore = true))
        list().performScrollToIndex(index = FIRST_GROUP_INDEX + 1)
        val positionBefore = scrollPosition()

        setRecent(recent = recent(chats = 1..20, canCollapse = true))

        assertEquals(positionBefore, scrollPosition(), 0f)
        chat(index = 6).assertIsDisplayed()
    }

    @Test
    fun newMessageInTheTopmostVisibleChat_leavesTheListInPlace() {
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..20))
        scrollToChatTwelve()
        val positionBefore = scrollPosition()

        setRecent(recent = recentWithMessageIn(chat = 12))

        assertEquals(positionBefore, scrollPosition(), 0f)
        chat(index = 11).assertIsDisplayed()
        chat(index = 13).assertIsDisplayed()
        chat(index = 12).assertDoesNotExist()
    }

    @Test
    fun newMessageInAnotherChat_leavesTheVisibleChatsInPlace() {
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..20))
        scrollToChatTwelve()
        val boundsBefore = chat(index = 13).getUnclippedBoundsInRoot()

        // In the same group above the screen, in another group above it, below the screen.
        listOf(11, 2, 20).forEach { chat ->
            setRecent(recent = recentWithMessageIn(chat = chat))

            assertEquals("$chat", boundsBefore, chat(index = 13).getUnclippedBoundsInRoot())
        }
    }

    @Test
    fun newMessageDuringAFling_letsTheFlingGoOn() {
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..20))
        composeTestRule.mainClock.autoAdvance = false
        list().performTouchInput {
            swipeUp(startY = centerY, endY = centerY - 200f, durationMillis = 50)
        }
        advanceTime(frames = 2)

        setRecent(recent = recentWithMessageIn(chat = 20))
        advanceTime(frames = 2)
        val positionBefore = scrollPosition()
        advanceTime(frames = 2)

        assertTrue(scrollPosition() > positionBefore)
    }

    @Test
    fun contactsBelowTheChats_loadMoreOnlyNearTheirEnd() {
        setScreenContent(state = contactsState(canLoadMore = true))
        setRecent(recent = recent(chats = 1..20, canCollapse = true))
        val contactNearTheEnd = composeTestRule.onNodeWithText("Contact ${CONTACT_COUNT - 10}")
        var topIndex = FIRST_GROUP_INDEX + 20 / GROUP_SIZE + 1

        list().performScrollToIndex(index = topIndex)
        while (contactNearTheEnd.isNotDisplayed()) {
            verify(exactly = 0) { screenModel.onAction(action = Action.LoadMoreContacts) }
            topIndex += 1
            list().performScrollToIndex(index = topIndex)
        }

        composeTestRule.runOnIdle {
            verify(exactly = 1) { screenModel.onAction(action = Action.LoadMoreContacts) }
        }
    }

    @Test
    fun chat_opensOnTapAndIsSelectedOnLongPress() {
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..5))

        chat(index = 2).performClick()
        chat(index = 3).performTouchInput { longClick() }

        composeTestRule.runOnIdle {
            verify(exactly = 1) {
                screenModel.onAction(action = Action.TargetClicked(target = target(index = 2)))
                screenModel.onAction(action = Action.SelectionToggled(target = target(index = 3)))
            }
        }
    }

    @Test
    fun chatInSelectionMode_togglesOnTap() {
        val selectedTarget = target(index = 1)
        setScreenContent(state = contactsState())
        setRecent(recent = recent(chats = 1..5))
        setState {
            copy(
                targets = targets.copy(
                    selection = SelectionUiState(
                        selectedIds = persistentSetOf(selectedTarget.selectionId),
                        selectedTargets = persistentListOf(selectedTarget),
                    ),
                ),
            )
        }

        chat(index = 2).performClick()

        composeTestRule.runOnIdle {
            verify(exactly = 1) {
                screenModel.onAction(action = Action.SelectionToggled(target = target(index = 2)))
            }
        }
    }

    @Test
    fun chatWithoutMultiSelect_cannotBeLongPressed() {
        setScreenContent(state = contactsState(), allowMultiSelect = false)
        setRecent(recent = recent(chats = 1..5))

        chat(index = 1).assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnLongClick))
    }

    @Test
    fun toggle_asksForMoreOrFewerChats() {
        setScreenContent(state = contactsState())

        setRecent(recent = recent(chats = 1..5, canLoadMore = true))
        composeTestRule
            .onNodeWithText(text(id = R.string.share_recent_show_more_action))
            .performClick()
        setRecent(recent = recent(chats = 1..5, canCollapse = true))
        composeTestRule
            .onNodeWithText(text(id = R.string.share_recent_show_less_action))
            .performClick()

        composeTestRule.runOnIdle {
            verifyOrder {
                screenModel.onAction(action = Action.LoadMoreRecent)
                screenModel.onAction(action = Action.CollapseRecent)
            }
        }
    }

    private fun assertArrivingChatsShowFromTheHeaderOn(state: State) {
        setScreenContent(state = state)

        listOf(2..2, 1..5, 1..20).forEach { chats ->
            setRecent(recent = recent(chats = chats))

            assertStartsWithTheHeaderAnd(firstChat = chats.first)
        }
    }

    private fun assertStartsWithTheHeaderAnd(firstChat: Int) {
        assertEquals(0f, scrollPosition(), 0f)
        composeTestRule
            .onNodeWithText(text(id = R.string.share_recent_conversations_title))
            .assertIsDisplayed()
        chat(index = firstChat).assertIsDisplayed()
    }

    private fun setScreenContent(state: State, allowMultiSelect: Boolean = true) {
        uiState.value = state

        composeTestRule.setContent {
            AppTheme {
                ConversationPickerScreen(
                    screenModel = screenModel,
                    isInitialDraftLoading = false,
                    initialDraft = null,
                    effectHandler = mockk(relaxed = true),
                    onNavigateBack = {},
                    allowMultiSelect = allowMultiSelect,
                    labels = ConversationPickerLabels.Share,
                )
            }
        }
    }

    private fun setRecent(recent: RecentTargetsUiState) {
        setState {
            copy(targets = targets.copy(recent = recent))
        }
    }

    private fun setSearchActive(isSearchActive: Boolean) {
        setState {
            copy(targets = targets.copy(isSearchActive = isSearchActive))
        }
    }

    private fun setState(update: State.() -> State) {
        composeTestRule.runOnIdle {
            uiState.value = uiState.value.update()
        }
        composeTestRule.waitForIdle()
    }

    private fun contactsState(canLoadMore: Boolean = false): State {
        val contacts = List(size = CONTACT_COUNT) { index ->
            contactItem(id = index + 1L, displayName = "Contact ${index + 1}")
        }

        return pickerState(
            contacts = RecipientPickerUiState(
                items = contacts.toImmutableList(),
                canLoadMore = canLoadMore,
                isLoading = false,
            ),
        )
    }

    private fun noPermissionState(): State {
        return pickerState(
            contacts = RecipientPickerUiState(
                hasContactsPermission = false,
                isLoading = false,
            ),
        )
    }

    private fun pickerState(contacts: RecipientPickerUiState): State {
        return State(
            targets = TargetsUiState(isLoading = false),
            contacts = contacts,
            draft = DraftUiState(isLoading = false),
        )
    }

    private fun recent(
        chats: IntRange,
        canLoadMore: Boolean = false,
        canCollapse: Boolean = false,
    ): RecentTargetsUiState {
        return RecentTargetsUiState(
            targets = chats.map { index -> target(index = index) }.toImmutableList(),
            canLoadMore = canLoadMore,
            canCollapse = canCollapse,
        )
    }

    private fun recentWithMessageIn(chat: Int): RecentTargetsUiState {
        val chats = listOf(chat) + (1..20).minus(element = chat)

        return RecentTargetsUiState(
            targets = chats.map { index -> target(index = index) }.toImmutableList(),
        )
    }

    private fun advanceTime(frames: Int) {
        repeat(times = frames) {
            composeTestRule.mainClock.advanceTimeByFrame()
            composeTestRule.waitForIdle()
        }
    }

    private fun scrollToChatTwelve() {
        list().performScrollToIndex(index = FIRST_GROUP_INDEX + 2)
        val rowHeight = with(composeTestRule.density) {
            val top = chat(index = 11).getUnclippedBoundsInRoot().top
            (chat(index = 12).getUnclippedBoundsInRoot().top - top).toPx()
        }

        list().performSemanticsAction(SemanticsActions.ScrollBy) { scrollBy ->
            scrollBy(0f, rowHeight)
        }
        composeTestRule.waitForIdle()
    }

    private fun target(index: Int, normalizedDestination: String? = null): TargetUiState {
        return conversationTarget(
            conversationId = ConversationId("$index"),
            normalizedDestination = normalizedDestination,
        )
    }

    private fun chat(index: Int): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithText("Conversation $index")
    }

    private fun list(): SemanticsNodeInteraction {
        return composeTestRule.onNode(hasScrollToIndexAction())
    }

    private fun scrollPosition(): Float {
        val listNode = list().fetchSemanticsNode()

        return listNode.config[SemanticsProperties.VerticalScrollAxisRange].value()
    }

    private fun text(@StringRes id: Int): String {
        return targetContext.getString(id)
    }

    private companion object {
        // Below the header and the anchor, which takes up no space.
        private const val FIRST_GROUP_INDEX = 2
        private const val GROUP_SIZE = 5
        private const val CONTACT_COUNT = 30
    }
}
