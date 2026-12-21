package mg.com.filmmetre.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mg.com.filmmetre.data.mapper.toDomain
import mg.com.filmmetre.data.mapper.toMovies
import mg.com.filmmetre.data.mapper.toReviews
import mg.com.filmmetre.data.remote.api.TmdbApi
import mg.com.filmmetre.data.remote.request.TmdbRequestFactory
import mg.com.filmmetre.domain.model.TmdbCredits
import mg.com.filmmetre.domain.model.TmdbFind
import mg.com.filmmetre.domain.model.TmdbMovieDetails
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.domain.model.TmdbPersonDetails
import mg.com.filmmetre.domain.model.TmdbPersonMovieCredits
import mg.com.filmmetre.domain.model.TmdbReview
import mg.com.filmmetre.domain.repository.TmdbRepository
import java.util.concurrent.ConcurrentHashMap

class TmdbRepositoryImpl(
    private val api: TmdbApi,
    private val requestFactory: TmdbRequestFactory = TmdbRequestFactory
) : TmdbRepository {

    private val movieCache = ConcurrentHashMap<String, TmdbMovieDetails>()
    private val personCache = ConcurrentHashMap<String, TmdbPersonDetails>()

    override suspend fun getNowPlaying(language: String): Result<List<TmdbMovieSummary>> =
        ioResult { api.getNowPlaying(requestFactory.nowPlaying(language)).toMovies() }

    override suspend fun getUpcoming(language: String): Result<List<TmdbMovieSummary>> =
        ioResult { api.getUpcoming(requestFactory.upcoming(language)).toMovies() }

    override suspend fun getPopular(language: String): Result<List<TmdbMovieSummary>> =
        ioResult { api.getPopular(requestFactory.popular(language)).toMovies() }

    override suspend fun getTopRated(language: String): Result<List<TmdbMovieSummary>> =
        ioResult { api.getTopRated(requestFactory.topRated(language)).toMovies() }

    override suspend fun getMovieDetails(
        id: Int,
        language: String,
        forceRefresh: Boolean
    ): Result<TmdbMovieDetails> = ioResult {
        val cacheKey = cacheKey(id, language)
        val cached = if (forceRefresh) null else movieCache[cacheKey]
        cached ?: api.getMovieDetails(requestFactory.movieDetails(id, language)).toDomain().also {
            movieCache[cacheKey] = it
        }
    }

    override suspend fun getMovieCredits(id: Int, language: String): Result<TmdbCredits> =
        ioResult { api.getMovieCredits(requestFactory.movieCredits(id, language)).toDomain() }

    override suspend fun getRecommendations(
        id: Int,
        language: String
    ): Result<List<TmdbMovieSummary>> =
        ioResult { api.getRecommendations(requestFactory.recommendations(id, language)).toMovies() }

    override suspend fun getSimilar(
        id: Int,
        language: String
    ): Result<List<TmdbMovieSummary>> =
        ioResult { api.getSimilar(requestFactory.similar(id, language)).toMovies() }

    override suspend fun getPersonDetails(
        id: Int,
        language: String,
        forceRefresh: Boolean
    ): Result<TmdbPersonDetails> = ioResult {
        val cacheKey = cacheKey(id, language)
        val cached = if (forceRefresh) null else personCache[cacheKey]
        cached ?: api.getPersonDetails(requestFactory.personDetails(id, language)).toDomain().also {
            personCache[cacheKey] = it
        }
    }

    override suspend fun getPersonMovieCredits(
        id: Int,
        language: String
    ): Result<TmdbPersonMovieCredits> =
        ioResult { api.getPersonMovieCredits(requestFactory.personMovieCredits(id, language)).toDomain() }

    override suspend fun getReviews(id: Int, language: String): Result<List<TmdbReview>> =
        ioResult { api.getReviews(requestFactory.reviews(id, language)).toReviews() }

    override suspend fun searchMovies(
        query: String,
        language: String
    ): Result<List<TmdbMovieSummary>> =
        ioResult { api.searchMovies(requestFactory.searchMovies(query, language)).toMovies() }

    override suspend fun findByImdbId(imdbId: String, language: String): Result<TmdbFind> =
        ioResult { api.find(requestFactory.find(imdbId, language)).toDomain() }

    private suspend fun <T> ioResult(block: suspend () -> T): Result<T> =
        withContext(Dispatchers.IO) { runCatching { block() } }

    private fun cacheKey(id: Int, language: String): String =
        "$id|${language.lowercase()}"
}
