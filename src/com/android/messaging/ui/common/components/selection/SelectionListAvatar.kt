package com.android.messaging.ui.common.components.selection

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import com.android.messaging.ui.common.components.participant.ParticipantAvatar

private const val UNSELECTED_AVATAR_SCALE = 0.9f

/**
 * A row in a long list is rarely selected, so its avatar gets the animated content only once its
 * selection changes: composing that for every row that scrolls in costs several times the avatar.
 */
@Composable
internal fun SelectionListAvatar(
    avatarUri: String?,
    fallbackLabel: String?,
    colorSeedCode: String?,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    fallbackIcon: ImageVector = Icons.Default.Person,
    size: Dp = SelectionListItemTokens.avatarSize,
) {
    val selectionState = remember { SelectionListAvatarState(isInitiallySelected = isSelected) }
    selectionState.update(isSelected = isSelected)

    val avatar: @Composable (Boolean, () -> Float) -> Unit = { isSelectedState, scale ->
        ParticipantAvatar(
            avatarUri = avatarUri,
            size = size,
            fallbackLabel = fallbackLabel,
            fallbackSize = SelectionListItemTokens.avatarFallbackSize,
            fallbackIcon = fallbackIcon,
            modifier = modifier.graphicsLayer {
                scaleX = scale()
                scaleY = scale()
            },
            colorSeedCode = colorSeedCode,
            isSelected = isSelectedState,
        )
    }

    when {
        selectionState.hasChanged -> {
            AnimatedSelectionListAvatar(
                transitionState = selectionState.transitionState,
                avatar = avatar,
            )
        }

        else -> avatar(isSelected) { selectionListAvatarScale(isSelected = isSelected) }
    }
}

private class SelectionListAvatarState(
    isInitiallySelected: Boolean,
) {
    val transitionState = MutableTransitionState(initialState = isInitiallySelected)

    var hasChanged = false
        private set

    fun update(isSelected: Boolean) {
        hasChanged = hasChanged || isSelected != transitionState.currentState
        transitionState.targetState = isSelected
    }
}

@Composable
private fun AnimatedSelectionListAvatar(
    transitionState: MutableTransitionState<Boolean>,
    avatar: @Composable (isSelected: Boolean, scale: () -> Float) -> Unit,
) {
    val transition = rememberTransition(
        transitionState = transitionState,
        label = "selectionListAvatar",
    )
    val scale = transition.animateFloat(
        transitionSpec = {
            spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow,
            )
        },
        label = "selectionListAvatarScale",
        targetValueByState = { isAvatarSelected ->
            selectionListAvatarScale(isSelected = isAvatarSelected)
        },
    )

    transition.AnimatedContent(
        transitionSpec = {
            val enterTransition = fadeIn(
                animationSpec = tween(durationMillis = 200),
            ) + scaleIn(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                ),
                initialScale = 0.8f,
            )

            val exitTransition = fadeOut(
                animationSpec = tween(durationMillis = 150),
            ) + scaleOut(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                ),
                targetScale = 0.8f,
            )

            enterTransition.togetherWith(exitTransition)
        },
    ) { isSelected ->
        avatar(isSelected, scale::value)
    }
}

private fun selectionListAvatarScale(isSelected: Boolean): Float {
    return when {
        isSelected -> 1f
        else -> UNSELECTED_AVATAR_SCALE
    }
}
