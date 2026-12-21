package mg.com.filmmetre.data

import kotlinx.coroutines.runBlocking
import mg.com.filmmetre.data.remote.api.ImdbApi
import mg.com.filmmetre.data.remote.dto.TraktAnticipatedDto
import mg.com.filmmetre.data.remote.dto.TraktBoxOfficeDto
import mg.com.filmmetre.data.remote.dto.TraktCastDto
import mg.com.filmmetre.data.remote.dto.TraktIdsDto
import mg.com.filmmetre.data.remote.dto.TraktMovieCreditCastDto
import mg.com.filmmetre.data.remote.dto.TraktMovieDto
import mg.com.filmmetre.data.remote.dto.TraktPeopleDto
import mg.com.filmmetre.data.remote.dto.TraktPersonDto
import mg.com.filmmetre.data.remote.dto.TraktPersonMoviesDto
import mg.com.filmmetre.data.remote.dto.TraktSearchResultDto
import mg.com.filmmetre.data.remote.dto.TraktTranslationDto
import mg.com.filmmetre.data.remote.dto.TraktTrendingDto
import mg.com.filmmetre.data.remote.dto.TraktWatchedDto
import mg.com.filmmetre.data.repository.ImdbRepositoryImpl
import mg.com.filmmetre.domain.repository.ImdbListType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CopyOnWriteArrayList

class ImdbRepositoryTest {

    @Test
    fun `trending list maps wrapper movies and respects limit`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val result = repository.getMovies(ImdbListType.TRENDING, "en-US", limit = 2)

