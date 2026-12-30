package com.android.messaging.ui.common.components.attachment

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil3.SingletonImageLoader
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.android.messaging.ui.core.MessagingPreviewColumn
import com.android.messaging.util.ContentType

private const val THUMBNAIL_FADE_IN_DURATION_MILLIS = 90

@Composable
internal fun MediaThumbnail(
    modifier: Modifier = Modifier,
    contentUri: String,
    contentType: String,
    size: IntSize,
    contentScale: ContentScale = ContentScale.Crop,
    crossfadeEnabled: Boolean = true,
    backgroundColor: Color = Color.Unspecified,
    useBitmapLoader: Boolean = false,
    softenBitmap: Boolean = false,
) {
    val context = LocalContext.current

    val contentUriAsUri = rememberContentUri(contentUri = contentUri)
    val normalizedSize = remember(size) {
        size.sanitized()
    }

    val resolvedBackgroundColor = resolveBackgroundColor(backgroundColor = backgroundColor)

    val shouldUseCoilImageLoader = shouldUseCoilImageLoader(
        contentType = contentType,
        useBitmapLoader = useBitmapLoader,
    )
    // Previews and screenshot tests draw a single frame, so a fade-in would leave the thumbnail invisible.
    val shouldCrossfade = crossfadeEnabled && !LocalInspectionMode.current

    when {
        shouldUseCoilImageLoader -> {
            CoilThumbnail(
                modifier = modifier,
                context = context,
                contentUri = contentUriAsUri,
                size = normalizedSize,
                contentScale = contentScale,
                crossfadeEnabled = shouldCrossfade,
            )
        }

        else -> {
            BitmapThumbnail(
                modifier = modifier,
                contentUri = contentUriAsUri,
                contentType = contentType,
                size = normalizedSize,
                contentScale = contentScale,
                crossfadeEnabled = shouldCrossfade,
                backgroundColor = resolvedBackgroundColor,
                softenBitmap = softenBitmap,
                useBitmapLoader = useBitmapLoader,
            )
        }
    }
}

@Composable
private fun rememberMediaThumbnailBitmap(request: MediaThumbnailRequest): Bitmap? {
    val bitmapCache = rememberMediaThumbnailBitmapCache()
    val cachedBitmap = remember(request) {
        bitmapCache.get(request = request)
    }

    val loadedBitmap by produceState(initialValue = cachedBitmap, request) {
        value = cachedBitmap ?: bitmapCache.getOrLoad(request = request)
    }

    // When the request changes, loadedBitmap is the previous thumbnail until the new one is loaded
    return cachedBitmap ?: loadedBitmap
}

@Composable
internal fun rememberMediaThumbnailBitmapCache(): MediaThumbnailBitmapCache {
    val context = LocalContext.current
    val isInspectionMode = LocalInspectionMode.current

    return remember(context, isInspectionMode) {
        MediaThumbnailBitmapCache(
            context = context,
            imageLoader = when {
                isInspectionMode -> null
                else -> SingletonImageLoader.get(context = context)
            },
        )
    }
}

@Composable
private fun BitmapThumbnail(
    modifier: Modifier,
    contentUri: Uri,
    contentType: String,
    size: IntSize,
    contentScale: ContentScale,
    crossfadeEnabled: Boolean,
    backgroundColor: Color,
    softenBitmap: Boolean,
    useBitmapLoader: Boolean,
) {
    val request = MediaThumbnailRequest(
        contentUri = contentUri,
        contentType = contentType,
        size = size,
        softenBitmap = softenBitmap,
    )
    val bitmap = rememberMediaThumbnailBitmap(request = request)
    // Each request starts with a new alpha, so that a cached thumbnail never fades in
    val bitmapAlpha = key(request) {
        rememberThumbnailAlpha(
            crossfadeEnabled = crossfadeEnabled,
            isLoaded = bitmap != null,
            animationLabel = "mediaThumbnailBitmapAlpha",
        )
    }
    val filterQuality = resolveBitmapFilterQuality(useBitmapLoader = useBitmapLoader)

    Box(modifier = modifier) {
        ThumbnailPlaceholder(
            modifier = Modifier.fillMaxSize(),
            backgroundColor = backgroundColor,
        )

        if (bitmap != null) {
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = null,
                contentScale = contentScale,
                filterQuality = filterQuality,
                modifier = Modifier
                    .fillMaxSize()
                    .thumbnailAlpha(alpha = bitmapAlpha),
            )
        }
    }
}

