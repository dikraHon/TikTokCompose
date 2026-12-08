package com.app.shimmer.components.spinner

import android.graphics.BlurMaskFilter
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors

fun DrawScope.drawFoggyRippleWaves(
    center: Offset,
    minDropletRadius: Float,
    fullRadius: Float,
    waveProgress: Float,
    splashAnimValue: Float,
    blurMask: BlurMaskFilter
) {
    val waveCount = 3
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

        if (splashAnimValue > 0.01f) {
            val splashWaveRadius = minDropletRadius + (fullRadius - minDropletRadius) * (1f - splashAnimValue)
            val splashAlpha = splashAnimValue * 0.7f
            val splashPaint = android.graphics.Paint().apply {
                this.color = Color.White.copy(alpha = splashAlpha).toArgb()
                this.style = android.graphics.Paint.Style.STROKE
                this.strokeWidth = (12.dp * splashAnimValue).toPx()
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
}