package com.app.tiktokcompose.feature.daggervisualizer.components.mininode

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors

internal data class MiniNodeCardStyle(
    val borderColor: Color,
    val borderWidth: androidx.compose.ui.unit.Dp,
    val cardGradient: Brush,
    val bevelHighlight: Brush,
    val shadowElevation: androidx.compose.ui.unit.Dp,
    val shadowAmbient: Color,
    val shadowSpot: Color,
)

internal fun buildMiniNodeCardStyle(
    isHighlighted: Boolean,
    isCreated: Boolean,
    nodeColor: Color,
    pulsingBorderColor: Color,
): MiniNodeCardStyle {
    val borderColor = when {
        isHighlighted -> pulsingBorderColor
        isCreated     -> nodeColor.copy(alpha = 0.85f)
        else          -> DaggerColors.BorderDark
    }

    val cardGradient = Brush.verticalGradient(
        colors = listOf(
            if (isHighlighted) Color(0xFF1E4632) else Color(0xFF2B3A52),
            if (isHighlighted) Color(0xFF123122) else Color(0xFF182232),
            if (isHighlighted) Color(0xFF0C2016) else Color(0xFF0E1522),
        )
    )

    val bevelHighlight = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isHighlighted) 0.45f else 0.2f),
            Color.Transparent,
        )
    )

    return MiniNodeCardStyle(
        borderColor = borderColor,
        borderWidth = if (isHighlighted) 3.dp else 1.5.dp,
        cardGradient = cardGradient,
        bevelHighlight = bevelHighlight,
        shadowElevation = if (isHighlighted) 16.dp else 8.dp,
        shadowAmbient = if (isHighlighted) DaggerColors.AccentNeon else Color.Black,
        shadowSpot = if (isHighlighted) DaggerColors.AccentCyan else Color.Black,
    )
}