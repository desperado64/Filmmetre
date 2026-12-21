package mg.com.filmmetre.domain.usecase

import mg.com.filmmetre.domain.model.TraktMovieDetails
import mg.com.filmmetre.domain.model.TraktMovieSummary
import mg.com.filmmetre.domain.model.TraktPersonDetails
import mg.com.filmmetre.domain.repository.TraktListType
import mg.com.filmmetre.domain.repository.TraktRepository

class GetTraktMoviesUseCase(private val repository: TraktRepository) {
    suspend operator fun invoke(
        listType: TraktListType,
        language: String,
        limit: Int = 30
    ): Result<List<TraktMovieSummary>> = repository.getMovies(listType, language, limit)
}

class SearchTraktMoviesUseCase(private val repository: TraktRepository) {
    suspend operator fun invoke(query: String, language: String): Result<List<TraktMovieSummary>> =
        repository.searchMovies(query, language)
}

class GetMovieDetailsUseCase(private val repository: TraktRepository) {
    suspend operator fun invoke(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TraktMovieDetails> = repository.getMovieDetails(id, language, forceRefresh)
}

class GetPersonDetailsUseCase(private val repository: TraktRepository) {
    suspend operator fun invoke(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TraktPersonDetails> = repository.getPersonDetails(id, language, forceRefresh)
}
