package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

enum class ConnectorType {
    ONE_TO_TWO,
    TWO_TO_TWO,
    TWO_TO_ONE,
    VERTICAL_LINE
}

@Composable
fun TreeFlowConnector(
    label: String,
    modifier: Modifier = Modifier,
    type: ConnectorType = ConnectorType.ONE_TO_TWO,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "FlowConnector")
    val dashPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 32f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 800, easing = LinearEasing)
        ),
        label = "DashPhase"
    )

    val neonCyan = DaggerColors.AccentCyan
    val neonGreen = DaggerColors.AccentNeon

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            val midX = size.width / 2f
            val branchWidth = 155.dp.toPx()
            val leftX = midX - branchWidth
            val rightX = midX + branchWidth
            val height = size.height

            val strokeWidth = 3f
            val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), dashPhase)

            when (type) {
                ConnectorType.ONE_TO_TWO -> {
                    val branchY = height * 0.45f

                    drawLine(
                        color = neonCyan,
                        start = Offset(midX, 0f),
                        end = Offset(midX, branchY),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawLine(
                        color = neonCyan,
                        start = Offset(leftX, branchY),
                        end = Offset(rightX, branchY),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawLine(
                        color = neonCyan,
                        start = Offset(leftX, branchY),
                        end = Offset(leftX, height),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )
                    drawLine(
                        color = neonCyan,
                        start = Offset(rightX, branchY),
                        end = Offset(rightX, height),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawCircle(color = neonGreen, radius = 4.5f, center = Offset(leftX, height))
                    drawCircle(color = neonGreen, radius = 4.5f, center = Offset(rightX, height))
                    drawCircle(color = neonCyan, radius = 4f, center = Offset(midX, 0f))
                }

                ConnectorType.TWO_TO_TWO -> {
                    drawLine(
                        color = neonCyan,
                        start = Offset(leftX, 0f),
                        end = Offset(leftX, height),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawLine(
                        color = neonCyan,
                        start = Offset(rightX, 0f),
                        end = Offset(rightX, height),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawCircle(color = neonGreen, radius = 4.5f, center = Offset(leftX, height))
                    drawCircle(color = neonGreen, radius = 4.5f, center = Offset(rightX, height))
                }

                ConnectorType.TWO_TO_ONE -> {
                    val mergeY = height * 0.55f

                    drawLine(
                        color = neonCyan,
                        start = Offset(leftX, 0f),
                        end = Offset(leftX, mergeY),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )
                    drawLine(
                        color = neonCyan,
                        start = Offset(rightX, 0f),
                        end = Offset(rightX, mergeY),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawLine(
                        color = neonCyan,
                        start = Offset(leftX, mergeY),
                        end = Offset(rightX, mergeY),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawLine(
                        color = neonCyan,
                        start = Offset(midX, mergeY),
                        end = Offset(midX, height),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )

                    drawCircle(color = neonGreen, radius = 5f, center = Offset(midX, height))
                }

                ConnectorType.VERTICAL_LINE -> {
                    drawLine(
                        color = neonCyan,
                        start = Offset(midX, 0f),
                        end = Offset(midX, height),
                        strokeWidth = strokeWidth,
                        pathEffect = pathEffect
                    )
                    drawCircle(color = neonGreen, radius = 4.5f, center = Offset(midX, height))
                }
            }
        }

        Text(
            text = label,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            color = neonCyan,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier
                .background(Color(0xFF0F172A), RoundedCornerShape(20.dp))
                .border(1.dp, neonCyan.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                .padding(horizontal = 12.dp, vertical = 4.dp)
        )
    }
}
