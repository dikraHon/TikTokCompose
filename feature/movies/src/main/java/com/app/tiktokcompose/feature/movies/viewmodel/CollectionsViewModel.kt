package com.app.tiktokcompose.feature.movies.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.tiktokcompose.domain.model.MovieCollectionDto
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import kotlinx.coroutines.launch
import javax.inject.Inject

class CollectionsViewModel @Inject constructor(
    private val getMovieCollectionsUseCase: GetMovieCollectionsUseCase
) : ViewModel() {

    var selectedCategories by mutableStateOf<Set<String>>(emptySet())
        private set

    var collections by mutableStateOf<List<MovieCollectionDto>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        fetchCollections()
    }

    fun onCategoriesChange(categories: Set<String>) {
        selectedCategories = categories
        fetchCollections()
    }

    fun fetchCollections() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                if (selectedCategories.isEmpty()) {
                    val response = getMovieCollectionsUseCase(category = null, limit = 12)
                    collections = response.docs
                } else {
                    val allDocs = mutableListOf<MovieCollectionDto>()
                    for (cat in selectedCategories) {
                        val resp = getMovieCollectionsUseCase(category = cat, limit = 6)
                        allDocs.addAll(resp.docs)
                    }
                    collections = allDocs.distinctBy { it.name }
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Failed to load collections"
            } finally {
                isLoading = false
            }
        }
    }
}
