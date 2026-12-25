package com.android.messaging.ui.common.components.selection

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

private const val SELECTION_ANIMATION_DURATION_MILLIS = 200

/**
 * Read the value while drawing, so that the animation redraws a row without recomposing it.
 *
 * A row in a long list is rarely selected, so the animation is set up only once the selection
 * changes: doing that for every row that scrolls in costs as much as the row itself.
 */
@Composable
internal fun rememberSelectionProgress(isSelected: Boolean): SelectionProgress {
    val progress = remember { SelectionProgress(isInitiallySelected = isSelected) }
    progress.updateSelection(isSelected = isSelected)

    if (progress.hasChanged) {
        LaunchedEffect(isSelected) {
            progress.animateTo(isSelected = isSelected)
        }
    }

    return progress
}

@Stable
internal class SelectionProgress(
    private val isInitiallySelected: Boolean,
) {
    var hasChanged = false
        private set

    /** From 0, not selected, to 1, selected. */
    var value by mutableFloatStateOf(targetValue(isSelected = isInitiallySelected))
        private set

    fun updateSelection(isSelected: Boolean) {
        hasChanged = hasChanged || isSelected != isInitiallySelected
    }

    suspend fun animateTo(isSelected: Boolean) {
        animate(
            initialValue = value,
            targetValue = targetValue(isSelected = isSelected),
            animationSpec = tween(
                durationMillis = SELECTION_ANIMATION_DURATION_MILLIS,
                easing = FastOutSlowInEasing,
            ),
        ) { animatedValue, _ ->
            value = animatedValue
        }
    }

    private fun targetValue(isSelected: Boolean): Float {
        return when {
            isSelected -> 1f
            else -> 0f
        }
    }
}
