package mg.com.filmmetre.data

import kotlinx.coroutines.runBlocking
import mg.com.filmmetre.data.remote.api.TmdbApi
import mg.com.filmmetre.data.remote.dto.TmdbCastDto
import mg.com.filmmetre.data.remote.dto.TmdbCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbCrewDto
import mg.com.filmmetre.data.remote.dto.TmdbFindDto
import mg.com.filmmetre.data.remote.dto.TmdbGenreDto
import mg.com.filmmetre.data.remote.dto.TmdbMovieDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbMovieSummaryDto
import mg.com.filmmetre.data.remote.dto.TmdbPageDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonMovieCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbReviewsPageDto
import mg.com.filmmetre.data.repository.TmdbRepositoryImpl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmdbRepositoryTest {

    @Test
    fun `movie list endpoint maps results`() = runBlocking {
        val api = FakeTmdbApi()
        val repository = TmdbRepositoryImpl(api)

        val result = repository.getNowPlaying("en-US")

        assertTrue(result.isSuccess)
        assertEquals(listOf("Film 123", "Film 124"), result.getOrThrow().map { it.title })
    }

    @Test
    fun `movie details are cached unless force refresh`() = runBlocking {
        val api = FakeTmdbApi()
        val repository = TmdbRepositoryImpl(api)

        repository.getMovieDetails(123, "en-US").getOrThrow()
        repository.getMovieDetails(123, "en-US").getOrThrow()
        assertEquals(1, api.detailsCalls)

        repository.getMovieDetails(123, "en-US", forceRefresh = true).getOrThrow()
        assertEquals(2, api.detailsCalls)
    }

    @Test
    fun `credits reviews search find and errors are handled`() = runBlocking {
        val api = FakeTmdbApi()
        val repository = TmdbRepositoryImpl(api)

        val credits = repository.getMovieCredits(123, "en-US").getOrThrow()
        assertEquals("Character", credits.cast.first().character)
        assertEquals("Producer", credits.crew.first().job)

        val reviews = repository.getReviews(123, "en-US").getOrThrow()
        assertEquals("Author", reviews.first().author)

        val search = repository.searchMovies("film", "en-US").getOrThrow()
        assertEquals(1, search.size)

        val find = repository.findByImdbId("tt123", "en-US").getOrThrow()
        assertEquals(123, find.movieResults.first().id)

        val failingApi = FakeTmdbApi(failDetails = true)
        val failingRepository = TmdbRepositoryImpl(failingApi)
        val failed = failingRepository.getMovieDetails(123, "en-US")
        assertTrue(failed.isFailure)
    }

    private class FakeTmdbApi(private val failDetails: Boolean = false) : TmdbApi {
        var detailsCalls = 0

        private fun page() = TmdbPageDto(
            page = 1,
            results = listOf(
                TmdbMovieSummaryDto(id = 123, title = "Film 123", voteAverage = 7.6),
                TmdbMovieSummaryDto(id = 124, title = "Film 124", voteAverage = 6.2)
            )
        )

        override suspend fun getNowPlaying(url: String) = page()
        override suspend fun getUpcoming(url: String) = page()
        override suspend fun getPopular(url: String) = page()
        override suspend fun getTopRated(url: String) = page()

        override suspend fun getMovieDetails(url: String): TmdbMovieDetailsDto {
            detailsCalls++
            if (failDetails) throw IllegalStateException("network error")
            return TmdbMovieDetailsDto(
                id = 123,
                title = "Film 123",
                genres = listOf(TmdbGenreDto(1, "Action")),
                runtime = 120,
                voteAverage = 7.6
            )
        }

        override suspend fun getMovieCredits(url: String) = TmdbCreditsDto(
            id = 123,
            cast = listOf(TmdbCastDto(id = 1, name = "Actor", character = "Character")),
            crew = listOf(TmdbCrewDto(id = 2, name = "Crew", job = "Producer", department = "Production"))
        )

        override suspend fun getRecommendations(url: String) = page()
        override suspend fun getSimilar(url: String) = page()

        override suspend fun getPersonDetails(url: String) = TmdbPersonDetailsDto(
            id = 42,
            name = "Person",
            alsoKnownAs = listOf("Alias")
        )

        override suspend fun getPersonMovieCredits(url: String) = TmdbPersonMovieCreditsDto(id = 42)
        override suspend fun getReviews(url: String) = TmdbReviewsPageDto(
            id = 123,
            results = listOf(
                mg.com.filmmetre.data.remote.dto.TmdbReviewDto(
                    id = "r1",
                    author = "Author",
                    content = "Content",
                    updatedAt = "2026-01-02T10:00:00.000Z"
                )
            )
        )

        override suspend fun searchMovies(url: String) = TmdbPageDto(
            results = listOf(TmdbMovieSummaryDto(id = 999, title = "Found"))
        )

        override suspend fun find(url: String) = TmdbFindDto(
            movieResults = listOf(TmdbMovieSummaryDto(id = 123, title = "Film"))
        )
    }
}
