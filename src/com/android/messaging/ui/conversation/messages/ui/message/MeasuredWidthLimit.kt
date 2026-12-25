package com.android.messaging.ui.conversation.messages.ui.message

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp

/**
 * A width limit that an element sets while it is measured, for parts deep inside it to follow.
 *
 * While panes change their size, everything is measured ahead for the final size and then for the
 * current one. Each of the two has a limit of its own, or they would keep overwriting each other.
 */
@Stable
internal class MeasuredWidthLimit {
    private var currentLimit: MutableState<Dp>? = null
    private var lookaheadLimit: MutableState<Dp>? = null

    fun get(isLookingAhead: Boolean): Dp {
        val limit = when {
            isLookingAhead -> lookaheadLimit
            else -> currentLimit
        }

        return limit?.value ?: Dp.Infinity
    }

    fun set(isLookingAhead: Boolean, limit: Dp) {
        when {
            isLookingAhead -> lookaheadLimit = lookaheadLimit.withValue(limit = limit)
            else -> currentLimit = currentLimit.withValue(limit = limit)
        }
    }

    /**
     * The first limit comes with a state of its own: written to an existing state, it would have
     * the parts that go on to read it measured twice.
     */
    private fun MutableState<Dp>?.withValue(limit: Dp): MutableState<Dp> {
        return this?.apply { value = limit } ?: mutableStateOf(value = limit)
    }
}

/** Sets [limit] from the width this element may take, right before its content is measured. */
internal fun Modifier.updateWidthLimit(
    limit: MeasuredWidthLimit,
    limitForWidth: (width: Dp) -> Dp,
): Modifier {
    return layout { measurable, constraints ->
        limit.set(
            isLookingAhead = isLookingAhead,
            limit = limitForWidth(constraints.maxWidth.toDp()),
        )

        val placeable = measurable.measure(constraints = constraints)
        layout(width = placeable.width, height = placeable.height) {
            placeable.place(x = 0, y = 0)
        }
    }
}

/** Like `widthIn(max)`, with a limit that is known only while measuring. */
internal fun Modifier.widthAtMost(limit: MeasuredWidthLimit): Modifier {
    return layout { measurable, constraints ->
        val maxWidth = limit.get(isLookingAhead = isLookingAhead).roundToPx().coerceIn(
            minimumValue = constraints.minWidth,
            maximumValue = constraints.maxWidth,
        )
        val placeable = measurable.measure(
            constraints = Constraints(
                minWidth = constraints.minWidth,
                maxWidth = maxWidth,
                minHeight = constraints.minHeight,
                maxHeight = constraints.maxHeight,
            ),
        )
        layout(width = placeable.width, height = placeable.height) {
            placeable.place(x = 0, y = 0)
        }
    }
}
