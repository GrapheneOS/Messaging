package com.android.messaging.ui.conversationlist.mapper

import android.content.Context
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.data.conversationlist.model.ConversationSearchMatch
import com.android.messaging.data.conversationlist.model.MessageSearchMatch
import com.android.messaging.data.conversationlist.model.SearchableMessage
import com.android.messaging.data.phone.formatter.PhoneNumberFormatter
import com.android.messaging.domain.conversation.usecase.avatar.ResolveAvatarUri
import com.android.messaging.domain.conversation.usecase.participant.CanShowOrAddContact
import com.android.messaging.domain.conversation.usecase.participant.IsContactSaved
import com.android.messaging.domain.conversation.usecase.telephony.CanPlacePhoneCall
import com.android.messaging.ui.conversationlist.conversationItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchMessageUiModel
import com.android.messaging.util.OsUtil
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import kotlinx.collections.immutable.ImmutableList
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
            messageMatches = persistentListOf(messageMatch(text = "title")),
            items = mappedItems(),
            openedConversationId = null,
            openedMessageId = null,
        )

        assertEquals(ConversationListSearchContentUiState.Idle, content)
    }

    @Test
    fun map_queryWithoutMatches_hasNoResults() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(),
            messageMatches = persistentListOf(),
            items = mappedItems(),
            openedConversationId = null,
            openedMessageId = null,
        )

        assertEquals(ConversationListSearchContentUiState.NoResults, content)
    }

    @Test
    fun map_matchesWithoutAMappedItem_areLeftOut() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(match(conversationId = UNKNOWN_ID)),
            messageMatches = persistentListOf(
                messageMatch(text = "title", conversationId = UNKNOWN_ID),
            ),
            items = mappedItems(),
            openedConversationId = null,
            openedMessageId = null,
        )

        assertEquals(ConversationListSearchContentUiState.NoResults, content)
    }

    @Test
    fun map_openedConversation_highlightsOnlyItsResults() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(
                match(conversationId = INBOX_ID),
                match(conversationId = ARCHIVED_ID, isArchived = true),
            ),
            messageMatches = persistentListOf(messageMatch(text = "title")),
            items = mappedItems(),
            openedConversationId = INBOX_ID,
            openedMessageId = null,
        )

        val results = content as ConversationListSearchContentUiState.Results
        assertEquals(listOf(true, false), results.conversations.map { it.item.isOpened })
        assertEquals(listOf(false), results.messages.map { it.item.isOpened })
    }

    @Test
    fun map_openedMessage_highlightsOnlyThatMessageResult() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(
                match(conversationId = INBOX_ID),
                match(conversationId = ARCHIVED_ID, isArchived = true),
            ),
            messageMatches = persistentListOf(
                messageMatch(text = "title"),
                messageMatch(text = "title", messageId = OTHER_MESSAGE_ID),
            ),
            items = mappedItems(),
            openedConversationId = INBOX_ID,
            openedMessageId = OTHER_MESSAGE_ID,
        )

        val results = content as ConversationListSearchContentUiState.Results
        assertEquals(listOf(false, false), results.conversations.map { it.item.isOpened })
        assertEquals(listOf(false, true), results.messages.map { it.item.isOpened })
    }

    @Test
    fun map_openedMessageNotAmongTheResults_highlightsItsConversation() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(match(conversationId = INBOX_ID)),
            messageMatches = persistentListOf(messageMatch(text = "title")),
            items = mappedItems(),
            openedConversationId = INBOX_ID,
            openedMessageId = OTHER_MESSAGE_ID,
        )

        val results = content as ConversationListSearchContentUiState.Results
        assertEquals(listOf(true), results.conversations.map { it.item.isOpened })
        assertEquals(listOf(false), results.messages.map { it.item.isOpened })
    }

    @Test
    fun map_matches_keepTheirQueryOrderHighlightsAndArchivedFlag() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(
                match(conversationId = ARCHIVED_ID, isArchived = true),
                match(conversationId = INBOX_ID),
            ),
            messageMatches = persistentListOf(),
            items = mappedItems(),
            openedConversationId = null,
            openedMessageId = null,
        )

        val results = content as ConversationListSearchContentUiState.Results
        val conversations = results.conversations
        assertEquals(QUERY, results.query)
        assertEquals(listOf(ARCHIVED_ID, INBOX_ID), conversations.map { it.item.conversationId })
        assertEquals(listOf(TITLE_MATCH), conversations.first().titleMatchRanges)
        assertEquals(listOf(true, false), conversations.map { it.isArchived })
        assertEquals(listOf(false, false), conversations.map { it.item.isSelected })
    }

    @Test
    fun map_onlyMessagesMatch_showsThemInTheirConversationsRows() {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(),
            messageMatches = persistentListOf(
                messageMatch(
                    text = "The title is final",
                    matchRanges = persistentListOf(4..8),
                    isArchived = true,
                ),
            ),
            items = mappedItems(),
            openedConversationId = null,
            openedMessageId = null,
        )

        val results = content as ConversationListSearchContentUiState.Results
        val message = results.messages.single()
        assertEquals(emptyList<Any>(), results.conversations)
        assertEquals(MESSAGE_ID, message.messageId)
        assertEquals(INBOX_ID, message.item.conversationId)
        assertEquals("The title is final", message.item.snippet.text)
        assertEquals(SENDER_NAME, message.item.snippet.senderName)
        assertEquals(listOf(4..8), message.snippetMatchRanges)
        assertEquals(MESSAGE_TIMESTAMP, message.item.timestampMillis)
        assertEquals(ConversationListMessageStatus.Normal, message.item.status)
        assertEquals(false, message.item.isUnread)
        assertEquals(false, message.item.isOutgoing)
        assertEquals(true, message.isArchived)
    }

    @Test
    fun map_messageMatchFarIntoTheText_startsTheSnippetAtAWordShortlyBeforeIt() {
        val text = "Some long preamble that goes on and on\nuntil the title shows up"
        val matchStart = text.indexOf("title")

        val message = mapMessage(
            text = text,
            matchRanges = persistentListOf(matchStart..matchStart + 4),
        )

        assertEquals("…on until the title shows up", message.item.snippet.text)
        assertEquals(
            "title",
            message.snippetMatchRanges.single().let { range ->
                message.item.snippet.text.orEmpty().substring(range)
            },
        )
    }

    @Test
    fun map_messageMatchFarIntoTextWithoutSpaces_cutsTheSnippetMidWord() {
        val text = "a".repeat(40) + "title"

        val message = mapMessage(
            text = text,
            matchRanges = persistentListOf(40..44),
        )

        assertEquals("…" + "a".repeat(16) + "title", message.item.snippet.text)
        assertEquals(listOf(17..21), message.snippetMatchRanges)
    }

    @Test
    fun map_messageMatchFarIntoTextWithoutSpaces_startsTheSnippetAtAWholeEmoji() {
        val flag = "\uD83C\uDDFA\uD83C\uDDE6"
        val text = "x" + flag.repeat(10) + "ytitle"

        val message = mapMessage(
            text = text,
            matchRanges = persistentListOf(42..46),
        )

        assertEquals("…" + flag.repeat(3) + "ytitle", message.item.snippet.text)
        assertEquals(listOf(14..18), message.snippetMatchRanges)
    }

    @Test
    fun map_messageMatchFarIntoTextWithoutSpaces_startsTheSnippetBeforeALetterNotItsMarks() {
        val syllable = "ที่"
        val text = syllable.repeat(10) + "title"

        val message = mapMessage(
            text = text,
            matchRanges = persistentListOf(30..34),
        )

        assertEquals("…" + syllable.repeat(5) + "title", message.item.snippet.text)
        assertEquals(listOf(16..20), message.snippetMatchRanges)
    }

    @Test
    fun map_messageMatchInsideALongCharacter_startsTheSnippetAtTheMatch() {
        val text = "a" + "\u0301".repeat(30)

        val message = mapMessage(
            text = text,
            matchRanges = persistentListOf(20..20),
        )

        assertEquals("…" + text.substring(20), message.item.snippet.text)
        assertEquals(listOf(1..1), message.snippetMatchRanges)
    }

    @Test
    fun map_messageWithOtherLineBreaks_keepsTheWholeTextOnOneLine() {
        val message = mapMessage(
            text = "Title\u2028next\u2029line\u0085and\u000Bmore\u000Cend",
            matchRanges = persistentListOf(0..4),
        )

        assertEquals("Title next line and more end", message.item.snippet.text)
    }

    @Test
    fun map_messageMatchNearTheStart_keepsTheWholeTextOnOneLine() {
        val message = mapMessage(
            text = "Title\r\nnext line",
            matchRanges = persistentListOf(0..4),
        )

        assertEquals("Title  next line", message.item.snippet.text)
        assertEquals(listOf(0..4), message.snippetMatchRanges)
    }

    @Test
    fun map_outgoingMessage_isShownAsOutgoing() {
        val message = mapMessage(
            text = "title",
            matchRanges = persistentListOf(),
            isIncoming = false,
        )

        assertEquals(true, message.item.isOutgoing)
        assertEquals(emptyList<IntRange>(), message.snippetMatchRanges)
    }

    private fun mapMessage(
        text: String,
        matchRanges: ImmutableList<IntRange>,
        isIncoming: Boolean = true,
    ): ConversationListSearchMessageUiModel {
        val content = mapper.map(
            query = QUERY,
            conversationMatches = persistentListOf(),
            messageMatches = persistentListOf(
                messageMatch(
                    text = text,
                    matchRanges = matchRanges,
                    isIncoming = isIncoming,
                ),
            ),
            items = mappedItems(),
            openedConversationId = null,
            openedMessageId = null,
        )

        return (content as ConversationListSearchContentUiState.Results).messages.single()
    }

    private fun messageMatch(
        text: String,
        matchRanges: ImmutableList<IntRange> = persistentListOf(),
        isArchived: Boolean = false,
        isIncoming: Boolean = true,
        messageId: MessageId = MESSAGE_ID,
        conversationId: ConversationId = INBOX_ID,
    ): MessageSearchMatch {
        return MessageSearchMatch(
            item = conversationItem(
                conversationId = conversationId,
                isArchived = isArchived,
            ),
            message = SearchableMessage(
                messageId = messageId,
                conversationId = conversationId,
                text = text,
                receivedTimestamp = MESSAGE_TIMESTAMP,
                isIncoming = isIncoming,
                senderName = SENDER_NAME,
            ),
            textMatchRanges = matchRanges,
        )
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
        private const val MESSAGE_TIMESTAMP = 1_700_000_000_000L
        private const val SENDER_NAME = "Anna"
        private val TITLE_MATCH = 0..4
        private val INBOX_ID = ConversationId("1")
        private val ARCHIVED_ID = ConversationId("2")
        private val UNKNOWN_ID = ConversationId("3")
        private val MESSAGE_ID = MessageId("10")
        private val OTHER_MESSAGE_ID = MessageId("other")
    }
}
