package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.daggervisualizer.di.GraphNode

@Composable
fun AnimatedGraphCanvas(
    nodes: List<GraphNode>,
    activeNodeId: String?,
    onNodeClick: (GraphNode) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = nodes) { node ->
            GraphNodeCard(
                node = node,
                isActive = (node.id == activeNodeId) || node.isHighlighted,
                onClick = { onNodeClick(node) }
            )
        }
    }
}
