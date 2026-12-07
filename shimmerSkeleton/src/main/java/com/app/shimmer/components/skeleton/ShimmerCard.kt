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
    onClick: () -> Unit = {}
) {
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
    ) {
        // 🌟 Even Volumetric Neon Ambient Glow on ALL 4 sides (Равномерное неоновое свечение со всех 4 сторон)
        Box(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    scaleX = pressAnim.scale
                    scaleY = pressAnim.scale
                }
                .symmetricalShadow(
                    color = ShimmerColors.AccentCyan.copy(alpha = if (pressAnim.isPressed) 0.55f else 0.25f),
                    blurRadius = 24.dp,
                    spread = 4.dp,
                    cornerRadius = 22.dp
                )
        )

        // Main 3D Card Content
        Shimmer3DCardContent(
            pressAnim = pressAnim,
            hazeState = hazeState
        )
    }
}