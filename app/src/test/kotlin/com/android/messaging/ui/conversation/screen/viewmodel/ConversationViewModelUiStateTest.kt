package com.android.messaging.ui.conversation.screen.viewmodel

import app.cash.turbine.test
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.data.conversation.model.ParticipantId
import com.android.messaging.data.conversation.model.draft.ConversationDraft
import com.android.messaging.data.conversation.model.metadata.ConversationComposerAvailability
import com.android.messaging.data.conversation.model.metadata.ConversationComposerDisabledReason
import com.android.messaging.domain.conversation.usecase.participant.CanAddMoreConversationParticipants
import com.android.messaging.domain.conversation.usecase.telephony.CanPlacePhoneCall
import com.android.messaging.ui.conversation.composer.mapper.ConversationComposerUiStateMapper
import com.android.messaging.ui.conversation.composer.model.ConversationComposerUiState
import com.android.messaging.ui.conversation.composer.model.ConversationDraftState
import com.android.messaging.ui.conversation.composer.model.ConversationSimSelectorUiState
import com.android.messaging.ui.conversation.messages.model.message.ConversationMessagesUiState
import com.android.messaging.ui.conversation.metadata.model.ConversationMetadataUiState
import com.android.messaging.ui.conversation.screen.model.ConversationMessageSelectionUiState
import com.android.messaging.ui.conversation.screen.model.ConversationScreenScaffoldUiState
import io.mockk.clearMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.persistentSetOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
internal class ConversationViewModelUiStateTest : BaseConversationViewModelTest() {

    @Test
    fun scaffoldUiState_combinesDelegateStatesUsingComposerMapper() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val composerUiState = ConversationComposerUiState(
                messageText = "Mapped text",
                subjectText = "Mapped subject",
                simSelector = ConversationSimSelectorUiState(isLoading = true),
                isSendEnabled = true,
            )
            val draftDelegate = createDraftDelegateMock()
            val messagesDelegate = createMessagesDelegateMock()
            val messageSelectionDelegate = createMessageSelectionDelegateMock()
            val metadataDelegate = createMetadataDelegateMock()
            val viewModel = createViewModel(
                draftDelegate = draftDelegate.mock,
                messagesDelegate = messagesDelegate.mock,
                messageSelectionDelegate = messageSelectionDelegate.mock,
                metadataDelegate = metadataDelegate.mock,
                composerUiStateMapper = createComposerUiStateMapperMock(
                    mappedUiState = composerUiState,
                ),
            )

            val metadataState = ConversationMetadataUiState.Present(
                title = "Weekend plan",
                avatar = ConversationMetadataUiState.Avatar.Single(
                    photoUri = null,
                    normalizedDestination = null,
                    displayName = "Alice",
                ),
                participantCount = 2,
                otherParticipantDisplayDestination = null,
                otherParticipantPhoneNumber = null,
                otherParticipantContactLookupKey = null,
                isArchived = false,
                isBlocked = false,
                composerAvailability = ConversationComposerAvailability.Editable,
            )
            val messagesState = ConversationMessagesUiState.Present(
                messages = listOf(
                    createMessageUiModel(),
                ).toPersistentList(),
            )
            val selectionState = ConversationMessageSelectionUiState(
                selectedMessageIds = persistentSetOf(MessageId(MESSAGE_ID)),
            )
            metadataDelegate.stateFlow.value = metadataState
            messagesDelegate.stateFlow.value = messagesState
            messageSelectionDelegate.stateFlow.value = selectionState
            draftDelegate.stateFlow.value = ConversationDraftState(
                draft = ConversationDraft(
                    messageText = "Draft text",
                ),
            )

