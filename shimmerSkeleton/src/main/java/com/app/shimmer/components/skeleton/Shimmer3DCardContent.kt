package com.app.shimmer.components.skeleton

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.app.shimmer.theme.ShimmerColors
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.hazeGlass

@OptIn(ExperimentalHazeApi::class)
@Composable
internal fun Shimmer3DCardContent(
    pressAnim: ShimmerCardPressAnimation,
    hazeState: HazeState?,
    modifier: Modifier = Modifier,
    isPulsingGlow: Boolean = true,
    staggerDelayMillis: Int = 0,
    detailsShimmerShow: Boolean = false
) {
    val density = LocalDensity.current.density
    val shape = RoundedCornerShape(if (detailsShimmerShow) 24.dp else 18.dp)
    val cardHeight = if (detailsShimmerShow) 600.dp else 280.dp

    val pulse = rememberPulsingGlow(
        enabled = isPulsingGlow,
        isPressed = pressAnim.isPressed
    )

    val glowColor = ShimmerColors.AccentCyan.copy(
        alpha = (0.2f + 0.6f * pulse.alpha).coerceIn(0f, 1f)
    )

    val blurRadius = if (isPulsingGlow) {
        pulse.blurRadius + if (detailsShimmerShow) 4.dp else 0.dp
    } else {
        pressAnim.elevation
    }

    val spread = if (isPulsingGlow) pulse.spread + 1.dp else 1.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(cardHeight)
            .graphicsLayer {
                scaleX = pressAnim.scale
                scaleY = pressAnim.scale
                rotationX = if (pressAnim.isPressed) 4f else 0f
                rotationY = if (pressAnim.isPressed) -4f else 0f
                cameraDistance = 14f * density
            }
            .symmetricalShadow(
                color = glowColor,
                blurRadius = blurRadius,
                spread = spread,
                cornerRadius = if (detailsShimmerShow) 24.dp else 18.dp
            )
            .symmetricalShadow(
                color = Color.Black.copy(alpha = 0.4f),
                blurRadius = 14.dp,
                spread = 0.dp,
                cornerRadius = if (detailsShimmerShow) 24.dp else 18.dp
            )
            .border(
                width = pressAnim.borderWidth,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (pressAnim.isPressed) 0.85f else 0.45f),
                        glowColor,
                        Color.White.copy(alpha = if (pressAnim.isPressed) 0.5f else 0.3f)
                    )
                ),
                shape = shape
            )
            .then(
                if (hazeState != null) {
                    Modifier.hazeGlass(input = HazeInput.Sources(state = hazeState))
                } else Modifier
            )
            .clip(shape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        ShimmerColors.DarkContainer,
                        Color(0xFF151D2A),
                        ShimmerColors.DarkContainer
                    )
                ),
                shape = shape
            )
    ) {
        if (detailsShimmerShow) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .shimmer(
                            shape = RoundedCornerShape(16.dp),
                            staggerDelayMillis = staggerDelayMillis
                        )
                ) {
                    WaterDroplet(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(12.dp),
                        sizeDp = 24.dp
                    )
                }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(2.dp)
                    .shimmer(
                        shape = shape,
                        staggerDelayMillis = staggerDelayMillis
                    )
            )

            WaterDroplet(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 16.dp, end = 16.dp),
                sizeDp = 30.dp
            )

            WaterDroplet(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 42.dp, end = 12.dp),
                sizeDp = 18.dp
            )
        }
    }
}