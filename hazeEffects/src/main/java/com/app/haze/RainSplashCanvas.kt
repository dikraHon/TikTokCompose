package com.app.haze

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun RainSplashCanvas(
    rainParticles: List<RainSplashParticle>,
    cycleProgress: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        rainParticles.forEach { particle ->
            val particleAge = (cycleProgress - particle.startProgress + 1f) % 1f
            val cx = particle.xRel * w
            val cy = particle.yRel * h
            val maxR = particle.maxRadiusDp.dp.toPx()

            when {
                particleAge < 0.05f -> {
                    val fallProgress = particleAge / 0.05f
                    val startY = cy - 80.dp.toPx() * (1f - fallProgress)
                    drawLine(
                        color = HazeColors.SplashStreak.copy(alpha = fallProgress * 0.8f),
                        start = Offset(cx, startY),
                        end = Offset(cx, startY + 12.dp.toPx()),
                        strokeWidth = 2.dp.toPx()
                    )
                }
                particleAge < 0.25f -> {
                    val splashProgress = (particleAge - 0.05f) / 0.20f
                    val ringRadius = maxR * splashProgress * 1.8f
                    val alpha = (1f - splashProgress) * 0.8f

                    drawCircle(
                        color = HazeColors.SplashRing.copy(alpha = alpha),
                        radius = ringRadius,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.5.dp.toPx())
                    )

                    particle.splashAngleOffsets.forEach { angle ->
                        val dist = maxR * splashProgress * 2.2f
                        val px = cx + cos(angle) * dist
                        val py = cy + sin(angle) * dist
                        drawCircle(
                            color = HazeColors.SplashParticleColor.copy(alpha = alpha),
                            radius = (maxR * 0.25f) * (1f - splashProgress * 0.5f),
                            center = Offset(px, py)
                        )
                    }
                }
                else -> {
                    val settleAlpha = ((1f - particleAge) / 0.75f).coerceIn(0.1f, 0.6f)
                    drawCircle(
                        color = HazeColors.StaticShadow.copy(alpha = settleAlpha * 0.2f),
                        center = Offset(cx + maxR * 0.15f, cy + maxR * 0.15f),
                        radius = maxR * 0.8f
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                HazeColors.StaticBodyLight.copy(alpha = settleAlpha),
                                HazeColors.StaticBodyDark.copy(alpha = settleAlpha * 0.3f),
                                HazeColors.Transparent
                            ),
                            center = Offset(cx - maxR * 0.2f, cy - maxR * 0.2f),
                            radius = maxR
                        ),
                        radius = maxR * 0.8f,
                        center = Offset(cx, cy)
                    )
                }
            }
        }
    }
}
