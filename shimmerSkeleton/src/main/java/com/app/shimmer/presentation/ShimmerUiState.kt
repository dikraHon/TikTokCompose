package com.app.shimmer.presentation

data class ShimmerUiState(
    val isShimmerActive: Boolean = true,
    val isPulsingGlow: Boolean = true,
    val isGridMode: Boolean = false,
    val detailsShimmerShow: Boolean = false
)