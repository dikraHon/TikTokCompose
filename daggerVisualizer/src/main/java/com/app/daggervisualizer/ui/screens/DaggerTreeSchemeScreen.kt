package com.app.daggervisualizer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.ui.DaggerVisualizerViewModel
import com.app.daggervisualizer.ui.components.InteractiveMapView
import com.app.daggervisualizer.ui.components.TreeSchemeTopBar
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun DaggerTreeSchemeScreen(
    viewModel: DaggerVisualizerViewModel,
    onBackToMovies: () -> Unit,
    onNodeClick: (GraphNode) -> Unit
) {
    val darkBg = DaggerColors.DarkBg

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg)
            .padding(top = 50.dp, bottom = 50.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // 1. Standalone Top Bar Component
            TreeSchemeTopBar(
                injectedCount = viewModel.graphNodes.count { node -> node.isCreated },
                totalCount = viewModel.graphNodes.size,
                onBackToMovies = onBackToMovies,
            )

            // 2. Standalone Interactive Map View (Handles 2D gestures, grid & node sections without square clipping)
            InteractiveMapView(
                graphNodes = viewModel.graphNodes,
                isSimulating = viewModel.isSimulatingGraph,
                onRunSimulation = { viewModel.simulateDependencyResolution() },
                onNodeClick = onNodeClick
            )
        }
    }
}
