package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun NodeDetailView(node: GraphNode) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DaggerColors.DarkCardBg, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Type: ${node.type.name}",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Annotation: ${node.annotation}",
            color = DaggerColors.AccentCyan,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = node.description,
            color = Color.LightGray,
            fontSize = 13.sp
        )
        if (node.dependencies.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Dependencies: ${node.dependencies.joinToString(", ")}",
                color = DaggerColors.AccentOrange,
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp
            )
        }
    }
}
