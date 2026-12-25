package com.android.messaging.ui.common.components

import kotlin.math.abs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

internal class PagerIndicatorDotsTest {

    @Test
    fun upToSevenPages_standStillAtFullSize() {
        (2..7).forEach { pageCount ->
            val expectedDots = List(size = pageCount) { page ->
                PagerIndicatorDot(page = page, place = page.toFloat(), scale = 1f)
            }

            swipePositions(pageCount = pageCount).forEach { position ->
                val dots = pagerIndicatorDots(pageCount = pageCount, pagePosition = position)

                assertEquals("$pageCount pages at $position", expectedDots, dots)
            }
        }
    }

    @Test
    fun moreThanSevenPages_showSevenAroundTheCurrentPageAndStopAtTheEnds() {
        assertEquals((0..6).toList(), pagesInRow(pageCount = 8, pagePosition = 3f))
        assertEquals((1..7).toList(), pagesInRow(pageCount = 8, pagePosition = 4f))
        assertEquals((0..6).toList(), pagesInRow(pageCount = 600, pagePosition = 0f))
        assertEquals((297..303).toList(), pagesInRow(pageCount = 600, pagePosition = 300f))
        assertEquals((593..599).toList(), pagesInRow(pageCount = 600, pagePosition = 599f))
    }

    @Test
    fun edgeDots_areSmallerOnlyWithMorePagesBehindThem() {
        assertEquals(
            listOf(1f, 1f, 1f, 1f, 1f, 1f, 0.5f),
            scalesInRow(pageCount = 600, pagePosition = 0f),
        )
        assertEquals(
            listOf(0.5f, 1f, 1f, 1f, 1f, 1f, 0.5f),
            scalesInRow(pageCount = 600, pagePosition = 300f),
        )
        assertEquals(
            listOf(0.5f, 1f, 1f, 1f, 1f, 1f, 1f),
            scalesInRow(pageCount = 600, pagePosition = 599f),
        )
    }

    @Test
    fun currentPage_alwaysHasAFullSizeDotInTheRow() {
        listOf(8, 9, 600).forEach { pageCount ->
            (0 until pageCount).forEach { page ->
                val currentDot = pagerIndicatorDots(
                    pageCount = pageCount,
                    pagePosition = page.toFloat(),
                ).single { dot -> dot.page == page }

                assertEquals("page $page of $pageCount", 1f, currentDot.scale)
                assertTrue("page $page of $pageCount", currentDot.place in 0f..6f)
            }
        }
    }

    @Test
    fun swipeBetweenMiddlePages_slidesTheRowAlong() {
        val dots = pagerIndicatorDots(pageCount = 600, pagePosition = 300.25f)

        assertEquals((297..304).toList(), dots.map { dot -> dot.page })
        assertEquals(
            listOf(-0.25f, 0.75f, 1.75f, 2.75f, 3.75f, 4.75f, 5.75f, 6.75f),
            dots.map { dot -> dot.place },
        )
        assertEquals(
            listOf(0.375f, 0.875f, 1f, 1f, 1f, 1f, 0.625f, 0.125f),
            dots.map { dot -> dot.scale },
        )
    }

    @Test
    fun swipeThroughAllPages_neverMakesADotJump() {
        listOf(8, 9, 600).forEach { pageCount ->
            swipePositions(pageCount = pageCount)
                .map { position ->
                    pagerIndicatorDots(pageCount = pageCount, pagePosition = position)
                        .associateBy { dot -> dot.page }
                }
                .zipWithNext()
                .forEach { (dotsBefore, dotsAfter) ->
                    assertNoJump(dotsBefore = dotsBefore, dotsAfter = dotsAfter)
                }
        }
    }

    private fun assertNoJump(
        dotsBefore: Map<Int, PagerIndicatorDot>,
        dotsAfter: Map<Int, PagerIndicatorDot>,
    ) {
        (dotsBefore.keys + dotsAfter.keys).forEach { page ->
            val before = dotsBefore[page]
            val after = dotsAfter[page]
            val scaleChange = abs((before?.scale ?: 0f) - (after?.scale ?: 0f))

            assertTrue("scale of $before to $after", scaleChange <= SWIPE_STEP)

            if (before != null && after != null) {
                val placeChange = abs(before.place - after.place)

                assertTrue("place of $before to $after", placeChange <= SWIPE_STEP)
            }
        }
    }

    private fun pagesInRow(pageCount: Int, pagePosition: Float): List<Int> {
        return pagerIndicatorDots(pageCount = pageCount, pagePosition = pagePosition)
            .map { dot -> dot.page }
    }

    private fun scalesInRow(pageCount: Int, pagePosition: Float): List<Float> {
        return pagerIndicatorDots(pageCount = pageCount, pagePosition = pagePosition)
            .map { dot -> dot.scale }
    }

    private fun swipePositions(pageCount: Int): List<Float> {
        val stepCount = ((pageCount - 1) / SWIPE_STEP).toInt()

        return (0..stepCount).map { step -> step * SWIPE_STEP }
    }

    private companion object {
        // A power of two, so that the positions and their differences are exact.
        private const val SWIPE_STEP = 0.125f
    }
}
