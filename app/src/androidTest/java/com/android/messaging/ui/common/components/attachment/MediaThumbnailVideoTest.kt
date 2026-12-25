package com.android.messaging.ui.common.components.attachment

import android.net.Uri
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.test.platform.app.InstrumentationRegistry
import com.android.common.test.helpers.targetContext
import com.android.messaging.ui.core.AppTheme
import com.android.messaging.util.ContentType
import java.io.File
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

internal class MediaThumbnailVideoTest {

    @get:Rule
    val composeRule = createComposeRule()

    private lateinit var videoFile: File

    @Before
    fun setUp() {
        videoFile = File.createTempFile("media_thumbnail", ".mp4", targetContext.cacheDir)

        val testAssets = InstrumentationRegistry.getInstrumentation().context.assets
        testAssets.open(WHITE_VIDEO_ASSET_PATH).use { asset ->
            videoFile.outputStream().use { output -> asset.copyTo(output) }
        }
    }

    @After
    fun tearDown() {
        videoFile.delete()
    }

    @Test
    fun videoScrolledBack_isInTheFirstFrameThoughItsFileIsGone() {
        setListWithVideoOnTop()
        composeRule.waitUntil(timeoutMillis = VIDEO_LOAD_TIMEOUT_MILLIS) { isVideoFrameShown() }

        composeRule.onNodeWithTag(LIST_TAG).performScrollToIndex(index = LIST_FILLER_COUNT)
        composeRule.onNodeWithTag(THUMBNAIL_TAG).assertDoesNotExist()
        assertTrue(videoFile.delete())
        composeRule.mainClock.autoAdvance = false
        composeRule.onNodeWithTag(LIST_TAG).performScrollToIndex(index = 0)
        composeRule.mainClock.advanceTimeByFrame()

        assertTrue(isVideoFrameShown())
    }

    private fun setListWithVideoOnTop() {
        val contentUri = Uri.fromFile(videoFile).toString()

        composeRule.setContent {
            AppTheme {
                LazyColumn(
                    modifier = Modifier
                        .size(size = THUMBNAIL_SIZE_DP.dp)
                        .testTag(tag = LIST_TAG),
                ) {
                    item {
                        MediaThumbnail(
                            modifier = Modifier
                                .size(size = THUMBNAIL_SIZE_DP.dp)
                                .testTag(tag = THUMBNAIL_TAG),
                            contentUri = contentUri,
                            contentType = ContentType.VIDEO_MP4,
                            size = IntSize(width = 160, height = 90),
                            backgroundColor = Color.Red,
                        )
                    }
                    items(count = LIST_FILLER_COUNT) {
                        Spacer(modifier = Modifier.size(size = THUMBNAIL_SIZE_DP.dp))
                    }
                }
            }
        }
    }

    private fun isVideoFrameShown(): Boolean {
        val pixels = composeRule
            .onNodeWithTag(testTag = THUMBNAIL_TAG)
            .captureToImage()
            .toPixelMap()
        val centerColor = pixels[pixels.width / 2, pixels.height / 2]

        // The video is white, while the placeholder has no green
        return centerColor.green > MINIMUM_VIDEO_GREEN
    }

    private companion object {
        private const val LIST_FILLER_COUNT = 10
        private const val LIST_TAG = "thumbnail-list"
        private const val MINIMUM_VIDEO_GREEN = 0.95f
        private const val THUMBNAIL_SIZE_DP = 48
        private const val THUMBNAIL_TAG = "media-thumbnail"
        private const val VIDEO_LOAD_TIMEOUT_MILLIS = 10_000L
        private const val WHITE_VIDEO_ASSET_PATH = "media_thumbnail/white_320x180.mp4"
    }
}
