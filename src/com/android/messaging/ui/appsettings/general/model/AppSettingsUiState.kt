package com.android.messaging.ui.appsettings.general.model

import androidx.compose.runtime.Immutable
import com.android.messaging.data.appsettings.model.LinkOpeningMode
import com.android.messaging.data.appsettings.model.MessageRetention

@Immutable
internal data class AppSettingsUiState(
    val isDefaultSmsApp: Boolean = false,
    val defaultSmsAppLabel: String = "",
    val sendSoundEnabled: Boolean = true,
    val inConversationSoundEnabled: Boolean = false,
    val youTubeLinkPreviewsEnabled: Boolean = false,
    val linkOpeningMode: LinkOpeningMode = LinkOpeningMode.AskBeforeOpening,
    val messageRetention: MessageRetention = MessageRetention.Off,
    /** A shortening of the auto-delete window that is waiting for the user to confirm it */
    val messageRetentionConfirmation: MessageRetentionConfirmation? = null,
    val isDebugEnabled: Boolean = false,
    val dumpSmsEnabled: Boolean = false,
    val dumpMmsEnabled: Boolean = false,
)
