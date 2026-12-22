package mg.com.filmmetre.domain.repository

import mg.com.filmmetre.domain.model.TraktMovieDetails
import mg.com.filmmetre.domain.model.TraktMovieSummary
import mg.com.filmmetre.domain.model.TraktPersonDetails

enum class TraktListType {
    TRENDING,
    BOX_OFFICE,
    ANTICIPATED,
    POPULAR,
    MOST_WATCHED
}

interface TraktRepository {
    suspend fun getMovies(
        listType: TraktListType,
        language: String,
        limit: Int = 30
    ): Result<List<TraktMovieSummary>>

    suspend fun searchMovies(
        query: String,
        language: String
    ): Result<List<TraktMovieSummary>>

    suspend fun getMovieDetails(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TraktMovieDetails>

    suspend fun getPersonDetails(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<TraktPersonDetails>
}
