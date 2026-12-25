package com.android.messaging.ui.conversationlist.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import com.android.messaging.R
import com.android.messaging.ui.common.components.horizontalSafeDrawingInsets
import com.android.messaging.ui.conversationlist.chats.model.ConversationListAction as Action
import com.android.messaging.ui.conversationlist.common.item.ConversationListItemRow
import com.android.messaging.ui.conversationlist.common.item.SearchResultsContentPadding
import com.android.messaging.ui.conversationlist.common.item.SearchResultsItemSpacing
import com.android.messaging.ui.conversationlist.common.item.SearchSectionHeaderHorizontalPadding
import com.android.messaging.ui.conversationlist.common.item.SearchSectionHeaderVerticalPadding
import com.android.messaging.ui.conversationlist.common.list.conversationRowHorizontalPadding
import com.android.messaging.ui.conversationlist.common.status.ConversationListStatusMessage
import com.android.messaging.ui.conversationlist.common.support.CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG
import com.android.messaging.ui.conversationlist.common.support.previewConversationListItems
import com.android.messaging.ui.conversationlist.common.support.previewConversationListQuickActions
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListSearchContentUiState
import com.android.messaging.ui.conversationlist.model.ConversationListSearchConversationUiModel as Model
import com.android.messaging.ui.core.MessagingPreviewTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

private const val CONVERSATIONS_HEADER_KEY = "conversations_header"
private const val SECTION_HEADER_CONTENT_TYPE = "section_header"
private const val CONVERSATION_ROW_CONTENT_TYPE = "conversation_row"

@Composable
internal fun ConversationListSearchContent(
    content: ConversationListSearchContentUiState,
    scaffoldContentPadding: PaddingValues,
    onAction: (Action) -> Unit,
    resolveQuickActions: (ConversationListItemUiModel) -> ConversationListQuickActionsUiModel,
    modifier: Modifier = Modifier,
) {
    val bottomPadding = maxOf(
        scaffoldContentPadding.calculateBottomPadding(),
        WindowInsets.ime.asPaddingValues().calculateBottomPadding(),
    )

    Box(modifier = modifier.fillMaxSize()) {
        when (content) {
            ConversationListSearchContentUiState.Idle -> Unit

            ConversationListSearchContentUiState.NoResults -> {
                ConversationListStatusMessage(
                    text = stringResource(R.string.conversation_list_search_no_results),
                    modifier = Modifier.padding(bottom = bottomPadding),
                )
            }

            is ConversationListSearchContentUiState.Results -> {
                ConversationListSearchResults(
                    conversations = content.conversations,
                    bottomPadding = bottomPadding,
                    onAction = onAction,
                    resolveQuickActions = resolveQuickActions,
                )
            }
        }
    }
}

@Composable
private fun ConversationListSearchResults(
    conversations: ImmutableList<Model>,
    bottomPadding: Dp,
    onAction: (Action) -> Unit,
    resolveQuickActions: (ConversationListItemUiModel) -> ConversationListQuickActionsUiModel,
) {
    val horizontalInsets = horizontalSafeDrawingInsets()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag(CONVERSATION_LIST_SEARCH_RESULTS_TEST_TAG),
        contentPadding = PaddingValues(
            top = SearchResultsContentPadding,
            bottom = bottomPadding + SearchResultsContentPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(SearchResultsItemSpacing),
    ) {
        item(
            key = CONVERSATIONS_HEADER_KEY,
            contentType = SECTION_HEADER_CONTENT_TYPE,
        ) {
            ConversationListSearchSectionHeader(
                text = stringResource(R.string.conversation_list_search_conversations_header),
                horizontalInsets = horizontalInsets,
            )
        }

        items(
            items = conversations,
            key = { conversation -> conversation.item.conversationId.value },
            contentType = { CONVERSATION_ROW_CONTENT_TYPE },
        ) { conversation ->
            ConversationListSearchConversationRow(
                conversation = conversation,
                horizontalInsets = horizontalInsets,
                onAction = onAction,
                resolveQuickActions = resolveQuickActions,
            )
        }
    }
}

@Composable
private fun ConversationListSearchSectionHeader(
    text: String,
    horizontalInsets: PaddingValues,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier
            .padding(horizontalInsets)
            .padding(
                horizontal = SearchSectionHeaderHorizontalPadding,
                vertical = SearchSectionHeaderVerticalPadding,
            )
            .semantics { heading() },
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
    )
}

@Composable
private fun ConversationListSearchConversationRow(
    conversation: Model,
    horizontalInsets: PaddingValues,
    onAction: (Action) -> Unit,
    resolveQuickActions: (ConversationListItemUiModel) -> ConversationListQuickActionsUiModel,
) {
    val item = conversation.item
    val destination = item.avatar.normalizedDestination
    val keyboardController = LocalSoftwareKeyboardController.current
    val openConversation = {
        keyboardController?.hide()
        onAction(Action.SearchConversationClicked(item.conversationId))
    }

    ConversationListItemRow(
        item = item,
        modifier = Modifier.conversationRowHorizontalPadding(horizontalInsets),
        onClick = openConversation,
        onLongClick = null,
        titleMatchRanges = conversation.titleMatchRanges,
        isArchivedBadgeVisible = conversation.isArchived,
        onAvatarMessageClick = openConversation,
        onAvatarCallClick = {
            if (destination != null) {
                onAction(Action.AvatarCallClicked(destination))
            }
        },
        onAvatarContactClick = {
            onAction(Action.AvatarContactClicked(item.avatar))
        }.takeIf { item.avatar.canShowContact },
        onAvatarInfoClick = {
            onAction(Action.AvatarInfoClicked(item.conversationId))
        },
        resolveQuickActions = { resolveQuickActions(item) },
    )
}

@PreviewLightDark
@Composable
private fun ConversationListSearchContentResultsPreview() {
    MessagingPreviewTheme {
        ConversationListSearchContent(
            content = ConversationListSearchContentUiState.Results(
                conversations = previewConversationListItems()
                    .map { item ->
                        Model(
                            item = item,
                            titleMatchRanges = persistentListOf(0..1),
                            isArchived = item.isPinned,
                        )
                    }
                    .toImmutableList(),
            ),
            scaffoldContentPadding = PaddingValues(),
            onAction = {},
            resolveQuickActions = ::previewConversationListQuickActions,
        )
    }
}

@PreviewLightDark
@Composable
private fun ConversationListSearchContentNoResultsPreview() {
    MessagingPreviewTheme {
        ConversationListSearchContent(
            content = ConversationListSearchContentUiState.NoResults,
            scaffoldContentPadding = PaddingValues(),
            onAction = {},
            resolveQuickActions = ::previewConversationListQuickActions,
        )
    }
}
