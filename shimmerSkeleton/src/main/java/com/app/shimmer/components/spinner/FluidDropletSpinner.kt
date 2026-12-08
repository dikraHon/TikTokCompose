package com.app.shimmer.components.spinner

import android.graphics.BlurMaskFilter
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun FluidDropletSpinner(
    modifier: Modifier = Modifier,
    sizeDp: Dp = 150.dp,
    progress: Float? = null,
    splashTrigger: Int = 0
) {
    val infiniteTransition = rememberInfiniteTransition(label = "FluidSpinnerTransition")

    val splashAnim = remember { Animatable(0f) }
    LaunchedEffect(splashTrigger) {
        if (splashTrigger > 0) {
            splashAnim.snapTo(1f)
            splashAnim.animateTo(
                targetValue = 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
    }

    val morphPhase1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "MorphPhase1"
    )

    val morphPhase2 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "MorphPhase2"
    )

    val particleOrbitPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ParticleOrbitPhase"
    )

    val waveProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "WaveProgress"
    )

    val textAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "TextAlpha"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier.size(sizeDp),
            contentAlignment = Alignment.Center
        ) {
            GradientArcSpinner(
                modifier = Modifier.fillMaxSize(),
                strokeWidth = 4.5.dp,
                progress = progress
            )

            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val fullRadius = size.minDimension / 2f - 8.dp.toPx()
                val minDropletRadius = fullRadius * 0.22f

                val waveCount = 3
                val blurMask = BlurMaskFilter(14.dp.toPx().coerceAtLeast(1f), BlurMaskFilter.Blur.NORMAL)

                drawIntoCanvas { canvas ->
                    for (w in 0 until waveCount) {
                        val phaseOffset = w.toFloat() / waveCount
                        val currentWaveProgress = (waveProgress + phaseOffset) % 1f

                        val waveRadius = minDropletRadius + (fullRadius - minDropletRadius) * currentWaveProgress
                        val waveAlpha = (1f - currentWaveProgress).coerceIn(0f, 1f) * 0.38f
                        val foggyStrokeWidth = (8.dp * (1f - 0.3f * currentWaveProgress)).toPx()

                        val foggyPaint = android.graphics.Paint().apply {
                            this.color = DaggerColors.AccentCyan.copy(alpha = waveAlpha).toArgb()
                            this.style = android.graphics.Paint.Style.STROKE
                            this.strokeWidth = foggyStrokeWidth
                            this.maskFilter = blurMask
                            this.isAntiAlias = true
                        }

                        canvas.nativeCanvas.drawCircle(
                            center.x,
                            center.y,
                            waveRadius,
                            foggyPaint
                        )
                    }

                    if (splashAnim.value > 0.01f) {
                        val splashWaveRadius = minDropletRadius + (fullRadius - minDropletRadius) * (1f - splashAnim.value)
                        val splashAlpha = splashAnim.value * 0.7f
                        val splashPaint = android.graphics.Paint().apply {
                            this.color = Color.White.copy(alpha = splashAlpha).toArgb()
                            this.style = android.graphics.Paint.Style.STROKE
                            this.strokeWidth = (12.dp * splashAnim.value).toPx()
                            this.maskFilter = blurMask
                            this.isAntiAlias = true
                        }
                        canvas.nativeCanvas.drawCircle(
                            center.x,
                            center.y,
                            splashWaveRadius,
                            splashPaint
                        )
                    }
                }

                val quantumCount = 7
                for (q in 0 until quantumCount) {
                    val angleOffset = q * (2 * Math.PI / quantumCount)
                    val currentAngle = particleOrbitPhase * (if (q % 2 == 0) 1f else -1.2f) + angleOffset
                    val radiusScale = 0.45f + 0.25f * sin(currentAngle * 2.0).toFloat()
                    val orbitRadius = fullRadius * radiusScale

                    val px = center.x + (orbitRadius * cos(currentAngle)).toFloat()
                    val py = center.y + (orbitRadius * sin(currentAngle)).toFloat()
                    val particleAlpha = 0.3f + 0.6f * sin(currentAngle * 3.0).toFloat().coerceIn(0f, 1f)

                    drawCircle(
                        color = Color.White.copy(alpha = particleAlpha),
                        radius = (2.2.dp).toPx(),
                        center = Offset(px, py)
                    )
                    drawCircle(
                        color = DaggerColors.AccentCyan.copy(alpha = particleAlpha * 0.5f),
                        radius = (4.5.dp).toPx(),
                        center = Offset(px, py)
                    )
                }

                val pointCount = 8
                val angleStep = (2 * Math.PI / pointCount)
                val dropletPoints = ArrayList<Offset>()

                val progressFactor = (progress ?: 0.35f).coerceIn(0f, 1f)
                val baseDropletRadius = fullRadius * (0.22f + 0.16f * progressFactor)

                val splashIntensity = splashAnim.value * 0.38f

                for (i in 0 until pointCount) {
                    val angle = i * angleStep
                    val rOffset = (
                        sin(3 * angle + morphPhase1) * 0.24f +
                        cos(2 * angle + morphPhase2) * 0.18f +
                        sin(5 * angle + morphPhase1 * 1.3f) * 0.10f +
                        sin(12 * angle + morphPhase1 * 3f) * splashIntensity
                    ).toFloat()

                    val currentRadius = baseDropletRadius * (1f + rOffset)
                    val px = center.x + (currentRadius * cos(angle)).toFloat()
                    val py = center.y + (currentRadius * sin(angle)).toFloat()
                    dropletPoints.add(Offset(px, py))
                }

                val dropletPath = Path()
                if (dropletPoints.isNotEmpty()) {
                    val firstMid = Offset(
                        (dropletPoints[0].x + dropletPoints.last().x) / 2f,
                        (dropletPoints[0].y + dropletPoints.last().y) / 2f
                    )
                    dropletPath.moveTo(firstMid.x, firstMid.y)

                    for (i in dropletPoints.indices) {
                        val p0 = dropletPoints[i]
                        val p1 = dropletPoints[(i + 1) % dropletPoints.size]
                        val midX = (p0.x + p1.x) / 2f
                        val midY = (p0.y + p1.y) / 2f
                        dropletPath.quadraticTo(p0.x, p0.y, midX, midY)
                    }
                    dropletPath.close()
                }

                drawPath(
                    path = dropletPath,
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.95f),
                            DaggerColors.AccentCyan,
                            DaggerColors.AccentCyan.copy(alpha = 0.6f),
                            Color(0xFF0F172A)
                        ),
                        center = Offset(center.x - baseDropletRadius * 0.3f, center.y - baseDropletRadius * 0.3f),
                        radius = baseDropletRadius * 1.4f
                    )
                )

                drawPath(
                    path = dropletPath,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.9f),
                            DaggerColors.AccentCyan.copy(alpha = 0.6f),
                            Color.White.copy(alpha = 0.3f)
                        )
                    ),
                    style = Stroke(width = 1.8.dp.toPx())
                )

                val highlightOffset = Offset(
                    center.x - baseDropletRadius * 0.35f,
                    center.y - baseDropletRadius * 0.35f
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.9f),
                    radius = 3.5.dp.toPx(),
                    center = highlightOffset
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        val displayText = if (progress != null) {
            "${(progress.coerceIn(0f, 1f) * 100).toInt()}%"
        } else {
            "PROCESSING"
        }

        Text(
            text = displayText,
            color = DaggerColors.AccentCyan.copy(alpha = textAlpha),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.5.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.alpha(textAlpha)
        )
    }
}