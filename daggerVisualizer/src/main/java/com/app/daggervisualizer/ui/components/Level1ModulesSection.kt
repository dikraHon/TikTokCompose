package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.di.NodeType
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun Level1ModulesSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val modules = nodes.filter { it.type == NodeType.MODULE }

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 1: Dagger 2 Configuration Modules (@Module)",
            levelColor = DaggerColors.AccentBlue
        )
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Row 1: 2 Modules
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                modifier = Modifier.fillMaxWidth()
            ) {
                modules.take(2).forEach { node ->
                    MiniNodeCard(node = node, onNodeClick = onNodeClick)
                }
            }
            // Row 2: 1 Module (Centered)
            if (modules.size > 2) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    MiniNodeCard(node = modules[2], onNodeClick = onNodeClick)
                }
            }
        }
    }
}
