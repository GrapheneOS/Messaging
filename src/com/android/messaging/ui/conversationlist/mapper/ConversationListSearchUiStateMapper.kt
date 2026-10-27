package com.android.messaging.ui.conversationlist.mapper

import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversationlist.model.ConversationListItem
import com.android.messaging.data.conversationlist.model.ConversationSearchMatch
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchConversationUiModel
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
        items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
        openedConversationId: ConversationId?,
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
        items: ImmutableMap<ConversationId, ConversationListItemUiModel>,
        openedConversationId: ConversationId?,
    ): ConversationListSearchContentUiState {
        if (query.isBlank()) {
            return ConversationListSearchContentUiState.Idle
        }

        val conversations = conversationMatches.mapNotNull { match ->
            mapConversation(
                match = match,
                items = items,
                openedConversationId = openedConversationId,
            )
        }

        return when {
            conversations.isEmpty() -> ConversationListSearchContentUiState.NoResults

            else -> {
                ConversationListSearchContentUiState.Results(
                    conversations = conversations.toImmutableList(),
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
}
