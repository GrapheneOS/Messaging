package com.android.messaging.ui.conversation.screen

import android.Manifest
import android.net.Uri
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresExtension
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.geometry.Rect as ComposeRect
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalResources
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.LifecycleStartEffect
import com.android.messaging.R
import com.android.messaging.data.conversation.model.ConversationId
import com.android.messaging.data.conversation.model.MessageId
import com.android.messaging.ui.common.components.snackbar.showActionSnackbar
import com.android.messaging.ui.contact.model.AddContactRequest
import com.android.messaging.ui.conversation.composer.model.ConversationComposerUiState
import com.android.messaging.ui.conversation.mediapicker.ConversationMediaPickerOverlay
import com.android.messaging.ui.conversation.mediapicker.ConversationMediaPickerState
import com.android.messaging.ui.conversation.mediapicker.RefreshConversationMediaPickerPermissionsEffect
import com.android.messaging.ui.conversation.mediapicker.model.ConversationMediaPickerPermissionState
import com.android.messaging.ui.conversation.screen.model.ConversationMediaPickerOverlayUiState
import com.android.messaging.ui.conversation.screen.model.ConversationPendingLaunchPayload
import com.android.messaging.ui.conversation.screen.model.ConversationScreenNavEvent
import com.android.messaging.ui.conversation.screen.model.ConversationScreenScaffoldUiState
import com.android.messaging.ui.core.CollectEvents
import com.android.messaging.ui.photoviewer.model.PhotoViewerLaunchRequest

@Composable
internal fun rememberOpenContactPickerCallback(
    screenModel: ConversationScreenModel,
): () -> Unit {
    val contactPickerLauncher = rememberLauncherForActivityResult(
        contract = PickContactsContract(),
    ) { contactUris ->
        screenModel.onContactCardsPicked(contactUris = contactUris.map(Uri::toString))
    }

    return remember(screenModel, contactPickerLauncher) {
        {
            if (screenModel.tryStartAddingAttachment()) {
                contactPickerLauncher.launch(input = Unit)
            }
        }
    }
}

@Composable
internal fun rememberAudioRecordingStartRequest(
    screenModel: ConversationScreenModel,
    permissionState: ConversationMediaPickerPermissionState,
): (AudioRecordingStartMode) -> Unit {
    val audioPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { isGranted ->
        permissionState.audioPermissionGranted = isGranted
    }

    return remember(screenModel, permissionState, audioPermissionLauncher) {
        { startMode ->
            val canStartAddingAttachment = screenModel.tryStartAddingAttachment()

            when {
                !canStartAddingAttachment -> Unit

                permissionState.audioPermissionGranted -> {
                    startAudioRecording(
                        screenModel = screenModel,
                        startMode = startMode,
                    )
                }

                else -> {
                    audioPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                }
            }
        }
    }
}

@Composable
internal fun ConversationScreenRouteEffects(
    conversationId: ConversationId?,
    cancelIncomingNotification: Boolean,
    offersArchiveUndo: Boolean,
    offersUnarchiveUndo: Boolean,
    pendingLaunchPayload: ConversationPendingLaunchPayload,
    scaffoldUiState: ConversationScreenScaffoldUiState,
    snackbarHostState: SnackbarHostState,
    hostBoundsState: State<ComposeRect?>,
    permissionState: ConversationMediaPickerPermissionState,
    screenModel: ConversationScreenModel,
    onNavigateToMessageDetails: (messageId: MessageId) -> Unit,
    onNavigateToVCardDetail: (uri: String) -> Unit,
    onNavigateToPhotoViewer: (PhotoViewerLaunchRequest) -> Unit,
    onNavigateToAddContact: (AddContactRequest) -> Unit,
    onNavigateToForward: (messageId: MessageId) -> Unit,
    onCloseConversation: () -> Unit,
    onPendingDraftConsumed: () -> Unit,
    onPendingSelfParticipantIdConsumed: () -> Unit,
    onPendingStartupAttachmentConsumed: () -> Unit,
) {
    ConversationPendingLaunchEffects(
        conversationId = conversationId,
        pendingLaunchPayload = pendingLaunchPayload,
        screenModel = screenModel,
        onPendingDraftConsumed = onPendingDraftConsumed,
        onPendingSelfParticipantIdConsumed = onPendingSelfParticipantIdConsumed,
        onPendingStartupAttachmentConsumed = onPendingStartupAttachmentConsumed,
    )

    RefreshConversationMediaPickerPermissionsEffect(
        permissionState = permissionState,
    )

    ConversationScreenLifecycleEffects(
        cancelIncomingNotification = cancelIncomingNotification,
        screenModel = screenModel,
    )

    BackHandler(enabled = scaffoldUiState.selection.isSelectionMode) {
        screenModel.dismissMessageSelection()
    }

    ConversationScreenNavEventEffect(
        screenModel = screenModel,
        offersArchiveUndo = offersArchiveUndo,
        offersUnarchiveUndo = offersUnarchiveUndo,
        onNavigateToMessageDetails = onNavigateToMessageDetails,
        onNavigateToForward = onNavigateToForward,
        onCloseConversation = onCloseConversation,
    )

    if (offersArchiveUndo) {
        ConversationArchiveUndoEffect(
            screenModel = screenModel,
            snackbarHostState = snackbarHostState,
        )
    }

    if (offersUnarchiveUndo) {
        ConversationUnarchiveUndoEffect(
            screenModel = screenModel,
            snackbarHostState = snackbarHostState,
        )
    }

    ConversationScreenEffects(
        screenModel = screenModel,
        snackbarHostState = snackbarHostState,
        hostBoundsState = hostBoundsState,
        onNavigateToVCardDetail = onNavigateToVCardDetail,
        onNavigateToPhotoViewer = onNavigateToPhotoViewer,
        onNavigateToAddContact = onNavigateToAddContact,
    )
}

