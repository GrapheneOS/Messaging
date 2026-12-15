package com.android.messaging.ui.appsettings.general.model

import androidx.compose.runtime.Immutable
import com.android.messaging.data.appsettings.model.MessageRetention

/** An auto-delete change that deletes messages right away and is awaiting confirmation. */
@Immutable
internal data class MessageRetentionConfirmation(
    val retention: MessageRetention,
    val affectedMessageCount: Int,
)
