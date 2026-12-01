package com.app.tiktokcompose.di

import com.app.tiktokcompose.data.api.MovieApiService
import com.app.tiktokcompose.domain.repository.MovieRepository
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.feature.daggervisualizer.DaggerGraphViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.MoviesViewModel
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

    fun inject(viewModel: MoviesViewModel)
    fun inject(viewModel: CollectionsViewModel)
    fun inject(viewModel: DaggerGraphViewModel)

    fun getMovieRepository(): MovieRepository
    fun getMovieApiService(): MovieApiService
    fun getGetMoviesUseCase(): GetMoviesUseCase
    fun getSearchMoviesUseCase(): SearchMoviesUseCase
    fun getGetTokenInfoUseCase(): GetTokenInfoUseCase
    fun getGetMovieCollectionsUseCase(): GetMovieCollectionsUseCase
    fun getDaggerViewModelFactory(): DaggerViewModelFactory

    @Component.Builder
    interface Builder {
        fun networkModule(networkModule: NetworkModule): Builder
        fun repositoryModule(repositoryModule: RepositoryModule): Builder
        fun build(): KinoComponent
    }
}
