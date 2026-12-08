package com.app.shimmer.components.spinner

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors

@Composable
fun GradientArcSpinner(
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 5.dp,
    progress: Float? = null
) {
    val infiniteTransition = rememberInfiniteTransition(label = "ArcSpinnerTransition")

    val baseRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "BaseRotation"
    )

    val isDeterminate = progress != null

    val animatedDeterminateSweep by animateFloatAsState(
        targetValue = ((progress ?: 0f).coerceIn(0f, 1f) * 360f).coerceAtLeast(6f),
        animationSpec = spring(stiffness = 300f),
        label = "DeterminateSweep"
    )

    val infiniteSweepAngle by infiniteTransition.animateFloat(
        initialValue = 10f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 2000
                10f at 0 using FastOutSlowInEasing
                360f at 1000 using FastOutSlowInEasing
                10f at 2000 using FastOutSlowInEasing
            },
            repeatMode = RepeatMode.Restart
        ),
        label = "InfiniteSweepAngle"
    )

    val infiniteStartAngleOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 2000
                0f at 0 using FastOutSlowInEasing
                0f at 1000 using FastOutSlowInEasing
                360f at 2000 using FastOutSlowInEasing
            },
            repeatMode = RepeatMode.Restart
        ),
        label = "InfiniteStartAngleOffset"
    )

    val currentSweepAngle = if (isDeterminate) animatedDeterminateSweep else infiniteSweepAngle
    val currentStartAngleOffset = if (isDeterminate) 0f else infiniteStartAngleOffset

    Canvas(modifier = modifier.fillMaxSize()) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val strokePx = strokeWidth.toPx()
        val radius = size.minDimension / 2f - strokePx

        val arcTopLeft = Offset(center.x - radius, center.y - radius)
        val arcSize = Size(radius * 2, radius * 2)

        val currentStartAngle = baseRotation + currentStartAngleOffset

        val arcGradient = Brush.sweepGradient(
            colorStops = arrayOf(
                0.0f to Color.White,
                0.08f to DaggerColors.AccentCyan,
                0.90f to DaggerColors.AccentCyan,
                1.0f to DaggerColors.AccentCyan
            ),
            center = center
        )

        rotate(degrees = currentStartAngle, pivot = center) {
            drawArc(
                brush = arcGradient,
                startAngle = 0f,
                sweepAngle = currentSweepAngle,
                useCenter = false,
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Butt)
            )
        }
    }
}