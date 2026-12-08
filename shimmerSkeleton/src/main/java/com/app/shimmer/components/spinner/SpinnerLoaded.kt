package com.app.shimmer.components.spinner

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.shimmer.components.skeleton.ShimmerCard

@Composable
fun SpinnerLoaded(
    modifier: Modifier = Modifier,
    isPulsingGlow: Boolean = true,
    progress: Float? = null,
    onClick: () -> Unit = {}
) {
    var splashTrigger by remember { mutableIntStateOf(0) }

    ShimmerCard(
        modifier = modifier,
        isPulsingGlow = isPulsingGlow,
        onClick = {
            splashTrigger++
            onClick()
        }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            FluidDropletSpinner(
                sizeDp = 150.dp,
                progress = progress,
                splashTrigger = splashTrigger
            )
        }
    }
}