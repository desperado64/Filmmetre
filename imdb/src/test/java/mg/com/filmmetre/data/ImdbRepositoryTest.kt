package mg.com.filmmetre.data

import kotlinx.coroutines.runBlocking
import mg.com.filmmetre.data.remote.api.ImdbApi
import mg.com.filmmetre.data.remote.dto.ComingSoonDataDto
import mg.com.filmmetre.data.remote.dto.ComingSoonGroupDto
import mg.com.filmmetre.data.remote.dto.ComingSoonResponseDto
import mg.com.filmmetre.data.remote.dto.IdOnlyDto
import mg.com.filmmetre.data.remote.dto.ImdbApiErrorDto
import mg.com.filmmetre.data.remote.dto.InTheatersDataDto
import mg.com.filmmetre.data.remote.dto.InTheatersResponseDto
import mg.com.filmmetre.data.remote.dto.MovieDetailsResponseDto
import mg.com.filmmetre.data.remote.dto.MovieDto
import mg.com.filmmetre.data.remote.dto.MoviesDataDto
import mg.com.filmmetre.data.remote.dto.NameDto
import mg.com.filmmetre.data.remote.dto.NamesDataDto
import mg.com.filmmetre.data.remote.dto.PersonResponseDto
import mg.com.filmmetre.data.repository.ImdbApiException
import mg.com.filmmetre.data.repository.ImdbRepositoryImpl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CopyOnWriteArrayList

class ImdbRepositoryTest {

    @Test
    fun `in theaters resolves ids to movie details`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val result = repository.getInTheaters("en-US")

        assertTrue(result.isSuccess)
        val movies = result.getOrThrow()
        assertEquals(2, movies.size)
        assertEquals(listOf("Title tt1", "Title tt2"), movies.map { it.title })
        assertEquals(2, api.movieDetailCalls.size)
        assertTrue(api.movieDetailCalls.any { it.contains("idIMDB=tt1") })
        assertTrue(api.movieDetailCalls.any { it.contains("idIMDB=tt2") })
    }

    @Test
    fun `coming soon flattens groups and respects limit`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val result = repository.getComingSoon("en-US", limit = 2)

        assertTrue(result.isSuccess)
        assertEquals(2, result.getOrThrow().size)
        assertEquals(2, api.movieDetailCalls.size)
    }

    @Test
    fun `movie details are cached unless force refresh`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        repository.getMovieDetails("tt1", "en-US").getOrThrow()
        repository.getMovieDetails("tt1", "en-US").getOrThrow()
        assertEquals(1, api.movieDetailCalls.size)

        repository.getMovieDetails("tt1", "en-US", forceRefresh = true).getOrThrow()
        assertEquals(2, api.movieDetailCalls.size)
    }

    @Test
    fun `api error envelope becomes failure`() = runBlocking {
        val api = object : FakeImdbApi() {
            override suspend fun getMovieDetails(url: String): MovieDetailsResponseDto =
                MovieDetailsResponseDto(error = ImdbApiErrorDto(401, "Token required"))
        }
        val repository = ImdbRepositoryImpl(api)

        val result = repository.getMovieDetails("tt1", "en-US")

        assertTrue(result.isFailure)
        val error = result.exceptionOrNull()
        assertTrue(error is ImdbApiException)
        assertEquals(401, (error as ImdbApiException).code)
        assertEquals("Token required", error.message)
    }

    @Test
    fun `person details are mapped from response`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val result = repository.getPersonDetails("nm1", "en-US")

        assertTrue(result.isSuccess)
        val person = result.getOrThrow()
        assertEquals("Leonardo DiCaprio", person.name)
        assertEquals("19741111", person.birthDate)
        assertEquals("tt0883073", person.filmographySections.first().filmography.first().id)
    }

    private open class FakeImdbApi : ImdbApi {
        val movieDetailCalls = CopyOnWriteArrayList<String>()

        override suspend fun getInTheaters(url: String): InTheatersResponseDto =
            InTheatersResponseDto(
                data = InTheatersDataDto(
                    inTheaters = listOf(IdOnlyDto("tt1"), IdOnlyDto("tt2"))
                )
            )

        override suspend fun getComingSoon(url: String): ComingSoonResponseDto =
            ComingSoonResponseDto(
                data = ComingSoonDataDto(
                    comingSoon = listOf(
                        ComingSoonGroupDto("20261222", listOf(IdOnlyDto("tt1"), IdOnlyDto("tt2"))),
                        ComingSoonGroupDto("20261223", listOf(IdOnlyDto("tt3")))
                    )
                )
            )

        override suspend fun getMovieDetails(url: String): MovieDetailsResponseDto {
            movieDetailCalls.add(url)
            val id = Regex("idIMDB=([^&]+)").find(url)?.groupValues?.get(1) ?: "unknown"
            return MovieDetailsResponseDto(
                data = MoviesDataDto(
                    movies = listOf(
                        MovieDto(
                            idIMDB = id,
                            title = "Title $id",
                            year = "2026",
                            releaseDate = "20261222",
                            runtime = "100",
                            rating = "7.5",
                            urlPoster = "https://example.com/$id.jpg"
                        )
                    )
                )
            )
        }

        override suspend fun getPersonDetails(url: String): PersonResponseDto =
            PersonResponseDto(
                data = NamesDataDto(
                    names = listOf(
                        NameDto(
                            idIMDB = "nm1",
                            name = "Leonardo DiCaprio",
                            bornDeath = mg.com.filmmetre.data.remote.dto.BornDeathDto(
                                birthdate = "19741111",
                                placeOfBirth = "Hollywood"
                            ),
                            filmographies = listOf(
                                mg.com.filmmetre.data.remote.dto.FilmographySectionDto(
                                    section = "Writer",
                                    filmography = listOf(
                                        mg.com.filmmetre.data.remote.dto.FilmographyItemDto(
                                            imdbId = "tt0883073",
                                            title = "Greensburg",
                                            year = "2008"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
    }
}
