package com.app.tiktokcompose.feature.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.model.TokenInfoResponse
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import kotlinx.coroutines.launch
import javax.inject.Inject

class MoviesViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val getTokenInfoUseCase: GetTokenInfoUseCase
) : ViewModel() {

    var movies by mutableStateOf<List<MovieDto>>(emptyList())
        private set

    var searchQuery by mutableStateOf("")
        private set

    var selectedGenre by mutableStateOf<String?>(null)
        private set

    var selectedYearRange by mutableStateOf<String?>(null)
        private set

    var selectedSortField by mutableStateOf<String?>(null)
        private set

    var isFilterBottomSheetOpen by mutableStateOf(false)

    var randomMovie by mutableStateOf<MovieDto?>(null)
        private set

    var isRandomLoading by mutableStateOf(false)
        private set

    var tokenInfo by mutableStateOf<TokenInfoResponse?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    val activeFilterCount: Int
        get() {
            var count = 0
            if (selectedGenre != null) count++
            if (selectedYearRange != null) count++
            if (selectedSortField != null) count++
            return count
        }

    init {
        fetchMovies()
    }

    fun onSearchQueryChange(newQuery: String) {
        searchQuery = newQuery
        if (newQuery.isBlank()) {
            fetchFilteredMovies()
        } else {
            searchMovies(newQuery)
        }
    }

    fun searchMovies(query: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val list = searchMoviesUseCase(query = query, page = 1)
                movies = list
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Search failed"
            } finally {
                isLoading = false
            }
        }
    }

    fun applyFilters(genre: String?, yearRange: String?, sortField: String?) {
        selectedGenre = genre
        selectedYearRange = yearRange
        selectedSortField = sortField
        isFilterBottomSheetOpen = false
        fetchFilteredMovies()
    }

    fun resetFilters() {
        selectedGenre = null
        selectedYearRange = null
        selectedSortField = null
        isFilterBottomSheetOpen = false
        fetchMovies()
    }

    fun fetchFilteredMovies() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                var list = getMoviesUseCase(page = 1)

                selectedGenre?.let { genre ->
                    list = list.filter { movie ->
                        movie.genres?.any { g -> g.name?.equals(genre, ignoreCase = true) == true } == true
                    }
                }

                selectedYearRange?.let { range ->
                    val parts = range.split("-").mapNotNull { it.toIntOrNull() }
                    if (parts.size == 2) {
                        val minYear = parts[0]
                        val maxYear = parts[1]
                        list = list.filter { movie ->
                            val y = movie.year ?: 0
                            y in minYear..maxYear
                        }
                    }
                }

                selectedSortField?.let { field ->
                    list = when (field) {
                        "rating.kp" -> list.sortedByDescending { it.rating?.kp ?: 0.0 }
                        "year" -> list.sortedByDescending { it.year ?: 0 }
                        "name" -> list.sortedBy { it.name ?: "" }
                        else -> list
                    }
                }

                movies = list
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Failed to load filtered movies"
            } finally {
                isLoading = false
            }
        }
    }

    fun fetchMovies() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val list = getMoviesUseCase(page = 1)
                movies = list
                if (movies.isNotEmpty() && randomMovie == null) {
                    randomMovie = movies.shuffled().firstOrNull()
                }
                try {
                    tokenInfo = getTokenInfoUseCase()
                } catch (_: Exception) {
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Failed to load movies"
            } finally {
                isLoading = false
            }
        }
    }

    fun fetchRandomMovie() {
        viewModelScope.launch {
            isRandomLoading = true
            try {
                if (movies.isNotEmpty()) {
                    randomMovie = movies.shuffled().firstOrNull()
                } else {
                    val list = getMoviesUseCase(page = (1..5).random())
                    randomMovie = list.shuffled().firstOrNull()
                }
            } catch (_: Exception) {
            } finally {
                isRandomLoading = false
            }
        }
    }
}
