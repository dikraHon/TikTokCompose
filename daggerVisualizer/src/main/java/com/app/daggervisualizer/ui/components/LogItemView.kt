package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.di.DaggerLogEntry
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun LogItemView(log: DaggerLogEntry) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DaggerColors.DarkCardBg, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = log.timestamp,
            fontSize = 11.sp,
            color = Color.Gray,
            fontFamily = FontFamily.Monospace
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = log.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = DaggerColors.AccentNeon
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = log.detail,
                fontSize = 12.sp,
                color = Color.White
            )
            if (log.codeSnippet.isNotEmpty()) {
                Text(
                    text = log.codeSnippet,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    color = DaggerColors.CodeBlue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .background(DaggerColors.CodeSnippetBg, RoundedCornerShape(6.dp))
                        .padding(8.dp)
                )
            }
        }
    }
}
