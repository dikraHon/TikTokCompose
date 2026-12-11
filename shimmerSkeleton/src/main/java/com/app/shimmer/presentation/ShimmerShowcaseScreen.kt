package com.app.shimmer.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.shimmer.components.skeleton.ShimmerCard
import com.app.shimmer.components.spinner.SpinnerLoaded
import com.app.shimmer.components.switch.ShimmerHeaderControl
import com.app.shimmer.theme.ShimmerColors

@Composable
fun ShimmerShowcaseScreen(
    viewModel: ShimmerViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ShimmerColors.DarkBg)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 50.dp, bottom = 20.dp, start = 16.dp, end = 16.dp)
        ) {
            ShimmerHeaderControl(
                showShimmer = uiState.isShimmerActive,
                onToggleShimmer = { viewModel.toggleShimmer(it) },
                isPulsingGlow = uiState.isPulsingGlow,
                onTogglePulsingGlow = { viewModel.togglePulsingGlow(it) },
                isGridMode = uiState.isGridMode,
                onToggleGridMode = { viewModel.toggleGridMode(it) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = Pair(uiState.isShimmerActive, uiState.isGridMode),
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "ShimmerDisplayMode"
                ) { (isShimmer, isGrid) ->
                    if (!isShimmer) {
                        Box(
                            modifier = Modifier.width(220.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            SpinnerLoaded()
                        }
                    } else if (isGrid) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(scrollState)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Box(modifier = Modifier.weight(1f)) {
                                    ShimmerCard(
                                        modifier = Modifier.height(220.dp),
                                        isPulsingGlow = uiState.isPulsingGlow,
                                        staggerDelayMillis = 0,
                                        onClick = { viewModel.toggleDetailsShow(true) }
                                    )
                                }
                                Box(modifier = Modifier.weight(1f)) {
                                    ShimmerCard(
                                        modifier = Modifier.height(220.dp),
                                        isPulsingGlow = uiState.isPulsingGlow,
                                        staggerDelayMillis = 200,
                                        onClick = { viewModel.toggleDetailsShow(true) }
                                    )
                                }
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Box(modifier = Modifier.weight(1f)) {
                                    ShimmerCard(
                                        modifier = Modifier.height(220.dp),
                                        isPulsingGlow = uiState.isPulsingGlow,
                                        staggerDelayMillis = 400,
                                        onClick = { viewModel.toggleDetailsShow(true) }
                                    )
                                }
                                Box(modifier = Modifier.weight(1f)) {
                                    ShimmerCard(
                                        modifier = Modifier.height(220.dp),
                                        isPulsingGlow = uiState.isPulsingGlow,
                                        staggerDelayMillis = 600,
                                        onClick = { viewModel.toggleDetailsShow(true) }
                                    )
                                }
                            }
                        }
                    } else {
                        Box(
                            modifier = Modifier.width(220.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            ShimmerCard(
                                isPulsingGlow = uiState.isPulsingGlow,
                                staggerDelayMillis = 0,
                                onClick = { viewModel.toggleDetailsShow(true) }
                            )
                        }
                    }
                }
            }

            Text(
                text = "version 1.0",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray.copy(alpha = 0.5f),
                letterSpacing = 1.5.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.padding(bottom = 30.dp))
        }

        ShimmerDetailsOverlay(
            isVisible = uiState.detailsShimmerShow,
            isPulsingGlow = uiState.isPulsingGlow,
            onClose = { viewModel.toggleDetailsShow(false) }
        )
    }
}