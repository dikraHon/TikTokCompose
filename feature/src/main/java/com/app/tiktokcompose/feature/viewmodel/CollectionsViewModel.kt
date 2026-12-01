package com.app.tiktokcompose.feature.viewmodel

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

    var selectedCategory by mutableStateOf<String?>(null)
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

    fun onCategoryChange(category: String?) {
        selectedCategory = category
        fetchCollections()
    }

    fun fetchCollections() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = getMovieCollectionsUseCase(category = selectedCategory, limit = 12)
                collections = response.docs
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Failed to load collections"
            } finally {
                isLoading = false
            }
        }
    }
}
