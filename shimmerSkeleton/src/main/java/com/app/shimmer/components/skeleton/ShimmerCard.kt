package com.app.shimmer.components.skeleton

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.app.shimmer.theme.ShimmerColors
import dev.chrisbanes.haze.HazeState

@Composable
fun ShimmerMovieCard(
    modifier: Modifier = Modifier,
    hazeState: HazeState? = remember { HazeState() },
    isPulsingGlow: Boolean = true,
    staggerDelayMillis: Int = 0,
    onClick: () -> Unit = {}
) {
    val pressAnim = rememberShimmerCardPressAnimation()
    val pulse = rememberPulsingGlow(
        enabled = isPulsingGlow,
        isPressed = pressAnim.isPressed
    )

    val glowAlpha = (0.25f + 0.55f * pulse.alpha).coerceIn(0f, 1f)
    val glowColor = ShimmerColors.AccentCyan.copy(alpha = glowAlpha)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(280.dp)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        pressAnim.startPress()
                        val released = tryAwaitRelease()
                        pressAnim.releasePress()
                        if (released) {
                            onClick()
                        }
                    }
                )
            }
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    scaleX = pressAnim.scale
                    scaleY = pressAnim.scale
                }
                .symmetricalShadow(
                    color = glowColor,
                    blurRadius = if (isPulsingGlow) pulse.blurRadius + 6.dp else 24.dp,
                    spread = if (isPulsingGlow) pulse.spread + 2.dp else 4.dp,
                    cornerRadius = 22.dp
                )
        )

        // Main 3D Card Content
        Shimmer3DCardContent(
            pressAnim = pressAnim,
            hazeState = hazeState,
            isPulsingGlow = isPulsingGlow,
            staggerDelayMillis = staggerDelayMillis
        )
    }
}