package com.android.messaging.data.extension

import android.content.ContentResolver
import android.net.Uri
import androidx.core.net.toUri
import com.android.messaging.datamodel.MediaScratchFileProvider

private const val MMS_AUTHORITY = "mms"
private const val MMS_PART_PATH_SEGMENT = "part"
private const val MMS_PART_PATH_SEGMENT_COUNT = 2

/**
 * Whether this URI is a file in the media scratch space or an MMS part. Only these URIs may be
 * handed to another app or copied for one, whatever their source (intent, draft, database).
 */
internal fun Uri.isMessageAttachmentUri(): Boolean {
    return MediaScratchFileProvider.isMediaScratchSpaceUri(this) || isMmsPartUri()
}

internal fun String.isMessageAttachmentUri(): Boolean {
    return toUri().isMessageAttachmentUri()
}

private fun Uri.isMmsPartUri(): Boolean {
    val segments = pathSegments

    return scheme == ContentResolver.SCHEME_CONTENT &&
        authority == MMS_AUTHORITY &&
        segments.size == MMS_PART_PATH_SEGMENT_COUNT &&
        segments[0] == MMS_PART_PATH_SEGMENT &&
        segments[1].isNotEmpty() &&
        segments[1].all { it in '0'..'9' }
}
