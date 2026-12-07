package com.app.shimmer.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ShimmerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ShimmerUiState())
    val uiState: StateFlow<ShimmerUiState> = _uiState.asStateFlow()

    fun toggleShimmer(isActive: Boolean) {
        _uiState.update { it.copy(isShimmerActive = isActive) }
    }

    fun togglePulsingGlow(isPulsing: Boolean) {
        _uiState.update { it.copy(isPulsingGlow = isPulsing) }
    }

    fun toggleGridMode(isGrid: Boolean) {
        _uiState.update { it.copy(isGridMode = isGrid, detailsShimmerShow = false) }
    }

    fun toggleDetailsShow(show: Boolean) {
        _uiState.update { it.copy(detailsShimmerShow = show) }
    }
}