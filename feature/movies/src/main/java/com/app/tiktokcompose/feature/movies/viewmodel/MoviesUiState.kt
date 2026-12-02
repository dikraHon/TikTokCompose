package com.app.tiktokcompose.feature.movies.viewmodel

import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.model.TokenInfo

data class MoviesUiState(
    val movies: List<Movie> = emptyList(),
    val randomMovie: Movie? = null,
    val searchQuery: String = "",
    val selectedGenres: Set<String> = emptySet(),
    val selectedYearRanges: Set<String> = emptySet(),
    val selectedSortField: String? = null,
    val tokenInfo: TokenInfo? = null,
    val isLoading: Boolean = false,
    val isRandomLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val activeFilterCount: Int
        get() {
            var count = 0
            if (selectedGenres.isNotEmpty()) count += selectedGenres.size
            if (selectedYearRanges.isNotEmpty()) count += selectedYearRanges.size
            if (selectedSortField != null) count++
            return count
        }
}
