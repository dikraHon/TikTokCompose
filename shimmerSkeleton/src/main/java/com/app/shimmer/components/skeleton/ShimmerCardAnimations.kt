package com.app.shimmer.components.skeleton

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

internal data class ShimmerCardPressAnimation(
    val scale: Float,
    val elevation: Dp,
    val borderWidth: Dp,
    val glowAlpha: Float,
    val isPressed: Boolean,
    val startPress: () -> Unit,
    val releasePress: () -> Unit
)

@Composable
internal fun rememberShimmerCardPressAnimation(): ShimmerCardPressAnimation {
    var isPressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val animatedScale = remember { Animatable(1.0f) }

    val elevation by animateDpAsState(
        targetValue = if (isPressed) 32.dp else 20.dp,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "ExternalShadowElevation"
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isPressed) 3.dp else 1.5.dp,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "InnerBorderWidth"
    )

    val glowAlpha by animateFloatAsState(
        targetValue = if (isPressed) 0.85f else 0.4f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "GlowBrightness"
    )

    val startPress: () -> Unit = {
        scope.launch {
            isPressed = true
            animatedScale.animateTo(
                targetValue = 0.92f,
                animationSpec = spring(stiffness = Spring.StiffnessHigh)
            )
        }
    }

    val releasePress: () -> Unit = {
        scope.launch {
            isPressed = false
            animatedScale.animateTo(
                targetValue = 1.0f,
                animationSpec = spring(
                    dampingRatio = 0.38f,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
        }
    }

    return ShimmerCardPressAnimation(
        scale = animatedScale.value,
        elevation = elevation,
        borderWidth = borderWidth,
        glowAlpha = glowAlpha,
        isPressed = isPressed,
        startPress = startPress,
        releasePress = releasePress
    )
}