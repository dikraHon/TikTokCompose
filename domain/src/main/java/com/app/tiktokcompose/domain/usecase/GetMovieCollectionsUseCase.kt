package com.app.tiktokcompose.domain.usecase

import com.app.tiktokcompose.domain.model.MovieCollectionPage
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface GetMovieCollectionsUseCase {
    suspend operator fun invoke(
        category: String? = null,
        nextCursor: String? = null,
        limit: Int = 10
    ): MovieCollectionPage
}

@Singleton
class GetMovieCollectionsUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : GetMovieCollectionsUseCase {
    override suspend operator fun invoke(
        category: String?,
        nextCursor: String?,
        limit: Int
    ): MovieCollectionPage {
        return movieRepository.getMovieCollections(
            category = category,
            nextCursor = nextCursor,
            limit = limit
        )
    }
}
