package com.android.messaging.ui.common.components.attachment

import android.graphics.Bitmap
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.graphics.createBitmap
import androidx.core.net.toUri
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.annotation.DelicateCoilApi
import com.android.common.test.helpers.targetContext
import com.android.messaging.testutil.TEST_WAIT_TIMEOUT_MILLIS
import com.android.messaging.ui.core.AppTheme
import io.mockk.Called
import io.mockk.MockKMatcherScope
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.awaitCancellation
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.GraphicsMode

@OptIn(DelicateCoilApi::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
internal class MediaThumbnailTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private var shownRequest by mutableStateOf<MediaThumbnailRequest?>(value = null)

    @Before
    fun setUp() {
        mockkStatic(::loadMediaThumbnailBitmap)
        coEvery { loadThumbnail(request = VIDEO) } returns createThumbnailBitmap(color = Color.Blue)
        coEvery { loadThumbnail(request = OTHER_VIDEO) } returns
            createThumbnailBitmap(color = Color.Green)

        SingletonImageLoader.setUnsafe(
            imageLoader = ImageLoader.Builder(context = targetContext).build(),
        )
    }

    @After
    fun tearDown() {
        SingletonImageLoader.reset()
        unmockkStatic(::loadMediaThumbnailBitmap)
    }

    @Test
    fun thumbnailScrolledBack_isInTheFirstFrameWithoutAnotherLoad() {
        composeTestRule.setContent {
            AppTheme {
                LazyColumn(
                    modifier = Modifier
                        .size(size = THUMBNAIL_SIZE_DP.dp)
                        .testTag(tag = LIST_TAG),
                ) {
                    item { Thumbnail(request = VIDEO) }
                    items(count = LIST_FILLER_COUNT) {
                        Spacer(modifier = Modifier.size(size = THUMBNAIL_SIZE_DP.dp))
                    }
                }
            }
        }
        waitUntilThumbnailIs(color = Color.Blue)

        composeTestRule.onNodeWithTag(LIST_TAG).performScrollToIndex(index = LIST_FILLER_COUNT)
        composeTestRule.onNodeWithTag(THUMBNAIL_TAG).assertDoesNotExist()
        composeTestRule.mainClock.autoAdvance = false
        composeTestRule.onNodeWithTag(LIST_TAG).performScrollToIndex(index = 0)
        composeTestRule.mainClock.advanceTimeByFrame()

        assertEquals(Color.Blue, thumbnailColor())
        coVerify(exactly = 1) { loadThumbnail(request = VIDEO) }
    }

    @Test
    fun thumbnailLoadedForTheFirstTime_fadesIn() {
        composeTestRule.mainClock.autoAdvance = false
        setThumbnailContent()

        showThumbnail(request = VIDEO)
        val frameColors = recordFramesUntilThumbnailIs(color = Color.Blue)

        assertEquals(PLACEHOLDER_COLOR, frameColors.first())
        assertTrue(
            "frames $frameColors",
            frameColors.any { color -> color != PLACEHOLDER_COLOR && color != Color.Blue },
        )
    }

    @Test
    fun failedThumbnail_isLoadedAgainWhenItComesBack() {
        coEvery { loadThumbnail(request = VIDEO) } returnsMany
            listOf(null, createThumbnailBitmap(color = Color.Blue))
        setThumbnailContent()

        showThumbnail(request = VIDEO)
        coVerify(timeout = TEST_WAIT_TIMEOUT_MILLIS) { loadThumbnail(request = VIDEO) }
        showThumbnail(request = null)
        showThumbnail(request = VIDEO)

        waitUntilThumbnailIs(color = Color.Blue)
    }

    @Test
    fun differentRequests_showTheirOwnThumbnails() {
        setThumbnailContent()
        showThumbnail(request = VIDEO)
        waitUntilThumbnailIs(color = Color.Blue)

        val differentRequests = listOf(
            VIDEO.copy(contentUri = OTHER_VIDEO.contentUri),
            VIDEO.copy(contentType = "video/3gpp"),
            VIDEO.copy(size = IntSize(width = 36, height = 64)),
            VIDEO.copy(softenBitmap = true),
        )
        differentRequests.forEach { differentRequest ->
            coEvery { loadThumbnail(request = differentRequest) } returns
                createThumbnailBitmap(color = Color.Green)

            showThumbnail(request = differentRequest)
            waitUntilThumbnailIs(color = Color.Green)
            showThumbnail(request = VIDEO)
            waitUntilThumbnailIs(color = Color.Blue)
        }

        coVerify(exactly = 1) { loadThumbnail(request = VIDEO) }
    }

    @Test
    fun changedRequest_keepsThePreviousThumbnailUntilItsOwnIsLoaded() {
        val pendingBitmap = CompletableDeferred<Bitmap?>()
        coEvery { loadThumbnail(request = OTHER_VIDEO) } coAnswers { pendingBitmap.await() }
        setThumbnailContent()
        showThumbnail(request = VIDEO)
        waitUntilThumbnailIs(color = Color.Blue)

        composeTestRule.mainClock.autoAdvance = false
        showThumbnail(request = OTHER_VIDEO)
        val colorsWhileLoading = List(FRAMES_BEYOND_FADE) { nextFrameColor() }
        pendingBitmap.complete(createThumbnailBitmap(color = Color.Green))
        val colorsUntilLoaded = recordFramesUntilThumbnailIs(color = Color.Green)
        val otherColors = colorsUntilLoaded - setOf(Color.Blue, Color.Green)

        assertEquals(setOf(Color.Blue), colorsWhileLoading.toSet())
        assertEquals(emptyList<Color>(), otherColors)
    }

    @Test
    fun changedRequest_showsACachedThumbnailInTheNextFrame() {
        val pendingVideo = VIDEO.copy(contentUri = "content://mms/part/3".toUri())
        coEvery { loadThumbnail(request = pendingVideo) } coAnswers { awaitCancellation() }
        setThumbnailContent()
        showThumbnail(request = VIDEO)
        waitUntilThumbnailIs(color = Color.Blue)

        val colorsByPreviousRequest = mapOf(
            pendingVideo to PLACEHOLDER_COLOR,
            OTHER_VIDEO to Color.Green,
        )
        colorsByPreviousRequest.forEach { (previousRequest, previousColor) ->
            composeTestRule.mainClock.autoAdvance = true
            showThumbnail(request = null)
            showThumbnail(request = previousRequest)
            waitUntilThumbnailIs(color = previousColor)

            composeTestRule.mainClock.autoAdvance = false
            showThumbnail(request = VIDEO)

            assertEquals(Color.Blue, nextFrameColor())
        }
        coVerify(exactly = 1) { loadThumbnail(request = VIDEO) }
    }

    @Test
    fun changedRequestThatFails_removesThePreviousThumbnail() {
        coEvery { loadThumbnail(request = OTHER_VIDEO) } returns null
        setThumbnailContent()
        showThumbnail(request = VIDEO)
        waitUntilThumbnailIs(color = Color.Blue)

        showThumbnail(request = OTHER_VIDEO)

        waitUntilThumbnailIs(color = PLACEHOLDER_COLOR)
    }

    @Test
    fun thumbnailThatLeaves_stopsLoading() {
        val loadStarted = CompletableDeferred<Unit>()
        val loadStopped = CompletableDeferred<Unit>()
        coEvery { loadThumbnail(request = VIDEO) } coAnswers {
            try {
                loadStarted.complete(Unit)
                awaitCancellation()
            } finally {
                loadStopped.complete(Unit)
            }
        }
        setThumbnailContent()

        showThumbnail(request = VIDEO)
        composeTestRule.waitUntil(timeoutMillis = TEST_WAIT_TIMEOUT_MILLIS) {
            loadStarted.isCompleted
        }
        showThumbnail(request = null)

        composeTestRule.waitUntil(timeoutMillis = TEST_WAIT_TIMEOUT_MILLIS) {
            loadStopped.isCompleted
        }
    }

    @Test
    fun preview_showsTheThumbnailWithoutAnImageLoader() {
        val imageLoaderFactory = mockk<SingletonImageLoader.Factory>()
        SingletonImageLoader.setUnsafe(factory = imageLoaderFactory)
        setThumbnailContent(isPreview = true)

        showThumbnail(request = VIDEO)

        waitUntilThumbnailIs(color = Color.Blue)
        verify { imageLoaderFactory wasNot Called }
    }

    private fun setThumbnailContent(isPreview: Boolean = false) {
        composeTestRule.setContent {
            CompositionLocalProvider(LocalInspectionMode provides isPreview) {
                AppTheme {
                    shownRequest?.let { request ->
                        Thumbnail(request = request)
                    }
                }
            }
        }
    }

    @Composable
    private fun Thumbnail(request: MediaThumbnailRequest) {
        MediaThumbnail(
            modifier = Modifier
                .size(size = THUMBNAIL_SIZE_DP.dp)
                .testTag(tag = THUMBNAIL_TAG),
            contentUri = request.contentUri.toString(),
            contentType = request.contentType,
            size = request.size,
            backgroundColor = PLACEHOLDER_COLOR,
            softenBitmap = request.softenBitmap,
        )
    }

    private fun showThumbnail(request: MediaThumbnailRequest?) {
        composeTestRule.runOnIdle { shownRequest = request }
        composeTestRule.waitForIdle()
    }

    private fun waitUntilThumbnailIs(color: Color) {
        composeTestRule.waitUntil(timeoutMillis = TEST_WAIT_TIMEOUT_MILLIS) {
            thumbnailColor() == color
        }
    }

    private fun recordFramesUntilThumbnailIs(color: Color): List<Color> {
        val frameColors = mutableListOf<Color>()
        composeTestRule.waitUntil(timeoutMillis = TEST_WAIT_TIMEOUT_MILLIS) {
            frameColors += nextFrameColor()
            frameColors.last() == color
        }

        return frameColors
    }

    private fun nextFrameColor(): Color {
        composeTestRule.mainClock.advanceTimeByFrame()
        return thumbnailColor()
    }

    private fun thumbnailColor(): Color {
        val pixels = composeTestRule
            .onNodeWithTag(testTag = THUMBNAIL_TAG)
            .captureToImage()
            .toPixelMap()

        return pixels[pixels.width / 2, pixels.height / 2]
    }

    private suspend fun MockKMatcherScope.loadThumbnail(request: MediaThumbnailRequest): Bitmap? {
        return loadMediaThumbnailBitmap(
            contentResolver = any(),
            contentUri = request.contentUri,
            contentType = request.contentType,
            size = request.size,
            softenBitmap = request.softenBitmap,
        )
    }

    private fun createThumbnailBitmap(color: Color): Bitmap {
        return createBitmap(width = VIDEO.size.width, height = VIDEO.size.height).apply {
            eraseColor(color.toArgb())
        }
    }

    private companion object {
        private const val FRAMES_BEYOND_FADE = 10
        private const val LIST_FILLER_COUNT = 10
        private const val LIST_TAG = "thumbnail-list"
        private const val THUMBNAIL_SIZE_DP = 48
        private const val THUMBNAIL_TAG = "media-thumbnail"
        private val PLACEHOLDER_COLOR = Color.Red
        private val VIDEO = MediaThumbnailRequest(
            contentUri = "content://mms/part/1".toUri(),
            contentType = "video/mp4",
            size = IntSize(width = 64, height = 36),
            softenBitmap = false,
        )
        private val OTHER_VIDEO = VIDEO.copy(contentUri = "content://mms/part/2".toUri())
    }
}
