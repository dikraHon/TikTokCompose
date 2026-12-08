package com.app.shimmer.components.spinner

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.shimmer.components.skeleton.ShimmerCard

@Composable
fun SpinnerLoaded(
    modifier: Modifier = Modifier,
    isPulsingGlow: Boolean = true,
    onClick: () -> Unit = {}
) {
    ShimmerCard(
        modifier = modifier,
        isPulsingGlow = isPulsingGlow,
        onClick = onClick
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            FluidDropletSpinner(sizeDp = 150.dp)
        }
    }
}