@Composable
private fun ConversationScreenNavEventEffect(
    screenModel: ConversationScreenModel,
    offersArchiveUndo: Boolean,
    offersUnarchiveUndo: Boolean,
    onNavigateToMessageDetails: (messageId: MessageId) -> Unit,
    onNavigateToForward: (messageId: MessageId) -> Unit,
    onCloseConversation: () -> Unit,
) {
    CollectEvents(events = screenModel.navigationEvents) { event ->
        when (event) {
            ConversationScreenNavEvent.CloseConversation -> onCloseConversation()

            ConversationScreenNavEvent.CloseAfterArchive -> {
                when {
                    offersArchiveUndo -> Unit
                    else -> onCloseConversation()
                }
            }

            ConversationScreenNavEvent.CloseAfterUnarchive -> {
                when {
                    offersUnarchiveUndo -> Unit
                    else -> onCloseConversation()
                }
            }

            is ConversationScreenNavEvent.NavigateToMessageDetails -> {
                onNavigateToMessageDetails(event.messageId)
            }

            is ConversationScreenNavEvent.ForwardMessage -> {
                onNavigateToForward(event.messageId)
            }
        }
    }
}

// Without an inbox to return to, archiving keeps the conversation open and offers Undo here.
@Composable
private fun ConversationArchiveUndoEffect(
    screenModel: ConversationScreenModel,
    snackbarHostState: SnackbarHostState,
) {
    val resources = LocalResources.current

    CollectEvents(events = screenModel.archivedConversations) { archivedConversation ->
        val undoClicked = snackbarHostState.showUndoSnackbar(
            message = resources.getString(R.string.archived_toast_message, 1),
            undoLabel = resources.getString(R.string.snack_bar_undo),
        )

        if (undoClicked) {
            screenModel.onUndoArchiveClick(archivedConversation = archivedConversation)
        }
    }
}

@Composable
private fun ConversationUnarchiveUndoEffect(
    screenModel: ConversationScreenModel,
    snackbarHostState: SnackbarHostState,
) {
    val resources = LocalResources.current

    CollectEvents(events = screenModel.unarchivedConversationIds) { conversationId ->
        val undoClicked = snackbarHostState.showUndoSnackbar(
            message = resources.getString(R.string.unarchived_toast_message, 1),
            undoLabel = resources.getString(R.string.snack_bar_undo),
        )

        if (undoClicked) {
            screenModel.onUndoUnarchiveClick(conversationId = conversationId)
        }
    }
}

private suspend fun SnackbarHostState.showUndoSnackbar(
    message: String,
    undoLabel: String,
): Boolean {
    currentSnackbarData?.dismiss()

    return showActionSnackbar(
        message = message,
        actionLabel = undoLabel,
    )
}

@Composable
private fun ConversationPendingLaunchEffects(
    conversationId: ConversationId?,
    pendingLaunchPayload: ConversationPendingLaunchPayload,
    screenModel: ConversationScreenModel,
    onPendingDraftConsumed: () -> Unit,
    onPendingSelfParticipantIdConsumed: () -> Unit,
    onPendingStartupAttachmentConsumed: () -> Unit,
) {
    val pendingDraft = pendingLaunchPayload.draft
    val pendingSelfParticipantId = pendingLaunchPayload.selfParticipantId
    val pendingStartupAttachment = pendingLaunchPayload.startupAttachment

    LaunchedEffect(conversationId, screenModel) {
        screenModel.onConversationIdChanged(
            conversationId = conversationId,
            targetMessageId = pendingLaunchPayload.scrollMessageId,
        )
    }

    LaunchedEffect(conversationId, pendingDraft, screenModel) {
        if (conversationId != null && pendingDraft != null) {
            screenModel.onSeedDraft(
                conversationId = conversationId,
                draft = pendingDraft,
            )
            onPendingDraftConsumed()
        }
    }

    LaunchedEffect(
        conversationId,
        pendingSelfParticipantId,
        screenModel,
    ) {
        if (
            conversationId != null &&
            pendingSelfParticipantId != null
        ) {
            screenModel.onSimSelected(selfParticipantId = pendingSelfParticipantId)
            onPendingSelfParticipantIdConsumed()
        }
    }

    LaunchedEffect(
        conversationId,
        pendingStartupAttachment,
        screenModel,
    ) {
        if (
            conversationId != null &&
            pendingStartupAttachment != null
        ) {
            screenModel.onOpenStartupAttachment(
                conversationId = conversationId,
                startupAttachment = pendingStartupAttachment,
            )
            onPendingStartupAttachmentConsumed()
        }
    }
}

