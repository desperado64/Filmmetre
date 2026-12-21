package mg.com.filmmetre.data.remote.api

import mg.com.filmmetre.data.remote.dto.ComingSoonResponseDto
import mg.com.filmmetre.data.remote.dto.InTheatersResponseDto
import mg.com.filmmetre.data.remote.dto.MovieDetailsResponseDto
import mg.com.filmmetre.data.remote.dto.PersonResponseDto
import retrofit2.http.GET
import retrofit2.http.Url

interface ImdbApi {

    @GET
    suspend fun getInTheaters(@Url url: String): InTheatersResponseDto

    @GET
    suspend fun getComingSoon(@Url url: String): ComingSoonResponseDto

    @GET
    suspend fun getMovieDetails(@Url url: String): MovieDetailsResponseDto

    @GET
    suspend fun getPersonDetails(@Url url: String): PersonResponseDto
}