        assertTrue(result.isSuccess)
        val movies = result.getOrThrow()
        assertEquals(2, movies.size)
        assertEquals(listOf("Title 1", "Title 2"), movies.map { it.title })
        assertEquals(listOf("1", "2"), movies.map { it.id })
    }

    @Test
    fun `box office anticipated popular and watched lists use correct endpoints`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        assertEquals("Box Office", repository.getMovies(ImdbListType.BOX_OFFICE, "en-US").getOrThrow().first().title)
        assertEquals("Anticipated", repository.getMovies(ImdbListType.ANTICIPATED, "en-US").getOrThrow().first().title)
        assertEquals("Popular", repository.getMovies(ImdbListType.POPULAR, "en-US").getOrThrow().first().title)
        assertEquals("Watched", repository.getMovies(ImdbListType.MOST_WATCHED, "en-US").getOrThrow().first().title)
    }

    @Test
    fun `search filters blank query and maps results`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        assertTrue(repository.searchMovies("  ", "en-US").getOrThrow().isEmpty())
        assertEquals(0, api.searchCalls.size)

        val result = repository.searchMovies("title", "en-US")
        assertTrue(result.isSuccess)
        assertEquals("Title 1", result.getOrThrow().first().title)
        assertEquals(listOf("title"), api.searchCalls)
    }

    @Test
    fun `movie details combine people and related movies and cache`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val first = repository.getMovieDetails("1", "en-US").getOrThrow()
        assertEquals("Director One", first.directors.first().name)
        assertEquals("Title tt1", first.actors.first().name)
        assertEquals(1, api.movieDetailCalls.size)
        assertEquals(1, api.moviePeopleCalls.size)
        assertEquals(1, api.relatedCalls.size)

        repository.getMovieDetails("1", "en-US").getOrThrow()
        assertEquals(1, api.movieDetailCalls.size)

        repository.getMovieDetails("1", "en-US", forceRefresh = true).getOrThrow()
        assertEquals(2, api.movieDetailCalls.size)
    }

    @Test
    fun `movie details use translation for selected language and cache per language`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val turkish = repository.getMovieDetails("1", "tr-TR").getOrThrow()
        assertEquals("Türkçe Başlık", turkish.title)
        assertEquals("Türkçe özet", turkish.plot)
        assertEquals(listOf("1:tr"), api.translationCalls)

        val english = repository.getMovieDetails("1", "en-US").getOrThrow()
        assertEquals("Title tt1", english.title)
        assertEquals(listOf("1:tr"), api.translationCalls)
    }

    @Test
    fun `person details map filmography and cache`() = runBlocking {
        val api = FakeImdbApi()
        val repository = ImdbRepositoryImpl(api)

        val person = repository.getPersonDetails("500", "en-US").getOrThrow()
        assertEquals("Jeff Bridges", person.name)
        assertEquals("19500101", person.birthDate)
        assertEquals("Title 1", person.filmographySections.first().filmography.first().title)

        repository.getPersonDetails("500", "en-US").getOrThrow()
        assertEquals(1, api.personDetailCalls.size)
    }

    @Test
    fun `api failure returns failure result`() = runBlocking {
        val api = object : FakeImdbApi() {
            override suspend fun getTrending(): List<TraktTrendingDto> {
                throw IllegalStateException("network error")
            }
        }
        val repository = ImdbRepositoryImpl(api)

        val result = repository.getMovies(ImdbListType.TRENDING, "en-US")

        assertTrue(result.isFailure)
    }

    private open class FakeImdbApi : ImdbApi {
        val movieDetailCalls = CopyOnWriteArrayList<String>()
        val moviePeopleCalls = CopyOnWriteArrayList<String>()
        val relatedCalls = CopyOnWriteArrayList<String>()
        val personDetailCalls = CopyOnWriteArrayList<String>()
        val searchCalls = CopyOnWriteArrayList<String>()
        val translationCalls = CopyOnWriteArrayList<String>()

        private fun movie(id: String, title: String = "Title $id") = TraktMovieDto(
            title = title,
            year = 2026,
            ids = TraktIdsDto(trakt = id.toIntOrNull(), slug = "slug-$id", imdb = "tt$id"),
            rating = 7.5,
            votes = 100,
            released = "2026-12-17"
        )

        override suspend fun getTrending(): List<TraktTrendingDto> =
            listOf(
                TraktTrendingDto(1, movie("1")),
                TraktTrendingDto(2, movie("2")),
                TraktTrendingDto(3, movie("3"))
            )

        override suspend fun getBoxOffice(): List<TraktBoxOfficeDto> =
            listOf(TraktBoxOfficeDto(1000, movie("1", "Box Office")))

        override suspend fun getAnticipated(): List<TraktAnticipatedDto> =
            listOf(TraktAnticipatedDto(10, movie("1", "Anticipated")))

        override suspend fun getPopular(): List<TraktMovieDto> =
            listOf(movie("1", "Popular"))

        override suspend fun getMostWatched(): List<TraktWatchedDto> =
            listOf(TraktWatchedDto(10, 20, 30, movie("1", "Watched")))

        override suspend fun getMovieDetails(id: String): TraktMovieDto {
            movieDetailCalls.add(id)
            return movie(id, "Title tt$id")
        }

        override suspend fun getMovieTranslations(
            id: String,
            language: String
        ): List<TraktTranslationDto> {
            translationCalls.add("$id:$language")
            return listOf(
                TraktTranslationDto(
                    title = "Türkçe Başlık",
                    overview = "Türkçe özet",
                    language = "tr",
                    country = "tr"
                )
            )
        }

        override suspend fun getMoviePeople(id: String): TraktPeopleDto {
            moviePeopleCalls.add(id)
            return TraktPeopleDto(
                cast = listOf(
                    TraktCastDto(
                        characters = listOf("Character"),
                        person = TraktPersonDto(
                            name = "Title tt$id",
                            ids = TraktIdsDto(trakt = 10, slug = "p10", imdb = "nm10")
                        )
                    )
                ),
                crew = mapOf(
                    "directing" to listOf(
                        mg.com.filmmetre.data.remote.dto.TraktCrewMemberDto(
                            jobs = listOf("Director"),
                            person = TraktPersonDto(
                                name = "Director One",
                                ids = TraktIdsDto(trakt = 20, slug = "p20", imdb = "nm20")
                            )
                        )
                    ),
                    "writing" to listOf(
                        mg.com.filmmetre.data.remote.dto.TraktCrewMemberDto(
                            jobs = listOf("Writer"),
                            person = TraktPersonDto(
                                name = "Writer One",
                                ids = TraktIdsDto(trakt = 30, slug = "p30", imdb = "nm30")
                            )
                        )
                    )
                )
            )
        }

        override suspend fun getRelatedMovies(id: String): List<TraktMovieDto> {
            relatedCalls.add(id)
            return listOf(movie("9", "Related"))
        }

        override suspend fun getPersonDetails(id: String): TraktPersonDto {
            personDetailCalls.add(id)
            return TraktPersonDto(
                name = "Jeff Bridges",
                ids = TraktIdsDto(trakt = 500, slug = "jeff-bridges", imdb = "nm0000313"),
                birthday = "1950-01-01",
                knownForDepartment = "Actor"
            )
        }

        override suspend fun getPersonMovies(id: String): TraktPersonMoviesDto =
            TraktPersonMoviesDto(
                cast = listOf(
                    TraktMovieCreditCastDto(
                        characters = listOf("Character"),
                        movie = movie("1")
                    )
                )
            )

        override suspend fun searchMovies(query: String): List<TraktSearchResultDto> {
            searchCalls.add(query)
            return listOf(TraktSearchResultDto(type = "movie", score = 10.0, movie = movie("1")))
        }
    }
}
