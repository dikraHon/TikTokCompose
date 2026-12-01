package com.app.tiktokcompose.feature.menu.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.app.tiktokcompose.domain.model.TokenInfoResponse

@Composable
fun DrawerHeader(
    tokenInfo: TokenInfoResponse?,
    onRefreshData: () -> Unit
) {
    val accentCyan = DaggerColors.AccentCyan
    val accentNeon = DaggerColors.AccentNeon
    val glassCard = Color(0xFF141A29).copy(alpha = 0.85f)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Column {
            Text(
                text = "🎬 КиноПоиск Live Menu",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "api.poiskkino.dev",
                fontSize = 11.sp,
                color = accentCyan,
                fontFamily = FontFamily.Monospace
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = glassCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp, pressedElevation = 10.dp),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "⚡ API Лимит Запросов",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Осталось: ${tokenInfo?.requestsRemaining ?: "N/A"} / ${tokenInfo?.requestsLimit ?: "N/A"}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = accentNeon,
                        fontFamily = FontFamily.Monospace
                    )
                }

                IconButton(onClick = onRefreshData) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Refresh",
                        tint = accentCyan
                    )
                }
            }
        }
    }
}
