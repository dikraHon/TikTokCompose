package com.app.tiktokcompose.feature.daggervisualizer.components.mininode

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import com.app.tiktokcompose.core.theme.DaggerColors

internal data class MiniNodeCardAnimations(
    val scale: Float,
    val rotationX: Float,
    val rotationY: Float,
    val floatY: Float,
    val pulseBorderColor: Color,
)

@Composable
internal fun rememberMiniNodeCardAnimations(
    isHighlighted: Boolean,
    isCreated: Boolean,
): MiniNodeCardAnimations {
    val animatedScale by animateFloatAsState(
        targetValue = if (isHighlighted) 1.06f else 1.0f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "VolumetricScale",
    )
    val animatedRotationX by animateFloatAsState(
        targetValue = if (isHighlighted) 6f else 2f,
        animationSpec = tween(durationMillis = 300),
        label = "3DRotationX",
    )
    val animatedRotationY by animateFloatAsState(
        targetValue = if (isHighlighted) -6f else -2f,
        animationSpec = tween(durationMillis = 300),
        label = "3DRotationY",
    )

    val infiniteTransition = rememberInfiniteTransition(label = "3DFloating")
    val floatY by infiniteTransition.animateFloat(
        initialValue = -2f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "FloatY",
    )

    val pulseBorderColor by infiniteTransition.animateColor(
        initialValue = DaggerColors.AccentNeon,
        targetValue = DaggerColors.AccentCyan,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "PulseBorderColor",
    )

    return MiniNodeCardAnimations(
        scale = animatedScale,
        rotationX = animatedRotationX,
        rotationY = animatedRotationY,
        floatY = if (isHighlighted || isCreated) floatY else 0f,
        pulseBorderColor = pulseBorderColor,
    )
}