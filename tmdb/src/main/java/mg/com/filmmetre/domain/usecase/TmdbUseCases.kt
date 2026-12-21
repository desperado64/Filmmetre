package mg.com.filmmetre.domain.usecase

import mg.com.filmmetre.domain.model.TmdbCredits
import mg.com.filmmetre.domain.model.TmdbFind
import mg.com.filmmetre.domain.model.TmdbMovieDetails
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.domain.model.TmdbPersonDetails
import mg.com.filmmetre.domain.model.TmdbPersonMovieCredits
import mg.com.filmmetre.domain.model.TmdbReview
import mg.com.filmmetre.domain.repository.TmdbRepository

enum class TmdbListType {
    NOW_PLAYING,
    UPCOMING,
    POPULAR,
    TOP_RATED
}

class GetTmdbListUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(
        type: TmdbListType,
        language: String
    ): Result<List<TmdbMovieSummary>> = when (type) {
        TmdbListType.NOW_PLAYING -> repository.getNowPlaying(language)
        TmdbListType.UPCOMING -> repository.getUpcoming(language)
        TmdbListType.POPULAR -> repository.getPopular(language)
        TmdbListType.TOP_RATED -> repository.getTopRated(language)
    }
}

class GetTmdbMovieDetailsUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(
        id: Int,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TmdbMovieDetails> = repository.getMovieDetails(id, language, forceRefresh)
}

class GetTmdbMovieCreditsUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(id: Int, language: String): Result<TmdbCredits> =
        repository.getMovieCredits(id, language)
}

class GetTmdbRecommendationsUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(id: Int, language: String): Result<List<TmdbMovieSummary>> =
        repository.getRecommendations(id, language)
}

class GetTmdbSimilarUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(id: Int, language: String): Result<List<TmdbMovieSummary>> =
        repository.getSimilar(id, language)
}

class GetTmdbPersonDetailsUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(
        id: Int,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TmdbPersonDetails> = repository.getPersonDetails(id, language, forceRefresh)
}

class GetTmdbPersonMovieCreditsUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(id: Int, language: String): Result<TmdbPersonMovieCredits> =
        repository.getPersonMovieCredits(id, language)
}

class GetTmdbReviewsUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(id: Int, language: String): Result<List<TmdbReview>> =
        repository.getReviews(id, language)
}

class SearchTmdbMoviesUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(query: String, language: String): Result<List<TmdbMovieSummary>> =
        repository.searchMovies(query, language)
}

class FindTmdbByImdbIdUseCase(private val repository: TmdbRepository) {
    suspend operator fun invoke(imdbId: String, language: String): Result<TmdbFind> =
        repository.findByImdbId(imdbId, language)
}
