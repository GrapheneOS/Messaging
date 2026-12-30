package com.android.messaging.ui.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.android.messaging.ui.core.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@GraphicsMode(GraphicsMode.Mode.NATIVE)
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "xhdpi")
internal class PagerIndicatorTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val pageCount = mutableIntStateOf(value = 0)
    private lateinit var colorScheme: ColorScheme

    @Test
    fun withoutASecondPage_showsNothing() {
        setPagerContent(pageCount = 0)
        indicator().assertDoesNotExist()

        pageCount.intValue = 1
        indicator().assertDoesNotExist()
    }

    @Test
    fun anyPageCount_keepsTheHeightAndIsAtMostSevenDotsWide() {
        setPagerContent(pageCount = 2)

        listOf(
            2 to 22.dp,
            7 to 92.dp,
            8 to 92.dp,
            600 to 92.dp,
            3 to 36.dp,
        ).forEach { (count, width) ->
            pageCount.intValue = count

            indicator()
                .assertWidthIsEqualTo(expectedWidth = width)
                .assertHeightIsEqualTo(expectedHeight = 8.dp)
        }
    }

    @Test
    fun sevenPages_marksEachPageInItsOwnPlace() {
        setPagerContent(pageCount = 7)

        (0..6).forEach { page ->
            scrollToPage(page = page)

            assertEquals(List(size = 7) { FULL_DOT_WIDTH }, dotWidths())
            assertEquals(page.toFloat(), currentDotPlace(), PLACE_TOLERANCE)
        }
    }

    @Test
    fun eightPages_shrinksTheDotAtTheEndThatHidesAPage() {
        setPagerContent(pageCount = 8)
        assertEquals(List(size = 6) { FULL_DOT_WIDTH } + SMALL_DOT_WIDTH, dotWidths())
        assertEquals(0f, currentDotPlace(), PLACE_TOLERANCE)

        scrollToPage(page = 7)
        assertEquals(listOf(SMALL_DOT_WIDTH) + List(size = 6) { FULL_DOT_WIDTH }, dotWidths())
        assertEquals(6f, currentDotPlace(), PLACE_TOLERANCE)
    }

    @Test
    fun hundredsOfPages_keepsTheCurrentDotInTheRow() {
        setPagerContent(pageCount = 600)

        listOf(
            0 to 0f,
            2 to 2f,
            3 to 3f,
            300 to 3f,
            596 to 3f,
            598 to 5f,
            599 to 6f,
        ).forEach { (page, place) ->
            scrollToPage(page = page)

            assertEquals("page $page", place, currentDotPlace(), PLACE_TOLERANCE)
        }
    }

    @Test
    fun swipeAmongHundredsOfPages_movesTheDotsWithTheFinger() {
        setPagerContent(pageCount = 600)
        scrollToPage(page = 300)

        pager().performTouchInput {
            down(position = centerRight)
            moveBy(delta = Offset(x = -viewConfiguration.touchSlop, y = 0f))
            moveBy(delta = Offset(x = -width / 4f, y = 0f))
        }
        assertEquals(2.75f, currentDotPlace(), PLACE_TOLERANCE)

        // Past the half, the next page is the current one.
        pager().performTouchInput {
            moveBy(delta = Offset(x = -width / 2f, y = 0f))
        }
        assertEquals(3.25f, currentDotPlace(), PLACE_TOLERANCE)
    }

    @Test
    fun rightToLeft_startsAtTheRight() {
        setPagerContent(pageCount = 600, layoutDirection = LayoutDirection.Rtl)
        assertEquals(listOf(SMALL_DOT_WIDTH) + List(size = 6) { FULL_DOT_WIDTH }, dotWidths())
        assertEquals(6f, currentDotPlace(), PLACE_TOLERANCE)

        scrollToPage(page = 599)
        assertEquals(List(size = 6) { FULL_DOT_WIDTH } + SMALL_DOT_WIDTH, dotWidths())
        assertEquals(0f, currentDotPlace(), PLACE_TOLERANCE)
    }

    @Test
    fun pagerStillOnADeletedLastPage_marksTheNewLastPage() {
        val pagerState = PagerState(currentPage = 7, pageCount = { 8 })

        composeTestRule.setContent {
            AppTheme {
                IndicatorOnBackground(pagerState = pagerState, pageCount = 7)
            }
        }

        assertEquals(6f, currentDotPlace(), PLACE_TOLERANCE)
    }

    private fun setPagerContent(
        pageCount: Int,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
    ) {
        val pageCountState = this.pageCount
        pageCountState.intValue = pageCount

        composeTestRule.setContent {
            CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                AppTheme {
                    Column {
                        val pagerState = rememberPagerState { pageCountState.intValue }

                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier
                                .size(size = PAGER_SIZE)
                                .testTag(tag = PAGER_TEST_TAG),
                        ) {
                            Box(modifier = Modifier.fillMaxSize())
                        }
                        IndicatorOnBackground(
                            pagerState = pagerState,
                            pageCount = pageCountState.intValue,
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun IndicatorOnBackground(pagerState: PagerState, pageCount: Int) {
        colorScheme = MaterialTheme.colorScheme

        Box(modifier = Modifier.background(color = MaterialTheme.colorScheme.surface)) {
            PagerIndicator(
                pagerState = pagerState,
                pageCount = pageCount,
                modifier = Modifier.testTag(tag = INDICATOR_TEST_TAG),
            )
        }
    }

    private fun scrollToPage(page: Int) {
        pager().performScrollToIndex(index = page)
    }

    private fun pager(): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithTag(testTag = PAGER_TEST_TAG)
    }

    private fun indicator(): SemanticsNodeInteraction {
        return composeTestRule.onNodeWithTag(testTag = INDICATOR_TEST_TAG)
    }

    private fun dotWidths(): List<Int> {
        return pixelsThroughTheDots()
            .joinToString(separator = "") { color ->
                when (color) {
                    colorScheme.surface -> " "
                    else -> "o"
                }
            }
            .split(" ")
            .map { dot -> dot.length }
            .filter { width -> width > 0 }
    }

    /** Counts from the left, in both layout directions. */
    private fun currentDotPlace(): Float {
        val pixels = pixelsThroughTheDots()
        val left = pixels.indexOf(colorScheme.primary)
        val right = pixels.lastIndexOf(colorScheme.primary) + 1
        val dotCenter = (left + right) / 2f

        return (dotCenter - FULL_DOT_WIDTH / 2f) / DOT_PITCH
    }

    private fun pixelsThroughTheDots(): List<Color> {
        val pixelMap = indicator().captureToImage().toPixelMap()

        return List(size = pixelMap.width) { x -> pixelMap[x, pixelMap.height / 2] }
    }

    private companion object {
        private const val PAGER_TEST_TAG = "pager"
        private const val INDICATOR_TEST_TAG = "indicator"

        // In pixels, two for each dp.
        private const val FULL_DOT_WIDTH = 16
        private const val SMALL_DOT_WIDTH = 8
        private const val DOT_PITCH = 28

        private const val PLACE_TOLERANCE = 0.05f
        private val PAGER_SIZE = 100.dp
    }
}
