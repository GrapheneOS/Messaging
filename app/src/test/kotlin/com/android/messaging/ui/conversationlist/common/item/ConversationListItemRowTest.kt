package com.android.messaging.ui.conversationlist.common.item

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import com.android.common.test.helpers.targetContext
import com.android.messaging.FactoryTestAccess
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.testutil.installTestFactory
import com.android.messaging.ui.common.components.LocalIsListDetailPane
import com.android.messaging.ui.conversationlist.common.support.conversationListItemTestTag
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.core.AppTheme
import com.android.messaging.util.Dates
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify
import kotlinx.collections.immutable.persistentListOf
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
internal class ConversationListItemRowTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setUp() {
        installTestFactory(context = targetContext)
    }

    @After
    fun tearDown() {
        unmockkStatic(Dates::class)
        FactoryTestAccess.reset()
    }

    @Test
    fun openedRow_inListDetailPane_standsOutFromPaneAndOtherRows() {
        val colorScheme = setRow(
            item = rowItem().copy(isOpened = true),
            isListDetailPane = true,
        )

        val rowColor = rowContainerColor()
        assertColorEquals(expected = colorScheme.secondaryContainer, actual = rowColor)
        assertNotEquals(colorScheme.surfaceContainerLow.toArgb(), rowColor.toArgb())
        assertNotEquals(colorScheme.background.toArgb(), rowColor.toArgb())
    }

    @Test
    @Config(qualifiers = "night")
    fun openedRow_inListDetailPaneDarkTheme_standsOutFromPaneAndOtherRows() {
        val colorScheme = setRow(
            item = rowItem().copy(isOpened = true),
            isListDetailPane = true,
        )

        val rowColor = rowContainerColor()
        assertColorEquals(expected = colorScheme.secondaryContainer, actual = rowColor)
        assertNotEquals(colorScheme.surfaceContainerLow.toArgb(), rowColor.toArgb())
        assertNotEquals(colorScheme.background.toArgb(), rowColor.toArgb())
    }

    @Test
    fun selectedRow_inListDetailPane_usesHighlightColor() {
        val colorScheme = setRow(
            item = rowItem(isSelected = true),
            isListDetailPane = true,
        )

        assertColorEquals(expected = colorScheme.secondaryContainer, actual = rowContainerColor())
    }

    @Test
    fun plainRow_inListDetailPane_usesBackground() {
        val colorScheme = setRow(
            item = rowItem(),
            isListDetailPane = true,
        )

        assertColorEquals(expected = colorScheme.background, actual = rowContainerColor())
    }

    @Test
    fun selectedRow_inSinglePane_keepsSurfaceContainerLow() {
        val colorScheme = setRow(
            item = rowItem(isSelected = true),
            isListDetailPane = false,
        )

        assertColorEquals(expected = colorScheme.surfaceContainerLow, actual = rowContainerColor())
    }

    @Test
    fun avatarTap_asksForQuickActionsOnlyThenAndShowsThem() {
        val resolveQuickActions = mockk<() -> ConversationListQuickActionsUiModel>()
        every { resolveQuickActions() } returns quickActions()

        composeTestRule.setContent {
            AppTheme {
                ConversationListItemRow(
                    item = rowItem(),
                    onClick = {},
                    onLongClick = {},
                    onAvatarCallClick = {},
                    resolveQuickActions = resolveQuickActions,
                )
            }
        }
        composeTestRule.waitForIdle()
        verify(exactly = 0) { resolveQuickActions() }

        composeTestRule
            .onNodeWithContentDescription(
                targetContext.getString(
                    R.string.conversation_list_show_conversation_actions,
                    TITLE,
                ),
            )
            .performClick()

        composeTestRule.onNodeWithText(SUBTITLE).assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(targetContext.getString(R.string.action_call))
            .assertIsDisplayed()
        verify(exactly = 1) { resolveQuickActions() }
    }

    @Test
    fun sendingEnds_updatesHowLongAgoTheMessageWasWritten() {
        var item by mutableStateOf(rowItem().copy(status = ConversationListMessageStatus.Sending))
        mockkStatic(Dates::class)
        stubConversationTime(time = "Just now")

        composeTestRule.setContent {
            AppTheme {
                ConversationListItemRow(
                    item = item,
                    onClick = {},
                    onLongClick = {},
                    resolveQuickActions = ::quickActions,
                )
            }
        }
        composeTestRule.waitForIdle()

        stubConversationTime(time = "5 mins")
        item = item.copy(status = ConversationListMessageStatus.Normal)

        composeTestRule
            .onNodeWithContentDescription(label = "5 mins", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun searchQueryChanges_highlightFollowsItInTheSameRow() {
        var titleMatchRanges by mutableStateOf(persistentListOf(0..0))

        composeTestRule.setContent {
            AppTheme {
                ConversationListItemRow(
                    item = rowItem(),
                    onClick = {},
                    onLongClick = null,
                    resolveQuickActions = ::quickActions,
                    titleMatchRanges = titleMatchRanges,
                )
            }
        }
        assertEquals(listOf(0..0), highlightedTitleRanges())

        titleMatchRanges = persistentListOf(0..2, 4..5)
        assertEquals(listOf(0..2, 4..5), highlightedTitleRanges())

        titleMatchRanges = persistentListOf()
        assertEquals(emptyList<IntRange>(), highlightedTitleRanges())
    }

    @Test
    fun archivedSearchResult_isDescribedWithItsTimeAndAsArchived() {
        val item = rowItem().copy(timestampMillis = System.currentTimeMillis())
        mockkStatic(Dates::class)
        every { Dates.getConversationTimeString(any()) } returns "Mon"
        every { Dates.getConversationContentDescriptionTimeString(any()) } returns "Monday"
        val messageDescription = targetContext.getString(
            R.string.one_on_one_incoming_successful_message_prefix,
            TITLE,
            SNIPPET,
            "Monday",
            TITLE,
        )
        val badgeDescription = targetContext.getString(R.string.conversation_list_status_archived)

        composeTestRule.setContent {
            AppTheme {
                ConversationListItemRow(
                    item = item,
                    onClick = {},
                    onLongClick = null,
                    resolveQuickActions = ::quickActions,
                    isArchivedBadgeVisible = true,
                )
            }
        }

        composeTestRule
            .onNodeWithContentDescription("$messageDescription $badgeDescription.")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(text = "Mon", useUnmergedTree = true).assertIsDisplayed()
    }

    private fun highlightedTitleRanges(): List<IntRange> {
        val title = composeTestRule
            .onNodeWithText(text = TITLE, useUnmergedTree = true)
            .fetchSemanticsNode()
            .config[SemanticsProperties.Text]
            .single()

        return title.spanStyles.map { style -> style.start until style.end }
    }

    private fun stubConversationTime(time: String) {
        every { Dates.getConversationTimeString(any()) } returns time
        every { Dates.getConversationContentDescriptionTimeString(any()) } returns time
    }

    private fun setRow(
        item: ConversationListItemUiModel,
        isListDetailPane: Boolean,
    ): ColorScheme {
        lateinit var colorScheme: ColorScheme

        composeTestRule.setContent {
            AppTheme {
                colorScheme = MaterialTheme.colorScheme

                CompositionLocalProvider(LocalIsListDetailPane provides isListDetailPane) {
                    ConversationListItemRow(
                        item = item,
                        onClick = {},
                        onLongClick = {},
                        resolveQuickActions = ::quickActions,
                    )
                }
            }
        }
        composeTestRule.waitForIdle()

        return colorScheme
    }

    // Samples the row's trailing padding at mid-height, where only the container is drawn.
    private fun rowContainerColor(): Color {
        val image = composeTestRule
            .onNodeWithTag(conversationListItemTestTag(ROW_ID))
            .captureToImage()
        val inset = with(composeTestRule.density) { CONTAINER_SAMPLE_INSET.roundToPx() }

        return image.toPixelMap()[image.width - inset, image.height / 2]
    }

    private fun assertColorEquals(expected: Color, actual: Color) {
        assertEquals(expected.toArgb(), actual.toArgb())
    }

    private fun quickActions(): ConversationListQuickActionsUiModel {
        return ConversationListQuickActionsUiModel(subtitle = SUBTITLE, canCall = true)
    }

    private fun rowItem(isSelected: Boolean = false): ConversationListItemUiModel {
        return previewConversationListItem(
            conversationId = ROW_ID,
            title = TITLE,
            snippetText = SNIPPET,
            isSelected = isSelected,
        )
    }

    private companion object {
        private val ROW_ID = ConversationId("row")
        private const val TITLE = "Ada Lovelace"
        private const val SNIPPET = "Sounds good, thanks!"
        private const val SUBTITLE = "+1 555-0123"
        private val CONTAINER_SAMPLE_INSET = 4.dp
    }
}
