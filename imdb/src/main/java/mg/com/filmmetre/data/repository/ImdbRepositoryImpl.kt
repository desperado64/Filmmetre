package mg.com.filmmetre.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import mg.com.filmmetre.data.mapper.toDomain
import mg.com.filmmetre.domain.model.ImdbMovieDetails
import mg.com.filmmetre.domain.model.ImdbMovieSummary
import mg.com.filmmetre.domain.model.ImdbPersonDetails
import mg.com.filmmetre.domain.model.toSummary
import mg.com.filmmetre.domain.repository.ImdbRepository
import mg.com.filmmetre.data.remote.api.ImdbApi
import mg.com.filmmetre.data.remote.dto.ImdbApiErrorDto
import mg.com.filmmetre.data.remote.request.ImdbRequestFactory
import java.util.concurrent.ConcurrentHashMap

class ImdbRepositoryImpl(
    private val api: ImdbApi,
    private val requestFactory: ImdbRequestFactory = ImdbRequestFactory
) : ImdbRepository {

    private val movieCache = ConcurrentHashMap<String, ImdbMovieDetails>()
    private val personCache = ConcurrentHashMap<String, ImdbPersonDetails>()

    override suspend fun getInTheaters(language: String): Result<List<ImdbMovieSummary>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val response = api.getInTheaters(requestFactory.inTheaters(language))
                response.error.orThrow()
                val ids = response.data?.inTheaters.orEmpty()
                    .mapNotNull { it.idIMDB }
                    .distinct()

                if (ids.isEmpty()) return@runCatching emptyList()

                fetchMovieDetails(ids, language).map { it.toSummary() }
            }
        }

    override suspend fun getComingSoon(language: String, limit: Int): Result<List<ImdbMovieSummary>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val response = api.getComingSoon(requestFactory.comingSoon(language))
                response.error.orThrow()
                val ids = response.data?.comingSoon.orEmpty()
                    .flatMap { group -> group.movies.orEmpty() }
                    .mapNotNull { it.idIMDB }
                    .distinct()
                    .take(limit)

                if (ids.isEmpty()) return@runCatching emptyList()

                fetchMovieDetails(ids, language).map { it.toSummary() }
            }
        }

    override suspend fun getMovieDetails(
        id: String,
        language: String,
        forceRefresh: Boolean
    ): Result<ImdbMovieDetails> = withContext(Dispatchers.IO) {
        runCatching {
            if (id.isBlank()) throw IllegalArgumentException("Movie id is empty")

            val cacheKey = cacheKey(id, language)
            if (!forceRefresh) {
                movieCache[cacheKey]?.let { return@runCatching it }
            }

            val response = api.getMovieDetails(requestFactory.movieDetails(id, language))
            response.error.orThrow()
            val movie = response.data?.movies?.firstOrNull()
                ?: throw IllegalStateException("Movie not found: $id")
            val details = movie.toDomain()
            movieCache[cacheKey] = details
            details
        }
    }

    override suspend fun getPersonDetails(
        id: String,
        language: String,
        forceRefresh: Boolean
    ): Result<ImdbPersonDetails> = withContext(Dispatchers.IO) {
        runCatching {
            if (id.isBlank()) throw IllegalArgumentException("Person id is empty")

            val cacheKey = cacheKey(id, language)
            if (!forceRefresh) {
                personCache[cacheKey]?.let { return@runCatching it }
            }

            val response = api.getPersonDetails(requestFactory.personDetails(id, language))
            response.error.orThrow()
            val person = response.data?.names?.firstOrNull()
                ?: throw IllegalStateException("Person not found: $id")
            val details = person.toDomain()
            personCache[cacheKey] = details
            details
        }
    }

    private suspend fun fetchMovieDetails(
        ids: List<String>,
        language: String
    ): List<ImdbMovieDetails> = coroutineScope {
        val semaphore = Semaphore(MAX_CONCURRENT_DETAIL_REQUESTS)
        val details = ids.map { id ->
            async(Dispatchers.IO) {
                semaphore.withPermit {
                    getMovieDetails(id, language).getOrNull()
                }
            }
        }.awaitAll().filterNotNull()

        if (details.isEmpty()) {
            throw IllegalStateException("Could not load movie details for ${ids.size} movie ids")
        }
        details
    }

    private fun cacheKey(id: String, language: String): String =
        "$id|${language.lowercase()}"

    private fun ImdbApiErrorDto?.orThrow() {
        if (this != null) {
            throw ImdbApiException(code, message ?: "MyApiFilms API error")
        }
    }

    private companion object {
        const val MAX_CONCURRENT_DETAIL_REQUESTS = 6
    }
}

class ImdbApiException(
    val code: Int?,
    override val message: String
) : Exception(message)
