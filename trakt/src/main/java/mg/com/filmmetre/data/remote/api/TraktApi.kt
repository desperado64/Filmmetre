package mg.com.filmmetre.data.remote.api

import mg.com.filmmetre.data.remote.dto.TraktAnticipatedDto
import mg.com.filmmetre.data.remote.dto.TraktBoxOfficeDto
import mg.com.filmmetre.data.remote.dto.TraktMovieDto
import mg.com.filmmetre.data.remote.dto.TraktPeopleDto
import mg.com.filmmetre.data.remote.dto.TraktPersonDto
import mg.com.filmmetre.data.remote.dto.TraktPersonMoviesDto
import mg.com.filmmetre.data.remote.dto.TraktSearchResultDto
import mg.com.filmmetre.data.remote.dto.TraktTranslationDto
import mg.com.filmmetre.data.remote.dto.TraktTrendingDto
import mg.com.filmmetre.data.remote.dto.TraktWatchedDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TraktApi {

    @GET("movies/trending?extended=full&limit=30")
    suspend fun getTrending(): List<TraktTrendingDto>

    @GET("movies/boxoffice?extended=full")
    suspend fun getBoxOffice(): List<TraktBoxOfficeDto>

    @GET("movies/anticipated?extended=full&limit=30")
    suspend fun getAnticipated(): List<TraktAnticipatedDto>

    @GET("movies/popular?extended=full&limit=30")
    suspend fun getPopular(): List<TraktMovieDto>

    @GET("movies/watched/weekly?extended=full&limit=30")
    suspend fun getMostWatched(): List<TraktWatchedDto>

    @GET("movies/{id}?extended=full")
    suspend fun getMovieDetails(@Path("id") id: String): TraktMovieDto

    @GET("movies/{id}/translations/{language}")
    suspend fun getMovieTranslations(
        @Path("id") id: String,
        @Path("language") language: String
    ): List<TraktTranslationDto>

    @GET("movies/{id}/people?extended=full")
    suspend fun getMoviePeople(@Path("id") id: String): TraktPeopleDto

    @GET("movies/{id}/related?extended=full")
    suspend fun getRelatedMovies(@Path("id") id: String): List<TraktMovieDto>

    @GET("people/{id}?extended=full")
    suspend fun getPersonDetails(@Path("id") id: String): TraktPersonDto

    @GET("people/{id}/movies?extended=full")
    suspend fun getPersonMovies(@Path("id") id: String): TraktPersonMoviesDto

    @GET("search/movie?extended=full&limit=30")
    suspend fun searchMovies(@Query("query") query: String): List<TraktSearchResultDto>
}
