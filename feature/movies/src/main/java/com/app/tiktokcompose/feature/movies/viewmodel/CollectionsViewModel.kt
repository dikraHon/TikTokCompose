package com.app.tiktokcompose.feature.movies.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.tiktokcompose.domain.model.MovieCollection
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class CollectionsViewModel @Inject constructor(
    private val getMovieCollectionsUseCase: GetMovieCollectionsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CollectionsUiState())
    val uiState: StateFlow<CollectionsUiState> = _uiState.asStateFlow()

    init {
        fetchCollections()
    }

    fun onCategoriesChange(categories: Set<String>) {
        _uiState.update { it.copy(selectedCategories = categories) }
        fetchCollections()
    }

    fun fetchCollections() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val selected = _uiState.value.selectedCategories
                if (selected.isEmpty()) {
                    val response = getMovieCollectionsUseCase(category = null, limit = 12)
                    _uiState.update { it.copy(collections = response.collections, isLoading = false) }
                } else {
                    val allDocs = mutableListOf<MovieCollection>()
                    for (cat in selected) {
                        val resp = getMovieCollectionsUseCase(category = cat, limit = 6)
                        allDocs.addAll(resp.collections)
                    }
                    val unique = allDocs.distinctBy { it.name }
                    _uiState.update { it.copy(collections = unique, isLoading = false) }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        errorMessage = e.localizedMessage ?: "Failed to load collections",
                        isLoading = false
                    )
                }
            }
        }
    }
}
