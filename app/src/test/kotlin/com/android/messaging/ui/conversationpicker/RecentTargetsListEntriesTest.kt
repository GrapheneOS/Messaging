package com.android.messaging.ui.conversationpicker

import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.testutil.conversationTarget
import com.android.messaging.ui.conversationpicker.model.RecentTargetsListEntry
import com.android.messaging.ui.conversationpicker.model.RecentTargetsPlace
import com.android.messaging.ui.conversationpicker.model.RecentTargetsUiState
import com.android.messaging.ui.conversationpicker.model.TargetUiState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

internal class RecentTargetsListEntriesTest {

    private val firstTarget = conversationTarget(
        conversationId = ConversationId("1"),
        normalizedDestination = SHARED_DESTINATION,
    )
    private val secondTarget = conversationTarget(
        conversationId = ConversationId("2"),
        normalizedDestination = SHARED_DESTINATION,
    )

    @Test
    fun withoutRecents_onlyTheTopAnchorIsLeft() {
        val entries = recentTargetsListEntries(
            recent = RecentTargetsUiState(),
            hasContactsPermission = true,
        )

        assertEquals(listOf(RecentTargetsListEntry.TopAnchor), entries)
    }

    @Test
    fun allKindsOfEntries_areInTheOrderOfTheScreen() {
        val entries = recentTargetsListEntries(
            recent = RecentTargetsUiState(
                targets = persistentListOf(firstTarget, secondTarget),
                canLoadMore = true,
            ),
            hasContactsPermission = false,
        )

        assertEquals(
            listOf(
                RecentTargetsListEntry.TopAnchor,
                RecentTargetsListEntry.Header,
                RecentTargetsListEntry.Group(
                    targets = persistentListOf(firstTarget, secondTarget),
                    firstPosition = 0,
                    totalCount = 2,
                ),
                RecentTargetsListEntry.Toggle(canLoadMore = true),
                RecentTargetsListEntry.ContactsPermission,
            ),
            entries,
        )
    }

    @Test
    fun toggle_offersMoreWhileThereIsMoreAndLessAfterThat() {
        assertNull(toggle(canLoadMore = false, canCollapse = false))
        assertEquals(
            RecentTargetsListEntry.Toggle(canLoadMore = true),
            toggle(canLoadMore = true, canCollapse = false),
        )
        assertEquals(
            RecentTargetsListEntry.Toggle(canLoadMore = true),
            toggle(canLoadMore = true, canCollapse = true),
        )
        assertEquals(
            RecentTargetsListEntry.Toggle(canLoadMore = false),
            toggle(canLoadMore = false, canCollapse = true),
        )
    }

    @Test
    fun entries_haveDifferentKeys() {
        val entries = recentTargetsListEntries(
            recent = RecentTargetsUiState(
                targets = List(size = 12) { index ->
                    conversationTarget(conversationId = ConversationId("$index"))
                }.toImmutableList(),
                canLoadMore = true,
            ),
            hasContactsPermission = false,
        )

        val keys = entries.map { entry -> entry.key }

        assertEquals(keys.distinct(), keys)
    }

    @Test
    fun chats_areGroupedByFiveAndKeepTheirPositions() {
        val groups = entries(chats = (1..12).toList())
            .filterIsInstance<RecentTargetsListEntry.Group>()

        assertEquals(
            listOf((1..5).toList(), (6..10).toList(), listOf(11, 12)),
            groups.map { group -> group.targets.map { target -> target.chat() } },
        )
        assertEquals(listOf(0, 5, 10), groups.map { group -> group.firstPosition })
        assertEquals(listOf(12, 12, 12), groups.map { group -> group.totalCount })
    }

    @Test
    fun topmostChat_isFollowedToItsNewPosition() {
        // Chat 8 is the third one in the second group, with half of it scrolled away.
        val previousPlace = place(chatPosition = 7, extraOffset = ROW_HEIGHT / 2)

        mapOf(
            // A message in a chat below, a new chat, two new chats.
            listOf(12) + (1..11) to 8,
            (0..12).toList() to 8,
            (-1..12).toList() to 9,
            // Enough chats for the next group, and removed ones for the previous group.
            (-2..12).toList() to 10,
            listOf(1, 2, 3, 4, 7, 8, 9, 10, 11, 12) to 5,
            listOf(1, 2, 3, 4, 8, 9, 10, 11, 12) to 4,
            listOf(8, 9, 10, 11, 12) to 0,
        ).forEach { (chats, position) ->
            assertEquals(
                "$chats",
                place(chatPosition = position, extraOffset = ROW_HEIGHT / 2),
                placeAfterChange(chats = chats, previousPlace = previousPlace),
            )
        }
    }

