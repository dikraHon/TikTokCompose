package com.app.tiktokcompose.feature.movies.viewmodel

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

    var selectedGenres by mutableStateOf<Set<String>>(emptySet())
        private set

    var selectedYearRanges by mutableStateOf<Set<String>>(emptySet())
        private set

    var selectedSortField by mutableStateOf<String?>(null)
        private set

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
            if (selectedGenres.isNotEmpty()) count += selectedGenres.size
            if (selectedYearRanges.isNotEmpty()) count += selectedYearRanges.size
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

    fun applyFilters(genres: Set<String>, yearRanges: Set<String>, sortField: String?) {
        selectedGenres = genres
        selectedYearRanges = yearRanges
        selectedSortField = sortField
        fetchFilteredMovies()
    }

    fun resetFilters() {
        selectedGenres = emptySet()
        selectedYearRanges = emptySet()
        selectedSortField = null
        fetchMovies()
    }

    fun fetchFilteredMovies() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                var list = getMoviesUseCase(page = 1)

                if (selectedGenres.isNotEmpty()) {
                    list = list.filter { movie ->
                        movie.genres?.any { g ->
                            selectedGenres.any { sg -> g.name.equals(sg, ignoreCase = true) }
                        } == true
                    }
                }

                if (selectedYearRanges.isNotEmpty()) {
                    list = list.filter { movie ->
                        val y = movie.year ?: 0
                        selectedYearRanges.any { range ->
                            val parts = range.split("-").mapNotNull { it.toIntOrNull() }
                            if (parts.size == 2) {
                                y in parts[0]..parts[1]
                            } else false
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
