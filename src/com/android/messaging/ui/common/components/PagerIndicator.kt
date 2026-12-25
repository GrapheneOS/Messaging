package com.android.messaging.ui.common.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.android.messaging.ui.core.MessagingPreviewColumn

private val DotSize = 8.dp
private val DotSpacing = 6.dp

@Composable
internal fun PagerIndicator(
    pagerState: PagerState,
    pageCount: Int,
    modifier: Modifier = Modifier,
) {
    if (pageCount <= 1) {
        return
    }

    val currentDotColor = MaterialTheme.colorScheme.primary
    val dotColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
    val lastPlace = minOf(pageCount, MAX_PAGER_INDICATOR_DOT_COUNT) - 1
    val width = with(LocalDensity.current) {
        (lastPlace * dotPitch() + DotSize.roundToPx()).toDp()
    }

    Canvas(modifier = modifier.size(width = width, height = DotSize)) {
        // Read while drawing only, so that a swipe doesn't recompose or lay out anything.
        val currentPage = pagerState.currentPage
        val pagePosition = currentPage + pagerState.currentPageOffsetFraction

        // After a deletion, the pager can still be on a page that is gone.
        val lastPage = pageCount - 1
        val currentDotPage = currentPage.coerceAtMost(maximumValue = lastPage)
        val dots = pagerIndicatorDots(
            pageCount = pageCount,
            pagePosition = pagePosition.coerceIn(
                minimumValue = 0f,
                maximumValue = lastPage.toFloat(),
            ),
        )

        dots.forEach { dot ->
            val radius = DotSize.roundToPx() / 2f
            val distanceFromStart = dot.place * dotPitch() + radius

            drawCircle(
                color = when (dot.page) {
                    currentDotPage -> currentDotColor
                    else -> dotColor
                },
                radius = radius * dot.scale,
                center = Offset(
                    x = when (layoutDirection) {
                        LayoutDirection.Ltr -> distanceFromStart
                        LayoutDirection.Rtl -> size.width - distanceFromStart
                    },
                    y = center.y,
                ),
            )
        }
    }
}

private fun Density.dotPitch(): Int {
    return DotSize.roundToPx() + DotSpacing.roundToPx()
}

@PreviewLightDark
@Composable
private fun PagerIndicatorPreview() {
    MessagingPreviewColumn {
        Column(verticalArrangement = Arrangement.spacedBy(space = 16.dp)) {
            PagerIndicator(
                pagerState = rememberPagerState { 3 },
                pageCount = 3,
            )
            PagerIndicator(
                pagerState = rememberPagerState { 600 },
                pageCount = 600,
            )
            PagerIndicator(
                pagerState = rememberPagerState(initialPage = 300) { 600 },
                pageCount = 600,
            )
        }
    }
}