@Composable
private fun CoilThumbnail(
    modifier: Modifier,
    context: Context,
    contentUri: Uri,
    size: IntSize,
    contentScale: ContentScale,
    crossfadeEnabled: Boolean,
) {
    val imageRequest = remember(
        context,
        contentUri,
        size,
    ) {
        ImageRequest.Builder(context)
            .data(contentUri)
            .size(width = size.width, height = size.height)
            .build()
    }

    val isImageLoaded = remember(contentUri, size, crossfadeEnabled) {
        mutableStateOf(value = !crossfadeEnabled)
    }

    val visibilityAlpha = rememberThumbnailAlpha(
        crossfadeEnabled = crossfadeEnabled,
        isLoaded = isImageLoaded.value,
        animationLabel = "mediaThumbnailImageAlpha",
    )

    AsyncImage(
        model = imageRequest,
        contentDescription = null,
        contentScale = contentScale,
        filterQuality = FilterQuality.Low,
        modifier = modifier.thumbnailAlpha(alpha = visibilityAlpha),
        onError = {
            isImageLoaded.value = true
        },
        onSuccess = {
            isImageLoaded.value = true
        },
    )
}

@Composable
private fun ThumbnailPlaceholder(
    modifier: Modifier,
    backgroundColor: Color,
) {
    Surface(
        modifier = modifier,
        color = backgroundColor,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
        }
    }
}

@Composable
private fun rememberContentUri(
    contentUri: String,
): Uri {
    return remember(contentUri) {
        contentUri.toUri()
    }
}

@Composable
private fun rememberThumbnailAlpha(
    crossfadeEnabled: Boolean,
    isLoaded: Boolean,
    animationLabel: String,
): State<Float> {
    val targetAlpha = when {
        !crossfadeEnabled || isLoaded -> 1f
        else -> 0f
    }

    return animateFloatAsState(
        targetValue = targetAlpha,
        animationSpec = tween(durationMillis = THUMBNAIL_FADE_IN_DURATION_MILLIS),
        label = animationLabel,
    )
}

/** Read while drawing, so the fade does not recompose the thumbnail on every frame. */
private fun Modifier.thumbnailAlpha(alpha: State<Float>): Modifier {
    return graphicsLayer {
        this.alpha = alpha.value
        clip = true
    }
}

@Composable
private fun resolveBackgroundColor(
    backgroundColor: Color,
): Color {
    return when {
        backgroundColor != Color.Unspecified -> backgroundColor
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
}

private fun shouldUseCoilImageLoader(
    contentType: String,
    useBitmapLoader: Boolean,
): Boolean {
    return ContentType.isImageType(contentType) && !useBitmapLoader
}

private fun resolveBitmapFilterQuality(useBitmapLoader: Boolean): FilterQuality {
    return when {
        useBitmapLoader -> FilterQuality.Medium
        else -> FilterQuality.Low
    }
}

@PreviewLightDark
@Composable
private fun MediaThumbnailPreview() {
    MessagingPreviewColumn {
        Row(horizontalArrangement = Arrangement.spacedBy(space = 12.dp)) {
            MediaThumbnail(
                modifier = Modifier.size(size = 88.dp),
                contentUri = "content://com.android.messaging.preview/image.jpg",
                contentType = "image/jpeg",
                size = IntSize(width = 256, height = 256),
                useBitmapLoader = true,
            )
            MediaThumbnail(
                modifier = Modifier.size(size = 88.dp),
                contentUri = "content://com.android.messaging.preview/video.mp4",
                contentType = "video/mp4",
                size = IntSize(width = 256, height = 256),
                backgroundColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )
        }
    }
}
