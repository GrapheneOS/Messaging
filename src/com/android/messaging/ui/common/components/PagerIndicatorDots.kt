package com.android.messaging.ui.common.components

import androidx.compose.ui.util.lerp
import kotlin.math.ceil

internal const val MAX_PAGER_INDICATOR_DOT_COUNT = 7

private const val EDGE_DOT_SCALE = 0.5f

/**
 * A dot of [PagerIndicator]. [place] counts the dots before it in the row and has a fraction while
 * the row slides. [scale] is 1 at full size.
 */
internal data class PagerIndicatorDot(
    val page: Int,
    val place: Float,
    val scale: Float,
)

/**
 * The dots to draw for a pager at [pagePosition], which has a fraction during a swipe.
 *
 * With more pages than [MAX_PAGER_INDICATOR_DOT_COUNT], the row slides with the pager to keep the
 * current page in the middle, and stops at the first and last page. As it slides, one dot shrinks
 * away at one end while the next one grows at the other.
 */
internal fun pagerIndicatorDots(pageCount: Int, pagePosition: Float): List<PagerIndicatorDot> {
    val lastPage = pageCount - 1
    val lastPlace = MAX_PAGER_INDICATOR_DOT_COUNT - 1
    val lastRowStart = (lastPage - lastPlace).coerceAtLeast(minimumValue = 0)
    val rowStart = (pagePosition - lastPlace / 2)
        .coerceIn(minimumValue = 0f, maximumValue = lastRowStart.toFloat())
    val firstDotPage = rowStart.toInt()
    val lastDotPage = minOf(ceil(rowStart).toInt() + lastPlace, lastPage)

    return (firstDotPage..lastDotPage).map { page ->
        val place = page - rowStart

        PagerIndicatorDot(
            page = page,
            place = place,
            scale = minOf(
                edgeDotScale(placesFromEdge = place, hasPagesBehind = page > 0),
                edgeDotScale(placesFromEdge = lastPlace - place, hasPagesBehind = page < lastPage),
            ),
        )
    }
}

private fun edgeDotScale(placesFromEdge: Float, hasPagesBehind: Boolean): Float {
    val scaleAtEdge = when {
        hasPagesBehind -> EDGE_DOT_SCALE
        else -> 1f
    }

    return when {
        placesFromEdge < 0f -> scaleAtEdge * (1f + placesFromEdge)
        placesFromEdge < 1f -> lerp(start = scaleAtEdge, stop = 1f, fraction = placesFromEdge)
        else -> 1f
    }
}
