package com.android.messaging.ui.conversationlist.mapper

import android.content.Context
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.phone.formatter.PhoneNumberFormatter
import com.android.messaging.domain.conversation.usecase.avatar.ResolveAvatarUri
import com.android.messaging.domain.conversation.usecase.participant.CanShowOrAddContact
import com.android.messaging.domain.conversation.usecase.participant.IsContactSaved
import com.android.messaging.domain.conversation.usecase.telephony.CanPlacePhoneCall
import com.android.messaging.ui.conversationlist.conversationItem
import com.android.messaging.ui.conversationlist.model.ConversationListItemUiModel
import com.android.messaging.ui.conversationlist.model.ConversationListQuickActionsUiModel
import com.android.messaging.util.OsUtil
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

internal class ConversationListItemUiMapperImplTest {

    private val phoneNumberFormatter = mockk<PhoneNumberFormatter> {
        every { formatForDisplay(NORMALIZED_DESTINATION) } returns DISPLAY_DESTINATION
    }
    private val canPlacePhoneCall = mockk<CanPlacePhoneCall> {
        every { this@mockk.invoke(NORMALIZED_DESTINATION) } returns true
        every { this@mockk.invoke(null) } returns false
    }

    private val mapper = ConversationListItemUiMapperImpl(
        context = mockk<Context>(relaxed = true),
        canPlacePhoneCall = canPlacePhoneCall,
        canShowOrAddContact = mockk<CanShowOrAddContact>(relaxed = true),
        isContactSaved = mockk<IsContactSaved>(relaxed = true),
        phoneNumberFormatter = phoneNumberFormatter,
        resolveAvatarUri = mockk<ResolveAvatarUri>(relaxed = true),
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
    fun map_oneOnOne_keepsNormalizedDestinationCanonicalWithoutFormattingOrCheckingIt() {
        val item = mapItem(isGroup = false)

        assertEquals(NORMALIZED_DESTINATION, item.avatar.normalizedDestination)
        verify(exactly = 0) { phoneNumberFormatter.formatForDisplay(any()) }
        verify(exactly = 0) { canPlacePhoneCall(any()) }
    }

    @Test
    fun mapQuickActions_oneOnOne_formatsSubtitleAndAllowsCall() {
        val quickActions = mapper.mapQuickActions(mapItem(isGroup = false))

        assertEquals(
            ConversationListQuickActionsUiModel(subtitle = DISPLAY_DESTINATION, canCall = true),
            quickActions,
        )
    }

    @Test
    fun mapQuickActions_group_hasNoSubtitleAndNoCall() {
        val quickActions = mapper.mapQuickActions(mapItem(isGroup = true))

        assertEquals(
            ConversationListQuickActionsUiModel(subtitle = null, canCall = false),
            quickActions,
        )
    }

    @Test
    fun mapQuickActions_unsavedNumberTitledByItsOwnDestination_hasNoSubtitle() {
        val item = mapItem(isGroup = false, title = DISPLAY_DESTINATION)

        assertNull(mapper.mapQuickActions(item).subtitle)
    }

    private fun mapItem(
        isGroup: Boolean,
        title: String? = null,
    ): ConversationListItemUiModel {
        val item = conversationItem(conversationId = CONVERSATION_ID)

        return mapper.map(
            item = item.copy(
                title = title ?: item.title,
                participant = item.participant.copy(
                    otherNormalizedDestination = NORMALIZED_DESTINATION,
                    isGroup = isGroup,
                ),
            ),
            isSelected = false,
            isOpened = false,
        )
    }

    private companion object {
        private val CONVERSATION_ID = ConversationId("conversation-1")
        private const val NORMALIZED_DESTINATION = "+15550123"
        private const val DISPLAY_DESTINATION = "+1 555-0123"
    }
}
