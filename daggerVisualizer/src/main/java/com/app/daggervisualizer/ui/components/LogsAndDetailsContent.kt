package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.di.DaggerGraphTracker
import com.app.daggervisualizer.di.GraphNode

@Composable
fun LogsAndDetailsContent(
    selectedNode: GraphNode?,
    onCloseNode: () -> Unit,
    onExpandFullScreen: () -> Unit,
    accentCyan: Color,
    accentNeon: Color
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedNode?.let { "🔍 Node Detail: ${it.name}" } ?: "📜 Dagger DI Real-Time Logs",
                fontWeight = FontWeight.Bold,
                color = accentCyan,
                fontSize = 14.sp
            )

            if (selectedNode != null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "🔍 Полный экран",
                        color = accentCyan,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onExpandFullScreen() }
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Close",
                        color = accentNeon,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onCloseNode() }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        selectedNode?.let { node ->
            NodeDetailView(node = node)
        } ?: run {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(items = DaggerGraphTracker.logs) { log ->
                    LogItemView(log = log)
                }
            }
        }
    }
}