            viewModel.scaffoldUiState.test {
                assertEquals(
                    ConversationScreenScaffoldUiState(
                        subjectText = "Mapped subject",
                        simSelector = ConversationSimSelectorUiState(isLoading = true),
                    ),
                    awaitItem(),
                )
                advanceUntilIdle()

                assertEquals(
                    ConversationScreenScaffoldUiState(
                        canAddPeople = false,
                        canArchive = true,
                        canDeleteConversation = true,
                        isComposerEditable = true,
                        subjectText = "Mapped subject",
                        metadata = metadataState,
                        messages = messagesState,
                        simSelector = ConversationSimSelectorUiState(isLoading = true),
                        selection = selectionState,
                    ),
                    expectMostRecentItem(),
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun messageTextChange_updatesComposerUiStateAndLeavesScaffoldUiStateAlone() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val draftDelegate = createDraftDelegateMock()
            val composerUiStateMapper = mockk<ConversationComposerUiStateMapper>()
            every {
                composerUiStateMapper.map(any(), any(), any(), any(), any(), any(), any())
            } answers {
                val draftState = secondArg<ConversationDraftState>()
                ConversationComposerUiState(messageText = draftState.draft.messageText)
            }
            val canPlacePhoneCall = mockk<CanPlacePhoneCall>()
            every { canPlacePhoneCall(any()) } returns true
            val metadataDelegate = createMetadataDelegateMock()
            metadataDelegate.stateFlow.value = createOneOnOneMetadataState()
            val viewModel = createViewModel(
                draftDelegate = draftDelegate.mock,
                metadataDelegate = metadataDelegate.mock,
                composerUiStateMapper = composerUiStateMapper,
                canPlacePhoneCall = canPlacePhoneCall,
            )

            viewModel.scaffoldUiState.test {
                awaitItem()
                advanceUntilIdle()
                clearMocks(canPlacePhoneCall, answers = false)

                draftDelegate.stateFlow.value = ConversationDraftState(
                    draft = ConversationDraft(messageText = "Typed text"),
                )
                advanceUntilIdle()

                assertEquals("Typed text", viewModel.composerUiState.value.messageText)
                expectNoEvents()
                verify(exactly = 0) { canPlacePhoneCall(any()) }
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun mediaPickerOverlayUiState_combinesComposerMetadataAndPhotoPickerSourceUris() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val photoPickerSourceUris = persistentMapOf(
                "content://scratch/1" to "content://picker/1",
            )
            val composerUiState = ConversationComposerUiState(
                isSendEnabled = true,
            )
            val mediaPickerDelegate = createMediaPickerDelegateMock()
            val metadataDelegate = createMetadataDelegateMock()
            val viewModel = createViewModel(
                mediaPickerDelegate = mediaPickerDelegate.mock,
                metadataDelegate = metadataDelegate.mock,
                composerUiStateMapper = createComposerUiStateMapperMock(
                    mappedUiState = composerUiState,
                ),
            )

            viewModel.mediaPickerOverlayUiState.test {
                awaitItem()

                mediaPickerDelegate.photoPickerSourceContentUriByAttachmentContentUriFlow.value =
                    photoPickerSourceUris
                awaitItem()

                metadataDelegate.stateFlow.value = ConversationMetadataUiState.Present(
                    title = "Weekend plan",
                    avatar = ConversationMetadataUiState.Avatar.Single(
                        photoUri = null,
                        normalizedDestination = null,
                        displayName = "Alice",
                    ),
                    participantCount = 2,
                    otherParticipantDisplayDestination = null,
                    otherParticipantPhoneNumber = null,
                    otherParticipantContactLookupKey = null,
                    isArchived = false,
                    isBlocked = false,
                    composerAvailability = ConversationComposerAvailability.Editable,
                )

                val overlayState = awaitItem()

                assertEquals("Weekend plan", overlayState.conversationTitle)
                assertEquals(
                    photoPickerSourceUris,
                    overlayState.photoPickerSourceContentUriByAttachmentContentUri,
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun scaffoldUiState_enablesAddPeopleWhenConversationIsBelowRecipientLimit() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val metadataDelegate = createMetadataDelegateMock()
            val canAddMoreConversationParticipants = mockk<CanAddMoreConversationParticipants>()
            every {
                canAddMoreConversationParticipants.invoke(participantCount = 2)
            } returns true
            val viewModel = createViewModel(
                metadataDelegate = metadataDelegate.mock,
                canAddMoreConversationParticipants = canAddMoreConversationParticipants,
            )

            metadataDelegate.stateFlow.value = ConversationMetadataUiState.Present(
                title = "Weekend plan",
                avatar = ConversationMetadataUiState.Avatar.Group,
                participantCount = 2,
                otherParticipantDisplayDestination = null,
                otherParticipantPhoneNumber = null,
                otherParticipantContactLookupKey = null,
                isArchived = false,
                isBlocked = false,
                composerAvailability = ConversationComposerAvailability.Editable,
            )
            viewModel.scaffoldUiState.test {
                assertEquals(false, awaitItem().canAddPeople)
                advanceUntilIdle()
                assertEquals(true, awaitItem().canAddPeople)
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun scaffoldUiState_disablesAddPeopleWhenConversationReachedRecipientLimit() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val metadataDelegate = createMetadataDelegateMock()
            val canAddMoreConversationParticipants = mockk<CanAddMoreConversationParticipants>()
            every {
                canAddMoreConversationParticipants.invoke(participantCount = 10)
            } returns false
            val viewModel = createViewModel(
                metadataDelegate = metadataDelegate.mock,
                canAddMoreConversationParticipants = canAddMoreConversationParticipants,
            )

            metadataDelegate.stateFlow.value = ConversationMetadataUiState.Present(
                title = "Weekend plan",
                avatar = ConversationMetadataUiState.Avatar.Group,
                participantCount = 10,
                otherParticipantDisplayDestination = null,
                otherParticipantPhoneNumber = null,
                otherParticipantContactLookupKey = null,
                isArchived = false,
                isBlocked = false,
                composerAvailability = ConversationComposerAvailability.Editable,
            )
            viewModel.scaffoldUiState.test {
                assertEquals(false, awaitItem().canAddPeople)
                advanceUntilIdle()
                assertEquals(false, awaitItem().canAddPeople)
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun scaffoldUiState_disablesAddPeopleAndSubjectWhenConversationIsReadOnly() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val metadataDelegate = createMetadataDelegateMock()
            val canAddMoreConversationParticipants = mockk<CanAddMoreConversationParticipants>()
            every {
                canAddMoreConversationParticipants.invoke(participantCount = 1)
            } returns true
            val viewModel = createViewModel(
                metadataDelegate = metadataDelegate.mock,
                canAddMoreConversationParticipants = canAddMoreConversationParticipants,
            )

            metadataDelegate.stateFlow.value = ConversationMetadataUiState.Present(
                title = "AMAZON",
                avatar = ConversationMetadataUiState.Avatar.Single(
                    photoUri = null,
                    normalizedDestination = "AMAZON",
                    displayName = null,
                ),
                participantCount = 1,
                otherParticipantDisplayDestination = "AMAZON",
                otherParticipantPhoneNumber = "AMAZON",
                otherParticipantContactLookupKey = null,
                isArchived = false,
                isBlocked = false,
                composerAvailability = ConversationComposerAvailability.Unavailable(
                    reason = ConversationComposerDisabledReason.READ_ONLY_CONVERSATION,
                ),
            )
            viewModel.scaffoldUiState.test {
                assertEquals(false, awaitItem().canAddPeople)
                advanceUntilIdle()
                val uiState = awaitItem()
                assertEquals(
                    "a conversation that can't be replied to can't gain recipients either",
                    false,
                    uiState.canAddPeople,
                )
                assertEquals(
                    "a conversation that can't be replied to offers no subject to edit",
                    false,
                    uiState.isComposerEditable,
                )
                cancelAndIgnoreRemainingEvents()
            }
        }
    }

    @Test
    fun scaffoldUiState_reflectsMetadataDeleteConfirmationVisibility() {
        runTest(context = mainDispatcherRule.testDispatcher) {
            val metadataDelegate = createMetadataDelegateMock()
            val viewModel = createViewModel(metadataDelegate = metadataDelegate.mock)

            viewModel.scaffoldUiState.test {
                assertEquals(false, awaitItem().isDeleteConversationConfirmationVisible)

                metadataDelegate.deleteConfirmationVisibleFlow.value = true
                advanceUntilIdle()
                assertEquals(true, awaitItem().isDeleteConversationConfirmationVisible)
                cancelAndIgnoreRemainingEvents()
            }
        }
    }
}
