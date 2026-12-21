package mg.com.filmmetre.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mg.com.filmmetre.data.mapper.toDomain
import mg.com.filmmetre.data.mapper.toSummary
import mg.com.filmmetre.data.remote.api.TraktApi
import mg.com.filmmetre.data.remote.dto.TraktTranslationDto
import mg.com.filmmetre.domain.model.TraktMovieDetails
import mg.com.filmmetre.domain.model.TraktMovieSummary
import mg.com.filmmetre.domain.model.TraktPersonDetails
import mg.com.filmmetre.domain.repository.TraktListType
import mg.com.filmmetre.domain.repository.TraktRepository
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

class TraktRepositoryImpl(
    private val api: TraktApi
) : TraktRepository {

    private val movieCache = ConcurrentHashMap<String, TraktMovieDetails>()
    private val personCache = ConcurrentHashMap<String, TraktPersonDetails>()

    override suspend fun getMovies(
        listType: TraktListType,
        language: String,
        limit: Int
    ): Result<List<TraktMovieSummary>> = withContext(Dispatchers.IO) {
        runCatching {
            val movies = when (listType) {
                TraktListType.TRENDING -> api.getTrending().mapNotNull { it.movie }
                TraktListType.BOX_OFFICE -> api.getBoxOffice().mapNotNull { it.movie }
                TraktListType.ANTICIPATED -> api.getAnticipated().mapNotNull { it.movie }
                TraktListType.POPULAR -> api.getPopular()
                TraktListType.MOST_WATCHED -> api.getMostWatched().mapNotNull { it.movie }
            }
            movies.map { it.toSummary() }
                .filter { !it.id.isNullOrBlank() }
                .distinctBy { it.id }
                .take(limit)
        }
    }

    override suspend fun searchMovies(
        query: String,
        language: String
    ): Result<List<TraktMovieSummary>> = withContext(Dispatchers.IO) {
        runCatching {
            if (query.isBlank()) return@runCatching emptyList()
            api.searchMovies(query.trim())
                .mapNotNull { it.movie?.toSummary() }
                .filter { !it.id.isNullOrBlank() }
                .distinctBy { it.id }
        }
    }

    override suspend fun getMovieDetails(
        id: String,
        language: String,
        forceRefresh: Boolean
    ): Result<TraktMovieDetails> = withContext(Dispatchers.IO) {
        runCatching {
            if (id.isBlank()) throw IllegalArgumentException("Movie id is empty")

            val cacheKey = movieCacheKey(id, language)
            if (!forceRefresh) {
                movieCache[cacheKey]?.let { return@runCatching it }
            }

            val movie = api.getMovieDetails(id)
            val people = runCatching { api.getMoviePeople(id) }.getOrNull()
            val related = runCatching { api.getRelatedMovies(id) }.getOrNull().orEmpty()
            val translation = loadTranslation(id, language)
            val details = movie.toDomain(people, related, translation)
            movieCache[cacheKey] = details
            details
        }
    }

    override suspend fun getPersonDetails(
        id: String,
        language: String,
        forceRefresh: Boolean
    ): Result<TraktPersonDetails> = withContext(Dispatchers.IO) {
        runCatching {
            if (id.isBlank()) throw IllegalArgumentException("Person id is empty")

            val cacheKey = personCacheKey(id)
            if (!forceRefresh) {
                personCache[cacheKey]?.let { return@runCatching it }
            }

            val person = api.getPersonDetails(id)
            val credits = runCatching { api.getPersonMovies(id) }.getOrNull()
            val details = person.toDomain(credits)
            personCache[cacheKey] = details
            details
        }
    }

    private suspend fun loadTranslation(
        id: String,
        language: String
    ): TraktTranslationDto? {
        val languageCode = language.substringBefore('-').trim().lowercase(Locale.ROOT)
        if (languageCode.isBlank() || languageCode == "en") return null
        val region = language.substringAfter('-', "").trim().lowercase(Locale.ROOT)

        val translations = runCatching { api.getMovieTranslations(id, languageCode) }
            .getOrNull()
            .orEmpty()

        return translations.firstOrNull {
            it.language.equals(languageCode, ignoreCase = true) &&
                region.isNotBlank() &&
                it.country.equals(region, ignoreCase = true)
        } ?: translations.firstOrNull {
            it.language.equals(languageCode, ignoreCase = true)
        }
    }

    private fun movieCacheKey(id: String, language: String): String =
        "${id.lowercase()}|${language.trim().lowercase()}"

    private fun personCacheKey(id: String): String = id.lowercase()
}
