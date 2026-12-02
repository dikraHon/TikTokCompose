package com.app.tiktokcompose.domain.usecase

import com.app.tiktokcompose.domain.model.TokenInfo
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface GetTokenInfoUseCase {
    suspend operator fun invoke(): TokenInfo
}

@Singleton
class GetTokenInfoUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : GetTokenInfoUseCase {
    override suspend operator fun invoke(): TokenInfo {
        return movieRepository.getTokenInfo()
    }
}
