package com.android.messaging.ui.appsettings.general.model

import com.android.messaging.data.appsettings.model.LinkOpeningMode
import com.android.messaging.data.appsettings.model.MessageRetention

internal sealed interface AppSettingsAction {

    data object NotificationsClicked : AppSettingsAction
    data object LicensesClicked : AppSettingsAction

    data class DumpMmsChanged(
        val enabled: Boolean,
    ) : AppSettingsAction

    data class DumpSmsChanged(
        val enabled: Boolean,
    ) : AppSettingsAction

    data class SendSoundChanged(
        val enabled: Boolean,
    ) : AppSettingsAction

    data class InConversationSoundChanged(
        val enabled: Boolean,
    ) : AppSettingsAction

    data class YouTubeLinkPreviewsChanged(
        val enabled: Boolean,
    ) : AppSettingsAction

    data class LinkOpeningModeChanged(
        val mode: LinkOpeningMode,
    ) : AppSettingsAction

    /** Changes to the auto-delete setting */
    sealed interface MessageRetentionChange : AppSettingsAction {
        /** The user picked [retention] in the auto-delete dialog. */
        data class Selected(
            val retention: MessageRetention,
        ) : MessageRetentionChange

        data object Confirmed : MessageRetentionChange

        data object Dismissed : MessageRetentionChange
    }

    data class DefaultSmsAppClicked(
        val isCurrentlyDefault: Boolean,
    ) : AppSettingsAction
}
