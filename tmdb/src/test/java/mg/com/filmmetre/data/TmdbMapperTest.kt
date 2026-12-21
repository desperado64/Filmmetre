package mg.com.filmmetre.data

import com.google.gson.Gson
import mg.com.filmmetre.data.mapper.toDomain
import mg.com.filmmetre.data.mapper.toMovies
import mg.com.filmmetre.data.mapper.toReviews
import mg.com.filmmetre.data.remote.dto.TmdbCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbFindDto
import mg.com.filmmetre.data.remote.dto.TmdbMovieDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbPageDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbReviewsPageDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TmdbMapperTest {

    private val gson = Gson()

    @Test
    fun `maps movie page and image urls`() {
        val page = gson.fromJson(PAGE_JSON, TmdbPageDto::class.java)
        val movies = page.toMovies()

        assertEquals(2, movies.size)
        val first = movies.first()
        assertEquals(123, first.id)
        assertEquals("Film", first.title)
        assertEquals("Original Film", first.originalTitle)
        assertEquals("/poster.jpg", first.posterPath)
        assertEquals("https://image.tmdb.org/t/p/w500/poster.jpg", first.posterUrl)
        assertEquals(7.6, first.voteAverage, 0.001)
        assertEquals("8", first.roundedRating)
        assertEquals("2026-12-18", first.releaseDate)
    }

    @Test
    fun `maps movie details including long budget revenue and companies`() {
        val dto = gson.fromJson(DETAILS_JSON, TmdbMovieDetailsDto::class.java)
        val details = dto.toDomain()

        assertEquals(123, details.id)
        assertEquals("Film", details.title)
        assertEquals("tr", details.originalLanguage)
        assertEquals("2026-12-18", details.releaseDate)
        assertEquals(148, details.runtime)
        assertEquals(7.6, details.voteAverage ?: 0.0, 0.001)
        assertEquals(3000000000L, details.revenue)
        assertEquals("tt1234567", details.imdbId)
        assertEquals("Action", details.genres.first().name)
        assertEquals("United States", details.productionCountries.first().name)
        assertEquals("English", details.spokenLanguages.first().name)
        assertEquals("Producer", details.productionCompanies.first().name)
        assertEquals("https://image.tmdb.org/t/p/w500/logo.png", details.productionCompanies.first().logoUrl)
    }

    @Test
    fun `maps person credits reviews and find responses`() {
        val person = gson.fromJson(PERSON_JSON, TmdbPersonDetailsDto::class.java).toDomain()
        assertEquals(42, person.id)
        assertEquals("Actor Name", person.name)
        assertEquals("1975-05-01", person.birthday)
        assertEquals(listOf("Alias One", "Alias Two"), person.alsoKnownAs)
        assertEquals("https://image.tmdb.org/t/p/w500/profile.jpg", person.posterUrl)

        val credits = gson.fromJson(CREDITS_JSON, TmdbCreditsDto::class.java).toDomain()
        assertEquals("Character One", credits.cast.first().character)
        assertEquals("Producer", credits.crew.first().job)

        val reviews = gson.fromJson(REVIEWS_JSON, TmdbReviewsPageDto::class.java).toReviews()
        assertEquals(1, reviews.size)
        val review = reviews.first()
        assertEquals("Author", review.author)
        assertEquals(8.0, review.rating ?: 0.0, 0.001)
        assertEquals("https://image.tmdb.org/t/p/w500/avatar.jpg", review.avatarUrl)
        assertNotNull(review.updatedAt)

        val find = gson.fromJson(FIND_JSON, TmdbFindDto::class.java).toDomain()
        assertEquals(1, find.movieResults.size)
        assertEquals(123, find.movieResults.first().id)
        assertTrue(find.movieResults.first().posterUrl.endsWith("/poster.jpg"))
    }

    private companion object {
        const val PAGE_JSON = """
            {
              "page": 1,
              "results": [
                {
                  "id": 123,
                  "title": "Film",
                  "original_title": "Original Film",
                  "poster_path": "/poster.jpg",
                  "release_date": "2026-12-18",
                  "vote_average": 7.6,
                  "vote_count": 1000,
                  "overview": "Overview",
                  "original_language": "en",
                  "popularity": 123.4
                },
                {
                  "id": 124,
                  "title": "Film 2",
                  "original_title": "Original Film 2",
                  "poster_path": null,
                  "release_date": "2027-01-01",
                  "vote_average": 6.2,
                  "vote_count": 10,
                  "overview": null,
                  "original_language": "en",
                  "popularity": 20.0
                }
              ],
              "total_pages": 1,
              "total_results": 2
            }
        """

        const val DETAILS_JSON = """
            {
              "adult": false,
              "backdrop_path": "/backdrop.jpg",
              "budget": 200000000,
              "genres": [{"id": 28, "name": "Action"}],
              "homepage": "https://example.com",
              "id": 123,
              "imdb_id": "tt1234567",
              "original_language": "tr",
              "original_title": "Original Film",
              "overview": "Overview",
              "popularity": 999.5,
              "poster_path": "/poster.jpg",
              "production_companies": [
                {"id": 1, "logo_path": "/logo.png", "name": "Producer", "origin_country": "US"}
              ],
              "production_countries": [{"iso_3166_1": "US", "name": "United States"}],
              "release_date": "2026-12-18",
              "revenue": 3000000000,
              "runtime": 148,
              "spoken_languages": [{"iso_639_1": "en", "name": "English"}],
              "status": "Released",
              "tagline": "Tagline",
              "title": "Film",
              "video": false,
              "vote_average": 7.6,
              "vote_count": 1000
            }
        """

        const val PERSON_JSON = """
            {
              "birthday": "1975-05-01",
              "known_for_department": "Acting",
              "deathday": null,
              "id": 42,
              "name": "Actor Name",
              "also_known_as": ["Alias One", "Alias Two"],
              "gender": 2,
              "biography": "Biography",
              "popularity": 12.3,
              "place_of_birth": "Istanbul",
              "profile_path": "/profile.jpg",
              "adult": false,
              "imdb_id": "nm42",
              "homepage": null
            }
        """

        const val CREDITS_JSON = """
            {
              "id": 123,
              "cast": [
                {"id": 1, "name": "Actor", "character": "Character One", "profile_path": "/a.jpg", "known_for_department": "Acting"}
              ],
              "crew": [
                {"id": 2, "name": "Crew", "profile_path": null, "job": "Producer", "department": "Production"}
              ]
            }
        """

        const val REVIEWS_JSON = """
            {
              "id": 123,
              "page": 1,
              "results": [
                {
                  "id": "r1",
                  "author": "Author",
                  "author_details": {"name": "Author", "avatar_path": "/avatar.jpg", "rating": 8.0},
                  "content": "Review content",
                  "created_at": "2026-01-01T10:00:00.000Z",
                  "updated_at": "2026-01-02T10:00:00.000Z"
                }
              ],
              "total_pages": 1,
              "total_results": 1
            }
        """

        const val FIND_JSON = """
            {
              "movie_results": [
                {"id": 123, "title": "Film", "poster_path": "/poster.jpg", "release_date": "2026-12-18", "vote_average": 7.6, "vote_count": 1000}
              ],
              "person_results": []
            }
        """
    }
}
