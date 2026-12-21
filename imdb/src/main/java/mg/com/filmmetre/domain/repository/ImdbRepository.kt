package mg.com.filmmetre.domain.repository

import mg.com.filmmetre.domain.model.ImdbMovieDetails
import mg.com.filmmetre.domain.model.ImdbMovieSummary
import mg.com.filmmetre.domain.model.ImdbPersonDetails

enum class ImdbListType {
    TRENDING,
    BOX_OFFICE,
    ANTICIPATED,
    POPULAR,
    MOST_WATCHED
}

interface ImdbRepository {
    suspend fun getMovies(
        listType: ImdbListType,
        language: String,
        limit: Int = 30
    ): Result<List<ImdbMovieSummary>>

    suspend fun searchMovies(
        query: String,
        language: String
    ): Result<List<ImdbMovieSummary>>

    suspend fun getMovieDetails(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<ImdbMovieDetails>

    suspend fun getPersonDetails(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<ImdbPersonDetails>
}
