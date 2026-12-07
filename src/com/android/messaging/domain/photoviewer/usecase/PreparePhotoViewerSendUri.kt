package com.android.messaging.domain.photoviewer.usecase

import android.net.Uri
import com.android.messaging.data.extension.isMessageAttachmentUri
import com.android.messaging.util.LogUtil
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf

internal interface PreparePhotoViewerSendUri {
    operator fun invoke(uri: Uri): Flow<Uri>
}

internal class PreparePhotoViewerSendUriImpl @Inject constructor() : PreparePhotoViewerSendUri {

    override fun invoke(uri: Uri): Flow<Uri> {
        return when {
            uri.isMessageAttachmentUri() -> flowOf(uri)

            else -> {
                LogUtil.w(TAG, "Refusing to send a photo whose URI is not a message attachment")
                emptyFlow()
            }
        }
    }

    private companion object {
        private const val TAG = "PhotoViewerSendUri"
    }
}
