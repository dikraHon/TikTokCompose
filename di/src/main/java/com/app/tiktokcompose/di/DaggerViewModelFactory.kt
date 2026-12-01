package com.app.tiktokcompose.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.feature.daggervisualizer.DaggerGraphViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.MoviesViewModel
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
        return when {
            modelClass.isAssignableFrom(MoviesViewModel::class.java) -> {
                MoviesViewModel(getMoviesUseCase, searchMoviesUseCase, getTokenInfoUseCase) as T
            }
            modelClass.isAssignableFrom(CollectionsViewModel::class.java) -> {
                CollectionsViewModel(getMovieCollectionsUseCase) as T
            }
            modelClass.isAssignableFrom(DaggerGraphViewModel::class.java) -> {
                DaggerGraphViewModel() as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
