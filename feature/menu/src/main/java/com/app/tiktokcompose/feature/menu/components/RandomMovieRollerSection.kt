package com.app.tiktokcompose.feature.menu.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

@Composable
fun RandomMovieRollerSection(
    isLoading: Boolean,
    onRollClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentCyan = DaggerColors.AccentCyan

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "🎲 Рулетка: Случайный фильм",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        OutlinedButton(
            onClick = onRollClick,
            enabled = !isLoading,
            shape = RoundedCornerShape(8.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 8.dp
            ),
            border = BorderStroke(
                width = 1.dp,
                color = accentCyan.copy(alpha = 0.6f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    color = accentCyan,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Крутить рулетку 🎲",
                    fontSize = 12.sp,
                    color = accentCyan,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}