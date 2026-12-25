package com.android.messaging.ui.common.components.attachment

import android.content.ComponentCallbacks2
import android.graphics.Bitmap
import androidx.compose.ui.unit.IntSize
import androidx.core.graphics.createBitmap
import androidx.core.net.toUri
import coil3.ImageLoader
import coil3.memory.MemoryCache
import com.android.common.test.helpers.targetContext
import io.mockk.MockKMatcherScope
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

@RunWith(RobolectricTestRunner::class)
internal class MediaThumbnailBitmapCacheTest {

    private lateinit var imageLoader: ImageLoader
    private lateinit var bitmapCache: MediaThumbnailBitmapCache

    @Before
    fun setUp() {
        mockkStatic(::loadMediaThumbnailBitmap)
        coEvery { loadAnyThumbnail() } answers { createThumbnailBitmap() }

        imageLoader = ImageLoader.Builder(context = targetContext).build()
        bitmapCache = MediaThumbnailBitmapCache(
            context = targetContext,
            imageLoader = imageLoader,
        )
    }

    @After
    fun tearDown() {
        imageLoader.shutdown()
        unmockkStatic(::loadMediaThumbnailBitmap)
    }

    @Test
    fun loadedThumbnail_isNotLoadedAgain() {
        runTest {
            val loadedBitmap = bitmapCache.getOrLoad(request = VIDEO_REQUEST)

            assertNotNull(loadedBitmap)
            assertSame(loadedBitmap, bitmapCache.get(request = VIDEO_REQUEST))
            assertSame(loadedBitmap, bitmapCache.getOrLoad(request = VIDEO_REQUEST))
            coVerify(exactly = 1) { loadAnyThumbnail() }
        }
    }

    @Test
    fun loadedThumbnailOfAnotherColorFormat_isKeptWithoutACopy() {
        runTest {
            val thumbnailBitmap = createBitmap(
                width = THUMBNAIL_SIZE.width,
                height = THUMBNAIL_SIZE.height,
                config = Bitmap.Config.RGB_565,
            )
            coEvery { loadAnyThumbnail() } returns thumbnailBitmap

            bitmapCache.getOrLoad(request = VIDEO_REQUEST)

            assertSame(thumbnailBitmap, bitmapCache.get(request = VIDEO_REQUEST))
        }
    }

    @Test
    fun failedLoad_isNotRemembered() {
        runTest {
            val thumbnailBitmap = createThumbnailBitmap()
            coEvery { loadAnyThumbnail() } returnsMany listOf(null, thumbnailBitmap)

            assertNull(bitmapCache.getOrLoad(request = VIDEO_REQUEST))
            assertNull(bitmapCache.get(request = VIDEO_REQUEST))
            assertSame(thumbnailBitmap, bitmapCache.getOrLoad(request = VIDEO_REQUEST))
        }
    }

    @Test
    fun differentRequests_areLoadedAndKeptSeparately() {
        runTest {
            val requests = listOf(
                VIDEO_REQUEST,
                VIDEO_REQUEST.copy(contentUri = "content://mms/part/2".toUri()),
                VIDEO_REQUEST.copy(contentType = "video/3gpp"),
                VIDEO_REQUEST.copy(size = IntSize(width = 36, height = 64)),
                VIDEO_REQUEST.copy(softenBitmap = true),
            )

            val loadedBitmaps = requests.map { request ->
                bitmapCache.getOrLoad(request = request)
            }
            val cachedBitmaps = requests.map { request ->
                bitmapCache.get(request = request)
            }

            assertEquals(requests.size, loadedBitmaps.filterNotNull().distinct().size)
            assertEquals(loadedBitmaps, cachedBitmaps)
        }
    }

    @Test
    fun thumbnails_shareTheSizeLimitOfTheImageLoader() {
        runTest {
            val thumbnailSizeBytes = createThumbnailBitmap().allocationByteCount.toLong()
            val smallImageLoader = ImageLoader.Builder(context = targetContext)
                .memoryCache {
                    MemoryCache.Builder()
                        .maxSizeBytes(size = thumbnailSizeBytes)
                        .weakReferencesEnabled(enable = false)
                        .build()
                }
                .build()
            val smallBitmapCache = MediaThumbnailBitmapCache(
                context = targetContext,
                imageLoader = smallImageLoader,
            )
            val latestRequest = VIDEO_REQUEST.copy(contentUri = "content://mms/part/2".toUri())

            smallBitmapCache.getOrLoad(request = VIDEO_REQUEST)
            smallBitmapCache.getOrLoad(request = latestRequest)

            assertNull(smallBitmapCache.get(request = VIDEO_REQUEST))
            assertNotNull(smallBitmapCache.get(request = latestRequest))
            assertEquals(thumbnailSizeBytes, smallImageLoader.memoryCache?.size)
        }
    }

    @Test
    fun thumbnails_areDroppedInTheBackgroundEvenIfCoilLoadedNothingItself() {
        runTest {
            bitmapCache.getOrLoad(request = VIDEO_REQUEST)

            RuntimeEnvironment
                .getApplication()
                .onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_BACKGROUND)

            assertNull(bitmapCache.get(request = VIDEO_REQUEST))
        }
    }

    @Test
    fun withoutImageLoader_keepsNothing() {
        runTest {
            val uncachedBitmaps = MediaThumbnailBitmapCache(
                context = targetContext,
                imageLoader = null,
            )

            assertNotNull(uncachedBitmaps.getOrLoad(request = VIDEO_REQUEST))
            assertNull(uncachedBitmaps.get(request = VIDEO_REQUEST))
        }
    }

    private suspend fun MockKMatcherScope.loadAnyThumbnail(): Bitmap? {
        return loadMediaThumbnailBitmap(
            contentResolver = any(),
            contentUri = any(),
            contentType = any(),
            size = any(),
            softenBitmap = any(),
        )
    }

    private fun createThumbnailBitmap(): Bitmap {
        return createBitmap(width = THUMBNAIL_SIZE.width, height = THUMBNAIL_SIZE.height)
    }

    private companion object {
        private val THUMBNAIL_SIZE = IntSize(width = 64, height = 36)
        private val VIDEO_REQUEST = MediaThumbnailRequest(
            contentUri = "content://mms/part/1".toUri(),
            contentType = "video/mp4",
            size = THUMBNAIL_SIZE,
            softenBitmap = false,
        )
    }
}
