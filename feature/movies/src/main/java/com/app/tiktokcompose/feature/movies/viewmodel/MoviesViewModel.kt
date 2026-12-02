package com.app.tiktokcompose.feature.movies.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.model.TokenInfo
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetSimilarMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetSimilarMoviesUseCaseImpl
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.feature.daggervisualizer.graph.DaggerReflectionScanner
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class MoviesViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val getTokenInfoUseCase: GetTokenInfoUseCase,
    private val getSimilarMoviesUseCase: GetSimilarMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MoviesUiState())
    val uiState: StateFlow<MoviesUiState> = _uiState.asStateFlow()

    private val _similarMovies = MutableStateFlow<List<Movie>>(emptyList())
    val similarMovies: StateFlow<List<Movie>> = _similarMovies.asStateFlow()

    init {
        DaggerReflectionScanner.scan(GetSimilarMoviesUseCaseImpl::class.java)
        fetchMovies()
    }

    fun loadSimilarMovies(movieId: Long) {
        viewModelScope.launch {
            runCatching {
                getSimilarMoviesUseCase(movieId)
            }.onSuccess { movies ->
                _similarMovies.value = movies
            }
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        _uiState.update { it.copy(searchQuery = newQuery) }
        if (newQuery.isBlank()) {
            fetchFilteredMovies()
        } else {
            searchMovies(newQuery)
        }
    }

    fun searchMovies(query: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val list = searchMoviesUseCase(query = query, page = 1)
                _uiState.update { it.copy(movies = list, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        errorMessage = e.localizedMessage ?: "Search failed",
                        isLoading = false
                    )
                }
            }
        }
    }

    fun applyFilters(genres: Set<String>, yearRanges: Set<String>, sortField: String?) {
        _uiState.update {
            it.copy(
                selectedGenres = genres,
                selectedYearRanges = yearRanges,
                selectedSortField = sortField
            )
        }
        fetchFilteredMovies()
    }

    fun resetFilters() {
        _uiState.update {
            it.copy(
                selectedGenres = emptySet(),
                selectedYearRanges = emptySet(),
                selectedSortField = null
            )
        }
        fetchMovies()
    }

    fun fetchFilteredMovies() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                var list = getMoviesUseCase(page = 1)

                val state = _uiState.value
                if (state.selectedGenres.isNotEmpty()) {
                    list = list.filter { movie ->
                        movie.genres.any { g ->
                            state.selectedGenres.any { sg -> g.name.equals(sg, ignoreCase = true) }
                        }
                    }
                }

                if (state.selectedYearRanges.isNotEmpty()) {
                    list = list.filter { movie ->
                        val y = movie.year
                        state.selectedYearRanges.any { range ->
                            val parts = range.split("-").mapNotNull { it.toIntOrNull() }
                            if (parts.size == 2) {
                                y in parts[0]..parts[1]
                            } else false
                        }
                    }
                }

                state.selectedSortField?.let { field ->
                    list = when (field) {
                        "rating.kp" -> list.sortedByDescending { it.rating.kp }
                        "year" -> list.sortedByDescending { it.year }
                        "name" -> list.sortedBy { it.name }
                        else -> list
                    }
                }

                _uiState.update { it.copy(movies = list, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        errorMessage = e.localizedMessage ?: "Failed to load filtered movies",
                        isLoading = false
                    )
                }
            }
        }
    }

    fun fetchMovies() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val list = getMoviesUseCase(page = 1)
                var currentRandom = _uiState.value.randomMovie
                if (list.isNotEmpty() && currentRandom == null) {
                    currentRandom = list.shuffled().firstOrNull()
                }
                var tokenInfo: TokenInfo? = null
                try {
                    tokenInfo = getTokenInfoUseCase()
                } catch (_: Exception) {
                }

                _uiState.update {
                    it.copy(
                        movies = list,
                        randomMovie = currentRandom,
                        tokenInfo = tokenInfo ?: it.tokenInfo,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        errorMessage = e.localizedMessage ?: "Failed to load movies",
                        isLoading = false
                    )
                }
            }
        }
    }

    fun fetchRandomMovie() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRandomLoading = true) }
            try {
                val currentMovies = _uiState.value.movies
                val selected = if (currentMovies.isNotEmpty()) {
                    currentMovies.shuffled().firstOrNull()
                } else {
                    val list = getMoviesUseCase(page = (1..5).random())
                    list.shuffled().firstOrNull()
                }
                _uiState.update { it.copy(randomMovie = selected, isRandomLoading = false) }
            } catch (_: Exception) {
                _uiState.update { it.copy(isRandomLoading = false) }
            }
        }
    }
}
