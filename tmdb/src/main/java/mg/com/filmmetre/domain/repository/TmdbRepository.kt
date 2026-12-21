package mg.com.filmmetre.domain.repository

import mg.com.filmmetre.domain.model.TmdbCredits
import mg.com.filmmetre.domain.model.TmdbFind
import mg.com.filmmetre.domain.model.TmdbMovieDetails
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.domain.model.TmdbPersonDetails
import mg.com.filmmetre.domain.model.TmdbPersonMovieCredits
import mg.com.filmmetre.domain.model.TmdbReview

interface TmdbRepository {
    suspend fun getNowPlaying(language: String): Result<List<TmdbMovieSummary>>
    suspend fun getUpcoming(language: String): Result<List<TmdbMovieSummary>>
    suspend fun getPopular(language: String): Result<List<TmdbMovieSummary>>
    suspend fun getTopRated(language: String): Result<List<TmdbMovieSummary>>
    suspend fun getMovieDetails(
        id: Int,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TmdbMovieDetails>

    suspend fun getMovieCredits(id: Int, language: String): Result<TmdbCredits>
    suspend fun getRecommendations(id: Int, language: String): Result<List<TmdbMovieSummary>>
    suspend fun getSimilar(id: Int, language: String): Result<List<TmdbMovieSummary>>
    suspend fun getPersonDetails(
        id: Int,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TmdbPersonDetails>

    suspend fun getPersonMovieCredits(id: Int, language: String): Result<TmdbPersonMovieCredits>
    suspend fun getReviews(id: Int, language: String): Result<List<TmdbReview>>
    suspend fun searchMovies(query: String, language: String): Result<List<TmdbMovieSummary>>
    suspend fun findByImdbId(imdbId: String, language: String): Result<TmdbFind>
}
