package com.app.tiktokcompose.di

import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCaseImpl
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCaseImpl
import com.app.tiktokcompose.domain.usecase.GetSimilarMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetSimilarMoviesUseCaseImpl
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCaseImpl
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCaseImpl
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
abstract class UseCaseModule {

    @Binds
    @Singleton
    abstract fun bindGetMoviesUseCase(
        impl: GetMoviesUseCaseImpl
    ): GetMoviesUseCase

    @Binds
    @Singleton
    abstract fun bindSearchMoviesUseCase(
        impl: SearchMoviesUseCaseImpl
    ): SearchMoviesUseCase

    @Binds
    @Singleton
    abstract fun bindGetTokenInfoUseCase(
        impl: GetTokenInfoUseCaseImpl
    ): GetTokenInfoUseCase

    @Binds
    @Singleton
    abstract fun bindGetMovieCollectionsUseCase(
        impl: GetMovieCollectionsUseCaseImpl
    ): GetMovieCollectionsUseCase

    @Binds
    @Singleton
    abstract fun bindGetSimilarMoviesUseCase(
        impl: GetSimilarMoviesUseCaseImpl
    ): GetSimilarMoviesUseCase
}
