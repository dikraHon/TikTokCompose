package com.app.shimmer.components.switch

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState

@Composable
fun ShimmerHeaderControl(
    showShimmer: Boolean,
    onToggleShimmer: (Boolean) -> Unit,
    isPulsingGlow: Boolean,
    onTogglePulsingGlow: (Boolean) -> Unit,
    isGridMode: Boolean,
    onToggleGridMode: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
    ) {
        HolographicSegmentedToggle(
            showShimmer = showShimmer,
            onToggleShimmer = onToggleShimmer,
            hazeState = hazeState
        )

        if (showShimmer) {
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                ControlChip(
                    label = "Pulse Glow",
                    isActive = isPulsingGlow,
                    onClick = { onTogglePulsingGlow(!isPulsingGlow) }
                )
                Spacer(modifier = Modifier.width(12.dp))
                ControlChip(
                    label = "Staggered Grid",
                    isActive = isGridMode,
                    onClick = { onToggleGridMode(!isGridMode) }
                )
            }
        }
    }
}