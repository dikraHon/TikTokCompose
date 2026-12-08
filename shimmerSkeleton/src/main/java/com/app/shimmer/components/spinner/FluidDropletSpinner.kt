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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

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
                val blurMask = BlurMaskFilter(14.dp.toPx().coerceAtLeast(1f), BlurMaskFilter.Blur.NORMAL)

                drawFoggyRippleWaves(
                    center = center,
                    minDropletRadius = minDropletRadius,
                    fullRadius = fullRadius,
                    waveProgress = waveProgress,
                    splashAnimValue = splashAnim.value,
                    blurMask = blurMask
                )

                drawQuantumDustParticles(
                    center = center,
                    fullRadius = fullRadius,
                    particleOrbitPhase = particleOrbitPhase
                )

                drawMorphingLiquidDroplet(
                    center = center,
                    fullRadius = fullRadius,
                    progress = progress,
                    morphPhase1 = morphPhase1,
                    morphPhase2 = morphPhase2,
                    splashAnimValue = splashAnim.value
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