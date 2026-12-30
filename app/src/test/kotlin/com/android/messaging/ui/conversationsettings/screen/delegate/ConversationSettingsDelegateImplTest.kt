package com.android.messaging.ui.conversationsettings.screen.delegate

import androidx.lifecycle.SavedStateHandle
import com.android.messaging.data.blockedparticipants.repository.BlockedParticipantsRepository
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.ParticipantId
import com.android.messaging.data.conversation.model.metadata.ConversationSubscriptionLabel
import com.android.messaging.data.conversationsettings.model.ConversationSettingsData
import com.android.messaging.data.conversationsettings.repository.ConversationNotificationRepository
import com.android.messaging.data.conversationsettings.repository.ConversationSettingsRepository
import com.android.messaging.data.subscription.model.SubId
import com.android.messaging.data.subscription.model.Subscription
import com.android.messaging.data.subscription.repository.SubscriptionsRepository
import com.android.messaging.datamodel.ParticipantRefresh
import com.android.messaging.domain.conversation.usecase.action.ArchiveConversation
import com.android.messaging.domain.conversation.usecase.action.UnarchiveConversation
import com.android.messaging.domain.conversationsettings.usecase.SetConversationSelfParticipantId
import com.android.messaging.ui.conversationsettings.screen.CONVERSATION_SETTINGS_CONVERSATION_ID_ARG
import com.android.messaging.ui.conversationsettings.screen.mapper.ConversationSettingsUiStateMapper
import com.android.messaging.ui.conversationsettings.screen.mapper.ConversationSettingsUiStateMapperImpl
import com.android.messaging.ui.conversationsettings.screen.model.ConversationSettingsUiState
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.runs
import io.mockk.unmockkStatic
import io.mockk.verify
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
internal class ConversationSettingsDelegateImplTest {

    private val settingsRepository = mockk<ConversationSettingsRepository>()
    private val subscriptionsRepository = mockk<SubscriptionsRepository>()
    private val setConversationSelfParticipantId =
        mockk<SetConversationSelfParticipantId>(relaxed = true)
    private val archiveConversation = mockk<ArchiveConversation>(relaxed = true)
    private val unarchiveConversation = mockk<UnarchiveConversation>(relaxed = true)

    @Before
    fun setUp() {
        mockkStatic(ParticipantRefresh::class)
        every { ParticipantRefresh.refreshParticipantsIfNeeded() } just runs
    }

    @After
    fun tearDown() {
        unmockkStatic(ParticipantRefresh::class)
    }

    @Test
    fun bind_conversationBoundToDefaultSelf_showsDefaultSmsSubscription() {
        runTest {
            stubConversationSelfParticipantId(ParticipantId(DEFAULT_SELF_PARTICIPANT_ID))
            val delegate = createDelegate(applicationScope = backgroundScope)

            delegate.bind(backgroundScope)
            runCurrent()

            assertEquals(SECOND_SUBSCRIPTION, delegate.state.value.selectedSubscription)
        }
    }

    @Test
    fun bind_conversationBoundToSubscription_showsThatSubscription() {
        runTest {
            stubConversationSelfParticipantId(ParticipantId(FIRST_SELF_PARTICIPANT_ID))
            val delegate = createDelegate(applicationScope = backgroundScope)

            delegate.bind(backgroundScope)
            runCurrent()

            assertEquals(FIRST_SUBSCRIPTION, delegate.state.value.selectedSubscription)
        }
    }

    @Test
    fun bind_mapsSettingsOnTheDefaultDispatcher() {
        val executor = Executors.newSingleThreadExecutor()
        val defaultThread = executor.submit(Callable { Thread.currentThread() }).get()
        val mappingThread = CompletableDeferred<Thread>()
        val mapper = mockk<ConversationSettingsUiStateMapper>()
        every { mapper.map(any(), any(), any()) } answers {
            mappingThread.complete(Thread.currentThread())
            ConversationSettingsUiState(conversationId = CONVERSATION_ID)
        }

        executor.asCoroutineDispatcher().use { defaultDispatcher ->
            runTest {
                stubConversationSelfParticipantId(ParticipantId(FIRST_SELF_PARTICIPANT_ID))
                val delegate = createDelegate(
                    applicationScope = backgroundScope,
                    mapper = mapper,
                    defaultDispatcher = defaultDispatcher,
                )

                delegate.bind(backgroundScope)

                assertSame(defaultThread, mappingThread.await())
            }
        }
    }

    @Test
    fun refresh_whileTheFirstQueryStarts_readsTheSettingsAgain() {
        runTest {
            stubConversationSelfParticipantId(ParticipantId(FIRST_SELF_PARTICIPANT_ID))
            val delegate = createDelegate(applicationScope = backgroundScope)
            val settings = flowOf(ConversationSettingsData(conversationId = CONVERSATION_ID))
            every { settingsRepository.getConversationSettings(CONVERSATION_ID) } answers {
                delegate.refresh()
                settings
            } andThen settings

            delegate.bind(backgroundScope)
            runCurrent()

            verify(exactly = 2) { settingsRepository.getConversationSettings(CONVERSATION_ID) }
        }
    }

