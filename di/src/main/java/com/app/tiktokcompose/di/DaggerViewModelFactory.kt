package com.app.tiktokcompose.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.feature.DaggerVisualizerViewModel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DaggerViewModelFactory @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val getTokenInfoUseCase: GetTokenInfoUseCase,
    private val getMovieCollectionsUseCase: GetMovieCollectionsUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DaggerVisualizerViewModel::class.java)) {
            return DaggerVisualizerViewModel(
                getMoviesUseCase,
                searchMoviesUseCase,
                getTokenInfoUseCase,
                getMovieCollectionsUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
