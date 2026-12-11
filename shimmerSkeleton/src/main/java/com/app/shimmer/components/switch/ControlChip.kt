package com.app.shimmer.components.switch

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shimmer.components.skeleton.symmetricalShadow
import com.app.shimmer.theme.ShimmerColors

@Composable
fun ControlChip(
    label: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    val bgColor by animateColorAsState(
        targetValue = if (isActive) ShimmerColors.AccentCyan.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.08f),
        animationSpec = tween(durationMillis = 250),
        label = "ChipBgColor"
    )

    val textColor by animateColorAsState(
        targetValue = if (isActive) ShimmerColors.AccentCyan else Color.LightGray,
        animationSpec = tween(durationMillis = 250),
        label = "ChipTextColor"
    )

    Box(
        modifier = Modifier
            .then(
                if (isActive) {
                    Modifier.symmetricalShadow(
                        color = ShimmerColors.AccentCyan.copy(alpha = 0.4f),
                        blurRadius = 12.dp,
                        spread = 1.dp,
                        cornerRadius = 12.dp
                    )
                } else Modifier
            )
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .border(
                width = 1.dp,
                color = if (isActive) ShimmerColors.AccentCyan.copy(alpha = 0.6f) else Color.White.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { onClick() }
            .padding(horizontal = 14.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
            color = textColor
        )
    }
}