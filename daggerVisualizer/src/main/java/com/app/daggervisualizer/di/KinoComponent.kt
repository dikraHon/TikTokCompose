package com.app.daggervisualizer.di

import com.app.daggervisualizer.data.api.MovieApiService
import com.app.daggervisualizer.data.repository.MovieRepository
import com.app.daggervisualizer.domain.usecase.GetMoviesUseCase
import com.app.daggervisualizer.domain.usecase.GetTokenInfoUseCase
import com.app.daggervisualizer.domain.usecase.SearchMoviesUseCase
import com.app.daggervisualizer.ui.DaggerVisualizerViewModel
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        NetworkModule::class,
        RepositoryModule::class,
        UseCaseModule::class
    ]
)
interface KinoComponent {

    fun inject(viewModel: DaggerVisualizerViewModel)

    fun getMovieRepository(): MovieRepository
    fun getMovieApiService(): MovieApiService
    fun getGetMoviesUseCase(): GetMoviesUseCase
    fun getSearchMoviesUseCase(): SearchMoviesUseCase
    fun getGetTokenInfoUseCase(): GetTokenInfoUseCase
    fun getDaggerViewModelFactory(): DaggerViewModelFactory

    @Component.Builder
    interface Builder {
        fun networkModule(networkModule: NetworkModule): Builder
        fun repositoryModule(repositoryModule: RepositoryModule): Builder
        fun build(): KinoComponent
    }
}
