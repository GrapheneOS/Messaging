package com.android.messaging.ui.conversationlist.mapper

import android.content.Context
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationSearchMatch
import com.android.messaging.data.phone.formatter.PhoneNumberFormatter
import com.android.messaging.domain.conversation.usecase.avatar.ResolveAvatarUri
import com.android.messaging.domain.conversation.usecase.participant.CanShowOrAddContact
import com.android.messaging.domain.conversation.usecase.participant.IsContactSaved
import com.android.messaging.domain.conversation.usecase.telephony.CanPlacePhoneCall
import com.android.messaging.ui.conversationlist.conversationItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.util.OsUtil
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

internal class ConversationListSearchUiStateMapperImplTest {

    private val mapper = ConversationListSearchUiStateMapperImpl(
        itemUiMapper = ConversationListItemUiMapperImpl(
            context = mockk<Context>(relaxed = true),
            canPlacePhoneCall = mockk<CanPlacePhoneCall>(relaxed = true),
            canShowOrAddContact = mockk<CanShowOrAddContact>(relaxed = true),
            isContactSaved = mockk<IsContactSaved>(relaxed = true),
            phoneNumberFormatter = mockk<PhoneNumberFormatter>(relaxed = true),
            resolveAvatarUri = mockk<ResolveAvatarUri>(relaxed = true),
        ),
    )

    @Before
    fun setUp() {
        mockkStatic(OsUtil::class)
        every { OsUtil.isSecondaryUser() } returns false
    }

    @After
    fun tearDown() {
        unmockkStatic(OsUtil::class)
    }

    @Test
    fun mapItems_conversations_mapsEachByItsIdNeitherSelectedNorOpened() {
        val items = mapper.mapItems(
            items = listOf(
                conversationItem(conversationId = INBOX_ID),
                conversationItem(conversationId = ARCHIVED_ID, isArchived = true),
            ),
        )

        assertEquals(setOf(INBOX_ID, ARCHIVED_ID), items.keys)
        assertEquals(INBOX_ID, items.getValue(INBOX_ID).conversationId)
        assertEquals(listOf(false, false), items.values.map { it.isSelected || it.isOpened })
    }

    @Test
    fun map_blankQuery_isIdle() {
        val content = mapper.map(
            query = "  ",
            conversationMatches = persistentListOf(match(conversationId = INBOX_ID)),
            items = mappedItems(),
            openedConversationId = null,
        )

        assertEquals(ConversationListSearchContentUiState.Idle, content)
    }

    @Test
    fun map_queryWithoutMatches_hasNoResults() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(),
            items = mappedItems(),
            openedConversationId = null,
        )

        assertEquals(ConversationListSearchContentUiState.NoResults, content)
    }

    @Test
    fun map_matchWithoutAMappedItem_isLeftOut() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(match(conversationId = UNKNOWN_ID)),
            items = mappedItems(),
            openedConversationId = null,
        )

        assertEquals(ConversationListSearchContentUiState.NoResults, content)
    }

    @Test
    fun map_openedConversation_highlightsOnlyItsResult() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(
                match(conversationId = INBOX_ID),
                match(conversationId = ARCHIVED_ID, isArchived = true),
            ),
            items = mappedItems(),
            openedConversationId = ARCHIVED_ID,
        )

        val conversations = (content as ConversationListSearchContentUiState.Results).conversations
        assertEquals(listOf(false, true), conversations.map { it.item.isOpened })
    }

    @Test
    fun map_matches_keepTheirOrderHighlightsAndArchivedFlag() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(
                match(conversationId = ARCHIVED_ID, isArchived = true),
                match(conversationId = INBOX_ID),
            ),
            items = mappedItems(),
            openedConversationId = null,
        )

        val conversations = (content as ConversationListSearchContentUiState.Results).conversations
        assertEquals(listOf(ARCHIVED_ID, INBOX_ID), conversations.map { it.item.conversationId })
        assertEquals(listOf(TITLE_MATCH), conversations.first().titleMatchRanges)
        assertEquals(listOf(true, false), conversations.map { it.isArchived })
        assertEquals(listOf(false, false), conversations.map { it.item.isSelected })
    }

    private fun mappedItems(): ImmutableMap<ConversationId, ConversationListItemUiModel> {
        return mapper.mapItems(
            items = listOf(
                conversationItem(conversationId = INBOX_ID),
                conversationItem(conversationId = ARCHIVED_ID, isArchived = true),
            ),
        )
    }

    private fun match(
        conversationId: ConversationId,
        isArchived: Boolean = false,
    ): ConversationSearchMatch {
        return ConversationSearchMatch(
            item = conversationItem(
                conversationId = conversationId,
                isArchived = isArchived,
            ),
            titleMatchRanges = persistentListOf(TITLE_MATCH),
        )
    }

    private companion object {
        private const val QUERY = "title"
        private val TITLE_MATCH = 0..4
        private val INBOX_ID = ConversationId("1")
        private val ARCHIVED_ID = ConversationId("2")
        private val UNKNOWN_ID = ConversationId("3")
    }
}
