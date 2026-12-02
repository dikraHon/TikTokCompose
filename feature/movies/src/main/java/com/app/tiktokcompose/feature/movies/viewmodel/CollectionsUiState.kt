package com.app.tiktokcompose.feature.movies.viewmodel

import com.app.tiktokcompose.domain.model.MovieCollection

data class CollectionsUiState(
    val collections: List<MovieCollection> = emptyList(),
    val selectedCategories: Set<String> = emptySet(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
