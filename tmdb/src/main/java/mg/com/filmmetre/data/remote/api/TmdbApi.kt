package mg.com.filmmetre.data.remote.api

import mg.com.filmmetre.data.remote.dto.TmdbCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbFindDto
import mg.com.filmmetre.data.remote.dto.TmdbMovieDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbPageDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonMovieCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbReviewsPageDto
import retrofit2.http.GET
import retrofit2.http.Url

interface TmdbApi {

    @GET
    suspend fun getNowPlaying(@Url url: String): TmdbPageDto

    @GET
    suspend fun getUpcoming(@Url url: String): TmdbPageDto

    @GET
    suspend fun getPopular(@Url url: String): TmdbPageDto

    @GET
    suspend fun getTopRated(@Url url: String): TmdbPageDto

    @GET
    suspend fun getMovieDetails(@Url url: String): TmdbMovieDetailsDto

    @GET
    suspend fun getMovieCredits(@Url url: String): TmdbCreditsDto

    @GET
    suspend fun getRecommendations(@Url url: String): TmdbPageDto

    @GET
    suspend fun getSimilar(@Url url: String): TmdbPageDto

    @GET
    suspend fun getPersonDetails(@Url url: String): TmdbPersonDetailsDto

    @GET
    suspend fun getPersonMovieCredits(@Url url: String): TmdbPersonMovieCreditsDto

    @GET
    suspend fun getReviews(@Url url: String): TmdbReviewsPageDto

    @GET
    suspend fun searchMovies(@Url url: String): TmdbPageDto

    @GET
    suspend fun find(@Url url: String): TmdbFindDto
}
