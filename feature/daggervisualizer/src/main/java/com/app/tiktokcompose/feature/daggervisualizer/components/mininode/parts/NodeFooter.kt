package com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

@Composable
internal fun NodeFooter(
    isCreated: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        DetailsBadge()

        Box(
            modifier = Modifier
                .background(
                    color = if (isCreated) DaggerColors.AccentNeon else DaggerColors.AccentOrange,
                    shape = RoundedCornerShape(8.dp),
                )
                .padding(horizontal = 8.dp, vertical = 3.dp),
        ) {
            Text(
                text = if (isCreated) "⚡ INJECTED" else "⏳ PENDING",
                fontSize = 9.5.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = Color.Black,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

@Composable
private fun DetailsBadge() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(Color(0xFF0F172A), RoundedCornerShape(8.dp))
            .border(
                width = 1.dp,
                color = DaggerColors.AccentCyan.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp),
            )
            .padding(horizontal = 7.dp, vertical = 3.dp),
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = DaggerColors.AccentCyan,
            modifier = Modifier.size(11.dp),
        )
        Spacer(modifier = Modifier.width(3.dp))
        Text(
            text = "Details",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = DaggerColors.AccentCyan,
        )
    }
}