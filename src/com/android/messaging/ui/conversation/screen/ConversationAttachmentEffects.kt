package com.android.messaging.ui.conversation.screen

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.State
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.geometry.Rect as ComposeRect
import androidx.core.net.toUri
import com.android.messaging.R
import com.android.messaging.data.extension.isMessageAttachmentUri
import com.android.messaging.ui.common.components.attachment.openAttachmentPreview
import com.android.messaging.ui.conversation.screen.model.ConversationScreenEffect
import com.android.messaging.ui.photoviewer.model.PhotoViewerLaunchRequest
import com.android.messaging.ui.photoviewer.model.PhotoViewerSourceBounds
import com.android.messaging.util.ContentType
import com.android.messaging.util.LogUtil
import com.android.messaging.util.UiUtils
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first

private const val LOG_TAG = "ConversationAttachmentFx"

internal suspend fun openAttachmentPreviewEffect(
    context: Context,
    hostBoundsState: State<ComposeRect?>,
    effect: ConversationScreenEffect.OpenAttachmentPreview,
    onNavigateToPhotoViewer: (PhotoViewerLaunchRequest) -> Unit,
) {
    val imageCollectionUri = effect.imageCollectionUri
    val isPhotoViewerAttachment = ContentType.isImageType(effect.contentType) &&
        imageCollectionUri != null

    if (!isPhotoViewerAttachment) {
        openAttachmentPreview(
            context = context,
            contentUri = effect.contentUri,
            contentType = effect.contentType,
        )

        return
    }

    val hostBounds = hostBoundsState.value ?: snapshotFlow { hostBoundsState.value }
        .filterNotNull()
        .first()

    onNavigateToPhotoViewer(
        PhotoViewerLaunchRequest(
            initialPhotoUri = effect.contentUri,
            photosUri = imageCollectionUri,
            sourceBounds = hostBounds.toPhotoViewerSourceBounds(),
            initialPartId = effect.initialPartId,
        ),
    )
}

private fun ComposeRect.toPhotoViewerSourceBounds(): PhotoViewerSourceBounds {
    return PhotoViewerSourceBounds(
        left = left.roundToInt(),
        top = top.roundToInt(),
        right = right.roundToInt(),
        bottom = bottom.roundToInt(),
    )
}

internal fun openShareSheet(
    context: Context,
    attachmentContentType: String?,
    attachmentContentUri: String?,
    text: String?,
) {
    val hasAttachment = !attachmentContentType.isNullOrBlank() &&
        !attachmentContentUri.isNullOrBlank()
    val attachmentUri = attachmentContentUri
        ?.takeIf { hasAttachment }
        ?.toUri()

    if (attachmentUri != null && !attachmentUri.isMessageAttachmentUri()) {
        LogUtil.w(LOG_TAG, "Refusing to share a URI that is not a message attachment")
        UiUtils.showToastAtBottom(R.string.activity_not_found_message)
        return
    }

    val shareIntent = Intent(Intent.ACTION_SEND)
    when (attachmentUri) {
        null -> {
            shareIntent.putExtra(Intent.EXTRA_TEXT, text.orEmpty())
            shareIntent.setType("text/plain")
        }

        else -> {
            shareIntent.putExtra(Intent.EXTRA_STREAM, attachmentUri)
            shareIntent.setType(attachmentContentType)
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }

    context.startActivity(
        Intent.createChooser(
            shareIntent,
            context.getText(R.string.action_share),
        ),
    )
}
