package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.app.daggervisualizer.di.GraphNode

@Composable
fun MapTreeContent(
    graphNodes: List<GraphNode>,
    isSimulating: Boolean,
    onRunSimulation: () -> Unit,
    onNodeClick: (GraphNode) -> Unit,
    zoomScale: Float,
    offsetX: Float,
    offsetY: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .graphicsLayer {
                scaleX = zoomScale
                scaleY = zoomScale
                translationX = offsetX
                translationY = offsetY
                transformOrigin = TransformOrigin(0.5f, 0.5f)
            },
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .wrapContentSize(align = Alignment.TopCenter, unbounded = true)
                .requiredWidth(640.dp)
                .padding(vertical = 32.dp, horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Simulation Control Banner
            SimulationControlCard(
                isSimulating = isSimulating,
                onRunSimulation = onRunSimulation
            )

            // Level 0: Root Component
            Level0RootSection(
                nodes = graphNodes,
                onNodeClick = onNodeClick
            )

            // Connecting Lines: 1 to 2 Branching
            TreeFlowConnector(
                label = "▼ Branching into Modules ▼",
                type = ConnectorType.ONE_TO_TWO
            )

            // Level 1: Modules
            Level1ModulesSection(
                nodes = graphNodes,
                onNodeClick = onNodeClick
            )

            // Connecting Lines: 2 to 2 Flow
            TreeFlowConnector(
                label = "▼ Factory @Provides & Singletons ▼",
                type = ConnectorType.TWO_TO_TWO
            )

            // Level 2: Providers & Singletons
            Level2ProvidersSection(
                nodes = graphNodes,
                onNodeClick = onNodeClick
            )

            // Connecting Lines: 2 to 2 Flow
            TreeFlowConnector(
                label = "▼ Data Layer & Use Cases ▼",
                type = ConnectorType.TWO_TO_TWO
            )

            // Level 3: Repository & Use Case Domain
            Level3DomainSection(
                nodes = graphNodes,
                onNodeClick = onNodeClick
            )

            // Connecting Lines: 2 to 1 Merging into Target ViewModel
            TreeFlowConnector(
                label = "▼ Target ViewModel Injection via DaggerViewModelFactory ▼",
                type = ConnectorType.TWO_TO_ONE
            )

            // Level 4: UI Target ViewModel
            Level4ViewModelSection(
                nodes = graphNodes,
                onNodeClick = onNodeClick
            )
        }
    }
}