    @Test
    fun setSelfParticipantId_tappingTheImplicitlySelectedSubscription_pinsIt() {
        runTest {
            stubConversationSelfParticipantId(ParticipantId(DEFAULT_SELF_PARTICIPANT_ID))
            val delegate = createDelegate(applicationScope = backgroundScope)

            delegate.bind(backgroundScope)
            runCurrent()
            delegate.setSelfParticipantId(ParticipantId(SECOND_SELF_PARTICIPANT_ID))
            runCurrent()

            coVerify(exactly = 1) {
                setConversationSelfParticipantId(
                    conversationId = CONVERSATION_ID,
                    selfParticipantId = ParticipantId(SECOND_SELF_PARTICIPANT_ID),
                )
            }
        }
    }

    @Test
    fun setSelfParticipantId_tappingTheAlreadySelectedSubscription_isIgnored() {
        runTest {
            stubConversationSelfParticipantId(ParticipantId(FIRST_SELF_PARTICIPANT_ID))
            val delegate = createDelegate(applicationScope = backgroundScope)

            delegate.bind(backgroundScope)
            runCurrent()
            delegate.setSelfParticipantId(ParticipantId(FIRST_SELF_PARTICIPANT_ID))
            runCurrent()

            coVerify(exactly = 0) { setConversationSelfParticipantId(any(), any()) }
        }
    }

    @Test
    fun setArchived_archiving_archivesThroughUseCase() {
        runTest {
            val delegate = createDelegate(applicationScope = backgroundScope)

            delegate.setArchived(archived = true)
            runCurrent()

            coVerify(exactly = 1) { archiveConversation(conversationId = CONVERSATION_ID) }
            coVerify(exactly = 0) { unarchiveConversation(conversationId = any()) }
        }
    }

    @Test
    fun setArchived_unarchiving_unarchivesThroughUseCase() {
        runTest {
            val delegate = createDelegate(applicationScope = backgroundScope)

            delegate.setArchived(archived = false)
            runCurrent()

            coVerify(exactly = 1) { unarchiveConversation(conversationId = CONVERSATION_ID) }
            coVerify(exactly = 0) { archiveConversation(conversationId = any()) }
        }
    }

    private fun stubConversationSelfParticipantId(selfParticipantId: ParticipantId) {
        every { settingsRepository.getConversationSettings(CONVERSATION_ID) } returns flowOf(
            ConversationSettingsData(
                conversationId = CONVERSATION_ID,
                dbSelfParticipantId = selfParticipantId,
            ),
        )
        every { subscriptionsRepository.observeActiveSubscriptions() } returns flowOf(
            persistentListOf(FIRST_SUBSCRIPTION, SECOND_SUBSCRIPTION),
        )
        every { subscriptionsRepository.observeDefaultSmsSubscriptionId() } returns flowOf(
            SubId(SECOND_SUB_ID),
        )
    }

    private fun TestScope.createDelegate(
        applicationScope: CoroutineScope,
        mapper: ConversationSettingsUiStateMapper = ConversationSettingsUiStateMapperImpl(
            canPlacePhoneCall = { false },
            canShowOrAddContact = { _, _, _, _ -> false },
            isContactSavedUseCase = { _, _ -> false },
        ),
        defaultDispatcher: CoroutineDispatcher = StandardTestDispatcher(scheduler = testScheduler),
    ): ConversationSettingsDelegateImpl {
        return ConversationSettingsDelegateImpl(
            repository = settingsRepository,
            notificationRepository = mockk<ConversationNotificationRepository>(relaxed = true),
            subscriptionsRepository = subscriptionsRepository,
            mapper = mapper,
            blockedParticipantsRepository = mockk<BlockedParticipantsRepository>(relaxed = true),
            archiveConversation = archiveConversation,
            unarchiveConversation = unarchiveConversation,
            setConversationSelfParticipantId = setConversationSelfParticipantId,
            applicationScope = applicationScope,
            defaultDispatcher = defaultDispatcher,
            savedStateHandle = SavedStateHandle(
                mapOf(CONVERSATION_SETTINGS_CONVERSATION_ID_ARG to CONVERSATION_ID.value),
            ),
        )
    }

    private companion object {
        private val CONVERSATION_ID = ConversationId("conversation-1")
        private const val DEFAULT_SELF_PARTICIPANT_ID = "self-participant-default"
        private const val FIRST_SELF_PARTICIPANT_ID = "self-participant-1"
        private const val SECOND_SELF_PARTICIPANT_ID = "self-participant-2"
        private const val FIRST_SUB_ID = 1
        private const val SECOND_SUB_ID = 2

        private val FIRST_SUBSCRIPTION = Subscription(
            selfParticipantId = ParticipantId(FIRST_SELF_PARTICIPANT_ID),
            subId = SubId(FIRST_SUB_ID),
            label = ConversationSubscriptionLabel.Slot(slotId = 1),
            displayDestination = null,
            displaySlotId = 1,
            color = 0,
        )
        private val SECOND_SUBSCRIPTION = Subscription(
            selfParticipantId = ParticipantId(SECOND_SELF_PARTICIPANT_ID),
            subId = SubId(SECOND_SUB_ID),
            label = ConversationSubscriptionLabel.Slot(slotId = 2),
            displayDestination = null,
            displaySlotId = 2,
            color = 0,
        )
    }
}
