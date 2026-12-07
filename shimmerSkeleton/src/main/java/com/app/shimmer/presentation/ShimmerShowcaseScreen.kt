package com.app.shimmer.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.shimmer.components.skeleton.ShimmerMovieCard
import com.app.shimmer.components.spinner.SpinnerMovieCard
import com.app.shimmer.components.switch.ShimmerHeaderControl
import com.app.shimmer.theme.ShimmerColors

@Composable
fun ShimmerShowcaseScreen(
    viewModel: ShimmerViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ShimmerColors.DarkBg)
            .padding(top = 50.dp, bottom = 50.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            ShimmerHeaderControl(
                showShimmer = uiState.isShimmerActive,
                onToggleShimmer = { viewModel.toggleShimmer(it) }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier.width(220.dp),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = uiState.isShimmerActive,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "ShimmerVSContainer"
                ) { isShimmer ->
                    if (isShimmer) {
                        ShimmerMovieCard()
                    } else {
                        SpinnerMovieCard()
                    }
                }
            }
        }
    }
}