    @Test
    fun placeIsLeftAlone_whenTheTopmostChatStaysOrMovesToTheFrontOrIsGone() {
        val previousPlace = place(chatPosition = 7)

        listOf(
            (1..12).toList(),
            listOf(7) + (1..6) + (8..12),
            listOf(8) + (1..7) + (9..12),
            listOf(8, 7) + (1..6) + (9..12),
            (1..7) + (9..12),
            emptyList(),
        ).forEach { chats ->
            assertNull("$chats", placeAfterChange(chats = chats, previousPlace = previousPlace))
        }
    }

    @Test
    fun placeAboveTheChats_isLeftAlone() {
        listOf(0, FIRST_GROUP_INDEX - 1).forEach { index ->
            val place = placeAfterChange(
                chats = listOf(12) + (1..11),
                previousPlace = RecentTargetsPlace(index = index, scrollOffset = 0),
            )

            assertNull(place)
        }
    }

    @Test
    fun placeIsKept_whenTheShowMoreButtonAddsChats() {
        val before = entries(chats = (1..5).toList(), canLoadMore = true)
        val atToggle = RecentTargetsPlace(index = FIRST_GROUP_INDEX + 1, scrollOffset = 3)

        val placeWithMore = recentTargetsPlaceAfterChange(
            previousEntries = before,
            entries = entries(chats = (1..20).toList(), canLoadMore = true),
            previousPlace = atToggle,
            firstVisibleHeight = ROW_HEIGHT,
        )
        val placeWithTheSame = recentTargetsPlaceAfterChange(
            previousEntries = before,
            entries = entries(chats = (2..6).toList(), canLoadMore = true),
            previousPlace = atToggle,
            firstVisibleHeight = ROW_HEIGHT,
        )

        assertEquals(atToggle, placeWithMore)
        assertNull(placeWithTheSame)
    }

    private fun placeAfterChange(
        chats: List<Int>,
        previousPlace: RecentTargetsPlace,
    ): RecentTargetsPlace? {
        return recentTargetsPlaceAfterChange(
            previousEntries = entries(chats = (1..12).toList()),
            entries = entries(chats = chats),
            previousPlace = previousPlace,
            firstVisibleHeight = GROUP_SIZE * ROW_HEIGHT,
        )
    }

    private fun place(chatPosition: Int, extraOffset: Int = 0): RecentTargetsPlace {
        return RecentTargetsPlace(
            index = FIRST_GROUP_INDEX + chatPosition / GROUP_SIZE,
            scrollOffset = chatPosition % GROUP_SIZE * ROW_HEIGHT + extraOffset,
        )
    }

    private fun TargetUiState.chat(): Int {
        return displayName.removePrefix("Conversation ").toInt()
    }

    private fun entries(
        chats: List<Int>,
        canLoadMore: Boolean = false,
    ): ImmutableList<RecentTargetsListEntry> {
        val targets = chats.map { chat ->
            conversationTarget(conversationId = ConversationId("$chat"))
        }

        return recentTargetsListEntries(
            recent = RecentTargetsUiState(
                targets = targets.toImmutableList(),
                canLoadMore = canLoadMore,
            ),
            hasContactsPermission = true,
        )
    }

    private fun toggle(
        canLoadMore: Boolean,
        canCollapse: Boolean,
    ): RecentTargetsListEntry.Toggle? {
        return recentTargetsListEntries(
            recent = RecentTargetsUiState(
                targets = persistentListOf(firstTarget),
                canLoadMore = canLoadMore,
                canCollapse = canCollapse,
            ),
            hasContactsPermission = true,
        )
            .filterIsInstance<RecentTargetsListEntry.Toggle>()
            .singleOrNull()
    }

    private companion object {
        // Below the header and the anchor.
        private const val FIRST_GROUP_INDEX = 2
        private const val GROUP_SIZE = 5
        private const val ROW_HEIGHT = 76
        private const val SHARED_DESTINATION = "+15550001"
    }
}
