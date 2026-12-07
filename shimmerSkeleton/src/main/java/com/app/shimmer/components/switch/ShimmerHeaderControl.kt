package com.app.shimmer.components.switch

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shimmer.theme.ShimmerColors

@Composable
fun ShimmerHeaderControl(
    showShimmer: Boolean,
    onToggleShimmer: (Boolean) -> Unit,
    isPulsingGlow: Boolean,
    onTogglePulsingGlow: (Boolean) -> Unit,
    isGridMode: Boolean,
    onToggleGridMode: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (showShimmer) "Shimmer Skeleton" else "Spinner Loading",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.width(12.dp))
            Switch(
                checked = showShimmer,
                onCheckedChange = onToggleShimmer,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = ShimmerColors.AccentCyan,
                    checkedTrackColor = ShimmerColors.DarkContainer,
                    uncheckedThumbColor = ShimmerColors.AccentGold,
                    uncheckedTrackColor = ShimmerColors.DarkContainer
                )
            )
        }

        if (showShimmer) {
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                ControlChip(
                    label = "💓 Pulse Glow",
                    isActive = isPulsingGlow,
                    onClick = { onTogglePulsingGlow(!isPulsingGlow) }
                )
                Spacer(modifier = Modifier.width(12.dp))
                ControlChip(
                    label = "🔀 Staggered Grid",
                    isActive = isGridMode,
                    onClick = { onToggleGridMode(!isGridMode) }
                )
            }
        }
    }
}

@Composable
private fun ControlChip(
    label: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (isActive) ShimmerColors.AccentCyan.copy(alpha = 0.25f)
                else Color.White.copy(alpha = 0.08f)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (isActive) ShimmerColors.AccentCyan else Color.LightGray
        )
    }
}