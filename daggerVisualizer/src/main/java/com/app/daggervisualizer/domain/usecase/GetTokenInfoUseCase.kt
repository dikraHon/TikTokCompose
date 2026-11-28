package com.app.daggervisualizer.domain.usecase

import com.app.daggervisualizer.data.model.TokenInfoResponse
import com.app.daggervisualizer.data.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface GetTokenInfoUseCase {
    suspend operator fun invoke(): TokenInfoResponse
}

@Singleton
class GetTokenInfoUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : GetTokenInfoUseCase {
    override suspend operator fun invoke(): TokenInfoResponse {
        return movieRepository.getTokenInfo()
    }
}
