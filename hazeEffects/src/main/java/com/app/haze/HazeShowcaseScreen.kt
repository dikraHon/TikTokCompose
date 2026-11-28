package com.app.haze

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass
import dev.chrisbanes.haze.glass.material3.material3
import dev.chrisbanes.haze.hazeSource
import kotlin.math.PI
import kotlin.random.Random

@OptIn(ExperimentalHazeApi::class)
@Composable
fun HazeShowcaseScreen(
    modifier: Modifier = Modifier
) {
    val hazeEffect = remember { HazeState() }
    val density = LocalDensity.current

    val droplets = remember {
        List(HazeConstants.STATIC_DROPLET_COUNT) {
            DropletData(
                xRay = Random.nextFloat(),
                yRay = Random.nextFloat(),
                radiusDp = Random.floatInRange(
                    HazeConstants.MIN_DROPLET_RADIUS_DP,
                    HazeConstants.MAX_DROPLET_RADIUS_DP
                )
            )
        }
    }

    val rainParticles = remember {
        List(HazeConstants.RAIN_SPLASH_COUNT) { index ->
            val angleCount = Random.nextInt(4, 7)
            val angleStep = (2f * PI.toFloat()) / angleCount
            val angles = List(angleCount) { i ->
                i * angleStep + Random.floatInRange(-0.2f, 0.2f)
            }
            RainSplashParticle(
                id = index,
                xRel = Random.nextFloat(),
                yRel = Random.nextFloat(),
                startProgress = Random.nextFloat(),
                maxRadiusDp = Random.floatInRange(6f, 14f),
                splashAngleOffsets = angles
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "dropletAnimationCycle")
    val cycleProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = HazeConstants.ANIMATION_DURATION_MILLIS,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "cycleProgress"
    )

    val dropProgress = (cycleProgress / HazeConstants.DROP_PHASE_THRESHOLD).coerceAtMost(1f)
    val fadeProgress = if (cycleProgress > HazeConstants.DROP_PHASE_THRESHOLD) {
        ((cycleProgress - HazeConstants.DROP_PHASE_THRESHOLD) / (1f - HazeConstants.DROP_PHASE_THRESHOLD)).coerceIn(0f, 1f)
    } else {
        0f
    }

    val mainGlassStyle = GlassStyle.regular.then {
        edgeSoftness(softness = HazeConstants.EdgeSoftnessMain)
    }.material3(tint = HazeColors.MainGlassTint)

    val clearBlueStyle = GlassStyle.clear.then {
        edgeSoftness(softness = HazeConstants.EdgeSoftnessClear)
    }.material3(tint = HazeColors.ClearGlassTint)

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .hazeSource(state = hazeEffect),
            contentScale = ContentScale.Crop
        )

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = HazeConstants.MainBoxPaddingStart,
                    end = HazeConstants.MainBoxPaddingEnd,
                    top = HazeConstants.MainBoxPaddingTop,
                    bottom = HazeConstants.MainBoxPaddingBottom
                )
                .hazeGlass(
                    input = HazeInput.Sources(state = hazeEffect),
                    style = mainGlassStyle
                )
                .border(
                    width = HazeConstants.MainBoxBorderWidth,
                    color = Color.White.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(HazeConstants.MainBoxCornerRadius)
                )
        ) {
            val containerWidthPx = with(density) { maxWidth.toPx() }
            val containerHeightPx = with(density) { maxHeight.toPx() }

            val pathInfo = remember(dropProgress, fadeProgress, containerWidthPx, containerHeightPx) {
                buildOrganicDropletPath(
                    w = containerWidthPx,
                    h = containerHeightPx,
                    dropProgress = dropProgress,
                    fadeProgress = fadeProgress,
                    density = density
                )
            }

            val clearDropletShape = remember(pathInfo) {
                object : Shape {
                    override fun createOutline(
                        size: Size,
                        layoutDirection: LayoutDirection,
                        density: Density
                    ): Outline {
                        return Outline.Generic(pathInfo.path)
                    }
                }
            }

            StaticDropletsCanvas(droplets = droplets)

            RainSplashCanvas(
                rainParticles = rainParticles,
                cycleProgress = cycleProgress
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(clearDropletShape)
                    .hazeGlass(
                        input = HazeInput.Sources(state = hazeEffect),
                        style = clearBlueStyle
                    )
            )

            OrganicDropletOverlays(pathInfo = pathInfo)
        }
    }
}

private fun Random.floatInRange(min: Float, max: Float): Float {
    return min + nextFloat() * (max - min)
}
