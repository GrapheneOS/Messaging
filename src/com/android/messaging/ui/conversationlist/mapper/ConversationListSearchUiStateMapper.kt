package com.android.messaging.ui.conversationlist.mapper

import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversationlist.model.ConversationListItem
import com.android.messaging.data.conversationlist.model.ConversationListMessageStatus
import com.android.messaging.data.conversationlist.model.ConversationSearchMatch
import com.android.messaging.data.conversationlist.model.MessageSearchMatch
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchConversationUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchMessageUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSnippetUiModel
import java.text.BreakIterator
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.toImmutableList
import kotlinx.collections.immutable.toImmutableMap

internal interface ConversationListSearchUiStateMapper {
    fun mapItems(
        items: List<ConversationListItem>,
    ): ImmutableMap<ConversationId, ConversationListItemUiModel>

    fun map(
        query: String,
        conversationMatches: ImmutableList<ConversationSearchMatch>,
        messageMatches: ImmutableList<MessageSearchMatch>,
        items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
        openedConversationId: ConversationId?,
        openedMessageId: MessageId?,
    ): ConversationListSearchContentUiState
}

internal class ConversationListSearchUiStateMapperImpl @Inject constructor(
    private val itemUiMapper: ConversationListItemUiMapper,
) : ConversationListSearchUiStateMapper {

    override fun mapItems(
        items: List<ConversationListItem>,
    ): ImmutableMap<ConversationId, ConversationListItemUiModel> {
        return items
            .associate { item ->
                item.conversationId to itemUiMapper.map(
                    item = item,
                    isSelected = false,
                    isOpened = false,
                )
            }
            .toImmutableMap()
    }

    override fun map(
        query: String,
        conversationMatches: ImmutableList<ConversationSearchMatch>,
        messageMatches: ImmutableList<MessageSearchMatch>,
        items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
        openedConversationId: ConversationId?,
        openedMessageId: MessageId?,
    ): ConversationListSearchContentUiState {
        if (query.isBlank()) {
            return ConversationListSearchContentUiState.Idle
        }

        val messages = messageMatches.mapNotNull { match ->
            mapMessage(
                match = match,
                items = items,
                isOpened = match.item.conversationId == openedConversationId &&
                    match.message.messageId == openedMessageId,
            )
        }

        val isOpenedMessageShown = messages.any { message -> message.item.isOpened }
        val conversations = conversationMatches.mapNotNull { match ->
            mapConversation(
                match = match,
                items = items,
                openedConversationId = openedConversationId.takeUnless { isOpenedMessageShown },
            )
        }

        return when {
            conversations.isEmpty() && messages.isEmpty() -> {
                ConversationListSearchContentUiState.NoResults
            }

            else -> {
                ConversationListSearchContentUiState.Results(
                    query = query,
                    conversations = conversations.toImmutableList(),
                    messages = messages.toImmutableList(),
                )
            }
        }
    }

    private fun mapConversation(
        match: ConversationSearchMatch,
        items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
        openedConversationId: ConversationId?,
    ): ConversationListSearchConversationUiModel? {
        val conversationId = match.item.conversationId
        val item = items[conversationId] ?: return null

        return ConversationListSearchConversationUiModel(
            item = item.copy(isOpened = conversationId == openedConversationId),
            titleMatchRanges = match.titleMatchRanges,
            isArchived = match.item.isArchived,
        )
    }

    private fun mapMessage(
        match: MessageSearchMatch,
        items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
        isOpened: Boolean,
    ): ConversationListSearchMessageUiModel? {
        val message = match.message
        val item = items[match.item.conversationId] ?: return null
        val snippet = snippetAroundFirstMatch(
            text = message.text,
            matchRanges = match.textMatchRanges,
        )

        return ConversationListSearchMessageUiModel(
            messageId = message.messageId,
            item = item.copy(
                snippet = ConversationListSnippetUiModel(
                    text = snippet.text,
                    senderName = message.senderName,
                    preview = null,
                    isDraft = false,
                ),
                subject = null,
                timestampMillis = message.receivedTimestamp,
                status = ConversationListMessageStatus.Normal,
                mmsDownloadTitleResId = null,
                isOutgoing = !message.isIncoming,
                isUnread = false,
                isOpened = isOpened,
            ),
            snippetMatchRanges = snippet.matchRanges,
            isArchived = match.item.isArchived,
        )
    }

    /**
     * The row shows a single line of the message, so a match further in starts the line a few
     * words before it, and line breaks become spaces.
     */
    private fun snippetAroundFirstMatch(
        text: String,
        matchRanges: ImmutableList<IntRange>,
    ): MessageSnippet {
        val singleLineText = text.replace(LINE_BREAK_REGEX, " ")
        val firstMatchStart = matchRanges.firstOrNull()?.first ?: 0

        if (firstMatchStart <= SNIPPET_LEADING_CHARS) {
            return MessageSnippet(
                text = singleLineText,
                matchRanges = matchRanges,
            )
        }

        val windowStart = firstMatchStart - SNIPPET_LEADING_CHARS
        val wordStart = singleLineText.indexOf(' ', startIndex = windowStart) + 1
        val start = when {
            wordStart in (windowStart + 1)..firstMatchStart -> wordStart

            else -> {
                characterStartFrom(text = singleLineText, index = windowStart)
                    .coerceAtMost(firstMatchStart)
            }
        }
        val offset = SNIPPET_ELLIPSIS.length - start

        return MessageSnippet(
            text = SNIPPET_ELLIPSIS + singleLineText.substring(start),
            matchRanges = matchRanges
                .map { range -> (range.first + offset)..(range.last + offset) }
                .toImmutableList(),
        )
    }

    private fun characterStartFrom(text: String, index: Int): Int {
        val characters = BreakIterator.getCharacterInstance()
        characters.setText(text)

        return characters.following(index - 1)
    }

    private class MessageSnippet(
        val text: String,
        val matchRanges: ImmutableList<IntRange>,
    )

    private companion object {
        private const val SNIPPET_LEADING_CHARS = 16
        private const val SNIPPET_ELLIPSIS = "…"

        private val LINE_BREAK_REGEX = Regex("""[\n\r\x0B\f\x85\u2028\u2029]""")
    }
}
