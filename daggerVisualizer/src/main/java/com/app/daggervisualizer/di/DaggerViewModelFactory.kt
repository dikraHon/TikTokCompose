package com.app.daggervisualizer.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.app.daggervisualizer.domain.usecase.GetMoviesUseCase
import com.app.daggervisualizer.domain.usecase.GetTokenInfoUseCase
import com.app.daggervisualizer.domain.usecase.SearchMoviesUseCase
import com.app.daggervisualizer.ui.DaggerVisualizerViewModel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DaggerViewModelFactory @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val getTokenInfoUseCase: GetTokenInfoUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DaggerVisualizerViewModel::class.java)) {
            return DaggerVisualizerViewModel(getMoviesUseCase, searchMoviesUseCase, getTokenInfoUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
