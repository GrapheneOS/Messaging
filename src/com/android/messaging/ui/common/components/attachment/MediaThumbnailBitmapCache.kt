package com.android.messaging.ui.common.components.attachment

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.ui.unit.IntSize
import coil3.BitmapImage
import coil3.ImageLoader
import coil3.memory.MemoryCache
import coil3.request.ImageRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val CONTENT_TYPE_KEY_EXTRA = "contentType"
private const val SIZE_KEY_EXTRA = "size"
private const val SOFTEN_BITMAP_KEY_EXTRA = "softenBitmap"

internal data class MediaThumbnailRequest(
    val contentUri: Uri,
    val contentType: String,
    val size: IntSize,
    val softenBitmap: Boolean,
)

/**
 * Keeps the bitmaps of [loadMediaThumbnailBitmap] in the memory cache of Coil's [imageLoader], so
 * that they share its size limit and are dropped with its images under memory pressure. Without an
 * [imageLoader], as in previews, nothing is kept.
 */
internal class MediaThumbnailBitmapCache(
    private val context: Context,
    private val imageLoader: ImageLoader?,
) {
    fun get(request: MediaThumbnailRequest): Bitmap? {
        val cachedImage = imageLoader
            ?.memoryCache
            ?.get(key = request.toCacheKey())
            ?.image

        return (cachedImage as? BitmapImage)?.bitmap
    }

    /** Doesn't remember a failed load, as the file may become readable later. */
    suspend fun getOrLoad(request: MediaThumbnailRequest): Bitmap? {
        return withContext(context = Dispatchers.IO) {
            get(request = request) ?: loadMediaThumbnailBitmap(
                contentResolver = context.contentResolver,
                contentUri = request.contentUri,
                contentType = request.contentType,
                size = request.size,
                softenBitmap = request.softenBitmap,
            )?.also { bitmap ->
                put(request = request, bitmap = bitmap)
            }
        }
    }

    // Coil listens for memory pressure only once it has executed a request, so a bitmap written to
    // the memory cache directly could stay there for as long as the app is in the background.
    private suspend fun put(request: MediaThumbnailRequest, bitmap: Bitmap) {
        val imageRequest = ImageRequest.Builder(context)
            .data(bitmap)
            .memoryCacheKey(request.toCacheKey())
            .build()

        imageLoader?.execute(imageRequest)
    }
}

private fun MediaThumbnailRequest.toCacheKey(): MemoryCache.Key {
    return MemoryCache.Key(
        key = contentUri.toString(),
        extras = mapOf(
            CONTENT_TYPE_KEY_EXTRA to contentType,
            SIZE_KEY_EXTRA to size.toString(),
            SOFTEN_BITMAP_KEY_EXTRA to softenBitmap.toString(),
        ),
    )
}
