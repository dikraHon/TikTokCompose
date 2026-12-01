package com.app.daggervisualizer.di

import com.app.daggervisualizer.domain.usecase.GetMoviesUseCase
import com.app.daggervisualizer.domain.usecase.GetMoviesUseCaseImpl
import com.app.daggervisualizer.domain.usecase.GetTokenInfoUseCase
import com.app.daggervisualizer.domain.usecase.GetTokenInfoUseCaseImpl
import com.app.daggervisualizer.domain.usecase.SearchMoviesUseCase
import com.app.daggervisualizer.domain.usecase.SearchMoviesUseCaseImpl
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
}
