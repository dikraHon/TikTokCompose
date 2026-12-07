package com.app.shimmer.components.switch

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.shimmer.theme.ShimmerColors

@Composable
fun ShimmerHeaderControl(
    showShimmer: Boolean,
    onToggleShimmer: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxWidth()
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
}