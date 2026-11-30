package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun Level0RootSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val rootNode = nodes.find { it.id == "component" } ?: return

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 0: Root Application Initialization (@Component)",
            levelColor = DaggerColors.AccentOrange
        )
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            MiniNodeCard(node = rootNode, onNodeClick = onNodeClick)
        }
    }
}