@Composable
private fun ConversationScreenLifecycleEffects(
    cancelIncomingNotification: Boolean,
    screenModel: ConversationScreenModel,
) {
    LifecycleResumeEffect(screenModel, cancelIncomingNotification) {
        screenModel.onScreenForegrounded(cancelNotification = cancelIncomingNotification)
        onPauseOrDispose { screenModel.onScreenBackgrounded() }
    }

    // Also runs when the screen leaves composition while the activity stays started,
    // such as when another screen is pushed on top of the conversation
    LifecycleStartEffect(screenModel) {
        onStopOrDispose { screenModel.onScreenStopped() }
    }
}

@Composable
internal fun ConversationScreenSurface(
    modifier: Modifier,
    conversationId: ConversationId?,
    scaffoldUiState: ConversationScreenScaffoldUiState,
    composerUiState: () -> ConversationComposerUiState,
    mediaPickerOverlayUiState: ConversationMediaPickerOverlayUiState,
    mediaPickerState: ConversationMediaPickerState,
    snackbarHostState: SnackbarHostState,
    messageFieldFocusRequester: FocusRequester,
    pendingScrollMessageId: MessageId?,
    onPendingScrollMessageIdConsumed: () -> Unit,
    onAddPeopleClick: () -> Unit,
    onConversationDetailsClick: () -> Unit,
    onNavigateBack: () -> Unit,
    onHostBoundsChanged: (ComposeRect) -> Unit,
    onOpenContactPicker: () -> Unit,
    onAudioRecordingStartRequest: () -> Unit,
    onLockedAudioRecordingStartRequest: () -> Unit,
    screenModel: ConversationScreenModel,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { coordinates ->
                onHostBoundsChanged(coordinates.boundsInWindow())
            },
    ) {
        ConversationScreenScaffold(
            modifier = Modifier.fillMaxSize(),
            conversationId = conversationId,
            uiState = scaffoldUiState,
            composerUiState = composerUiState,
            snackbarHostState = snackbarHostState,
            isMediaPickerOpen = mediaPickerState.isOpen,
            messageFieldFocusRequester = messageFieldFocusRequester,
            pendingScrollMessageId = pendingScrollMessageId,
            onPendingScrollMessageIdConsumed = onPendingScrollMessageIdConsumed,
            onAddPeopleClick = onAddPeopleClick,
            onConversationDetailsClick = onConversationDetailsClick,
            onNavigateBack = onNavigateBack,
            onOpenContactPicker = onOpenContactPicker,
            onOpenMediaPicker = mediaPickerState::open,
            onAudioRecordingStartRequest = onAudioRecordingStartRequest,
            onLockedAudioRecordingStartRequest = onLockedAudioRecordingStartRequest,
            screenModel = screenModel,
        )

        // "Call requires version 15 of the U Extensions SDK" is OK in this case: all GrapheneOS
        // users will have this version
        ConversationMediaPickerOverlayHost(
            modifier = Modifier.fillMaxSize(),
            uiState = mediaPickerOverlayUiState,
            state = mediaPickerState,
            messageFieldFocusRequester = messageFieldFocusRequester,
            screenModel = screenModel,
        )
    }
}

@RequiresExtension(extension = Build.VERSION_CODES.UPSIDE_DOWN_CAKE, version = 15)
@Composable
private fun ConversationMediaPickerOverlayHost(
    modifier: Modifier,
    uiState: ConversationMediaPickerOverlayUiState,
    state: ConversationMediaPickerState,
    messageFieldFocusRequester: FocusRequester,
    screenModel: ConversationScreenModel,
) {
    ConversationMediaPickerOverlay(
        modifier = modifier,
        state = state,
        attachments = uiState.attachments,
        conversationTitle = uiState.conversationTitle,
        isSendActionEnabled = uiState.isSendActionEnabled,
        messageFieldFocusRequester = messageFieldFocusRequester,
        onAttachmentPreviewClick = { attachment ->
            screenModel.onAttachmentClicked(attachment = attachment)
        },
        onAttachmentCaptionChange = screenModel::onUpdateAttachmentCaption,
        onAttachmentRemove = screenModel::onRemoveResolvedAttachment,
        photoPickerSourceContentUriByAttachmentContentUri =
            uiState.photoPickerSourceContentUriByAttachmentContentUri,
        onPhotoPickerMediaSelected = screenModel::onPhotoPickerMediaSelected,
        onPhotoPickerMediaDeselected = screenModel::onPhotoPickerMediaDeselected,
        onAttachmentStartRequest = screenModel::tryStartAddingAttachment,
        onCapturedMediaReady = screenModel::onCapturedMediaReady,
        onSendClick = screenModel::onSendClick,
    )
}

private fun startAudioRecording(
    screenModel: ConversationScreenModel,
    startMode: AudioRecordingStartMode,
) {
    screenModel.onAudioRecordingStart(
        isLocked = startMode == AudioRecordingStartMode.Locked,
    )
}
