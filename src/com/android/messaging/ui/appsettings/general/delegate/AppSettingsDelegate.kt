package com.android.messaging.ui.appsettings.general.delegate

import com.android.messaging.data.appsettings.model.AppBooleanPref
import com.android.messaging.data.appsettings.model.LinkOpeningMode
import com.android.messaging.data.appsettings.model.MessageRetention
import com.android.messaging.data.appsettings.repository.AppSettingsRepository
import com.android.messaging.ui.appsettings.common.SettingsScreenDelegate
import com.android.messaging.ui.appsettings.general.mapper.AppSettingsUiStateMapper
import com.android.messaging.ui.appsettings.general.model.AppSettingsUiState
import com.android.messaging.ui.appsettings.general.model.MessageRetentionConfirmation
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

internal interface AppSettingsDelegate : SettingsScreenDelegate<AppSettingsUiState> {
    fun onSendSoundChanged(enabled: Boolean)
    fun onInConversationSoundChanged(enabled: Boolean)
    fun onYouTubeLinkPreviewsChanged(enabled: Boolean)
    fun onLinkOpeningModeChanged(mode: LinkOpeningMode)
    fun onMessageRetentionSelected(retention: MessageRetention)
    fun onMessageRetentionChangeConfirmed()
    fun onMessageRetentionChangeDismissed()
    fun onDumpSmsChanged(enabled: Boolean)
    fun onDumpMmsChanged(enabled: Boolean)
}

internal class AppSettingsDelegateImpl @Inject constructor(
    private val repository: AppSettingsRepository,
    private val mapper: AppSettingsUiStateMapper,
) : AppSettingsDelegate {

    private val _state = MutableStateFlow(AppSettingsUiState())
    override val state: StateFlow<AppSettingsUiState> = _state.asStateFlow()

    private val refreshTriggers: Channel<Unit> = Channel(Channel.CONFLATED)

    private var boundScope: CoroutineScope? = null

    override fun bind(scope: CoroutineScope) {
        if (boundScope != null) {
            return
        }

        boundScope = scope

        scope.launch {
            refreshTriggers.receiveAsFlow()
                .onStart { emit(Unit) }
                .map {
                    val data = repository.getAppSettings()
                    mapper.map(data)
                }
                // A refresh while the confirmation is showing must not dismiss it
                .collect { mapped ->
                    _state.value = mapped.copy(
                        messageRetentionConfirmation = _state.value.messageRetentionConfirmation,
                    )
                }
        }
    }

    override fun refresh() {
        refreshTriggers.trySend(Unit)
    }

    override fun onSendSoundChanged(enabled: Boolean) {
        setBooleanPref(
            pref = AppBooleanPref.SEND_SOUND,
            enabled = enabled,
        )
    }

    override fun onInConversationSoundChanged(enabled: Boolean) {
        setBooleanPref(
            pref = AppBooleanPref.IN_CONVERSATION_SOUND,
            enabled = enabled,
        )
    }

    override fun onYouTubeLinkPreviewsChanged(enabled: Boolean) {
        setBooleanPref(
            pref = AppBooleanPref.YOUTUBE_LINK_PREVIEWS,
            enabled = enabled,
        )
    }

    override fun onLinkOpeningModeChanged(mode: LinkOpeningMode) {
        writePref {
            repository.setLinkOpeningMode(mode = mode)
        }
    }

    override fun onMessageRetentionSelected(retention: MessageRetention) {
        val current = state.value.messageRetention
        if (retention == current) {
            return
        }
        boundScope?.launch {
            if (retention.deletesMessagesKeptBy(current)) {
                // Shortening the window deletes messages for good, so ask before applying it
                val affectedMessageCount = repository.countMessagesOlderThan(retention)
                _state.value = _state.value.copy(
                    messageRetentionConfirmation = MessageRetentionConfirmation(
                        retention = retention,
                        affectedMessageCount = affectedMessageCount,
                    ),
                )
            } else {
                repository.setMessageRetention(
                    retention = retention,
                    deleteOldMessagesNow = false,
                )
                refresh()
            }
        }
    }

    override fun onMessageRetentionChangeConfirmed() {
        val confirmation = state.value.messageRetentionConfirmation ?: return
        _state.value = _state.value.copy(messageRetentionConfirmation = null)
        writePref {
            repository.setMessageRetention(
                retention = confirmation.retention,
                deleteOldMessagesNow = true,
            )
        }
    }

    override fun onMessageRetentionChangeDismissed() {
        _state.value = _state.value.copy(messageRetentionConfirmation = null)
    }

    override fun onDumpSmsChanged(enabled: Boolean) {
        setBooleanPref(
            pref = AppBooleanPref.DUMP_SMS,
            enabled = enabled,
        )
    }

    override fun onDumpMmsChanged(enabled: Boolean) {
        setBooleanPref(
            pref = AppBooleanPref.DUMP_MMS,
            enabled = enabled,
        )
    }

    private fun setBooleanPref(
        pref: AppBooleanPref,
        enabled: Boolean,
    ) {
        writePref {
            repository.setBooleanPref(
                pref = pref,
                enabled = enabled,
            )
        }
    }

    private fun writePref(write: suspend () -> Unit) {
        boundScope?.launch {
            write()
            refresh()
        }
    }
}
