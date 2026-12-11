package com.app.shimmer.components.switch

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.shimmer.components.skeleton.symmetricalShadow
import com.app.shimmer.theme.ShimmerColors
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.hazeGlass

@OptIn(ExperimentalHazeApi::class)
@Composable
fun HolographicSegmentedToggle(
    showShimmer: Boolean,
    onToggleShimmer: (Boolean) -> Unit,
    hazeState: HazeState? = null
) {
    val selectedIndex = if (showShimmer) 0 else 1

    val indicatorOffsetFraction by animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "IndicatorOffsetFraction"
    )

    val activeGlowColor by animateColorAsState(
        targetValue = if (showShimmer) ShimmerColors.AccentCyan else ShimmerColors.AccentGold,
        animationSpec = tween(durationMillis = 300),
        label = "ActiveGlowColor"
    )

    val shape = RoundedCornerShape(18.dp)
    val indicatorShape = RoundedCornerShape(14.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .then(
                if (hazeState != null) {
                    Modifier.hazeGlass(input = HazeInput.Sources(state = hazeState))
                } else Modifier
            )
            .clip(shape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        ShimmerColors.DarkContainer.copy(alpha = 0.9f),
                        Color(0xFF151D2A).copy(alpha = 0.9f)
                    )
                ),
                shape = shape
            )
            .border(
                width = 1.2.dp,
                color = activeGlowColor.copy(alpha = 0.35f),
                shape = shape
            )
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.5f)
                .align(if (indicatorOffsetFraction < 0.5f) Alignment.CenterStart else Alignment.CenterEnd)
                .symmetricalShadow(
                    color = activeGlowColor.copy(alpha = 0.5f),
                    blurRadius = 14.dp,
                    spread = 1.dp,
                    cornerRadius = 14.dp
                )
                .clip(indicatorShape)
                .background(activeGlowColor.copy(alpha = 0.25f))
                .border(
                    width = 1.5.dp,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.8f),
                            activeGlowColor,
                            Color.White.copy(alpha = 0.3f)
                        )
                    ),
                    shape = indicatorShape
                )
        )

        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SegmentTab(
                text = "Skeleton",
                isSelected = showShimmer,
                onClick = { onToggleShimmer(true) },
                modifier = Modifier.weight(1f)
            )

            SegmentTab(
                text = "Spinner",
                isSelected = !showShimmer,
                onClick = { onToggleShimmer(false) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}