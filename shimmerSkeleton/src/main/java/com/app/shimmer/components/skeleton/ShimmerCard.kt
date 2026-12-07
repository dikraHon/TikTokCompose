package com.app.shimmer.components.skeleton

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.app.shimmer.theme.ShimmerColors
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.hazeGlass

@OptIn(ExperimentalHazeApi::class)
@Composable
fun ShimmerMovieCard(
    modifier: Modifier = Modifier,
    hazeState: HazeState? = remember { HazeState() },
    onClick: () -> Unit = {}
) {
    val density = LocalDensity.current.density
    val shape = RoundedCornerShape(18.dp)
    val pressAnim = rememberShimmerCardPressAnimation()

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
            .graphicsLayer {
                scaleX = pressAnim.scale
                scaleY = pressAnim.scale
                rotationX = if (pressAnim.isPressed) 6f else 3f
                rotationY = if (pressAnim.isPressed) -6f else -3f
                cameraDistance = 14f * density
            }
            .shadow(
                elevation = pressAnim.elevation,
                shape = shape,
                spotColor = ShimmerColors.AccentCyan.copy(alpha = pressAnim.glowAlpha),
                ambientColor = Color.Black
            )
            .border(
                width = pressAnim.borderWidth,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (pressAnim.isPressed) 0.85f else 0.45f),
                        ShimmerColors.AccentCyan.copy(alpha = pressAnim.glowAlpha),
                        Color.White.copy(alpha = 0.1f)
                    )
                ),
                shape = shape
            )
            .then(
                if (hazeState != null) {
                    Modifier.hazeGlass(input = HazeInput.Sources(state = hazeState))
                } else Modifier
            )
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
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.6f),
                            ShimmerColors.AccentCyan.copy(alpha = pressAnim.glowAlpha),
                            Color.White.copy(alpha = 0.2f)
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(2.dp)
                .shimmer(shape = shape)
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