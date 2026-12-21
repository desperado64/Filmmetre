package mg.com.filmmetre.data

import com.google.gson.Gson
import mg.com.filmmetre.data.mapper.toDomain
import mg.com.filmmetre.data.mapper.toSummary
import mg.com.filmmetre.data.remote.dto.TraktPeopleDto
import mg.com.filmmetre.data.remote.dto.TraktMovieDto
import mg.com.filmmetre.data.remote.dto.TraktPersonDto
import mg.com.filmmetre.data.remote.dto.TraktPersonMoviesDto
import mg.com.filmmetre.data.remote.dto.TraktTrendingDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TraktMapperTest {

    private val gson = Gson()

    @Test
    fun `maps trakt movie summary and normalizes image url`() {
        val wrapper = gson.fromJson(TRENDING_JSON, TraktTrendingDto::class.java)
        val movie = wrapper.movie!!.toSummary()

        assertEquals("12601", movie.id)
        assertEquals("TRON: Legacy", movie.title)
        assertEquals(2010, movie.year)
        assertEquals("17.12.2010", movie.releaseDate)
        assertEquals("https://walter-r2.trakt.tv/poster.webp", movie.posterUrl)
        assertEquals(7.335, movie.rating ?: 0.0, 0.001)
        assertEquals("7.34", movie.formattedRating)
    }

    @Test
    fun `maps trakt movie details with people and related movies`() {
        val movie = gson.fromJson(MOVIE_JSON, TraktMovieDto::class.java)
        val people = gson.fromJson(PEOPLE_JSON, TraktPeopleDto::class.java)
        val related = gson.fromJson(RELATED_JSON, Array<TraktMovieDto>::class.java).toList()

        val details = movie.toDomain(people, related)

        assertEquals("12601", details.id)
        assertEquals("tt1104001", details.imdbId)
        assertEquals("TRON: Legacy", details.title)
        assertEquals("2010", details.formattedYear)
        assertEquals("17.12.2010", details.releaseDate)
        assertEquals(125, details.runtimeMinutes)
        assertEquals(7.9, details.rating ?: 0.0, 0.001)
        assertEquals(12345, details.votes)
        assertEquals("PG", details.rated)
        assertNull(details.metascore)
        assertEquals("https://www.imdb.com/title/tt1104001/", details.imdbUrl)
        assertEquals("https://walter-r2.trakt.tv/poster.webp", details.posterUrl)
        assertEquals(listOf("Adventure", "Science Fiction"), details.genres)
        assertTrue(details.countries.isNotEmpty())
        assertTrue(details.languages.isNotEmpty())
        assertEquals("Overview", details.plot)

        val director = details.directors.first()
        assertEquals("100", director.id)
        assertEquals("Joseph Kosinski", director.name)
        assertEquals("Writer Person", details.writers.first().name)

        val actor = details.actors.first()
        assertEquals("200", actor.id)
        assertEquals("Jeff Bridges", actor.name)
        assertEquals("Kevin Flynn, CLU", actor.character)
        assertEquals("https://walter-r2.trakt.tv/person.webp", actor.photoUrl)

        assertEquals("101", details.similarMovies.first().id)
        assertEquals("Oblivion", details.similarMovies.first().name)
        assertEquals("https://youtube.com/watch?v=test", details.trailer?.videoUrl)
    }

    @Test
    fun `maps trakt person and filmography sections`() {
        val person = gson.fromJson(PERSON_JSON, TraktPersonDto::class.java)
        val credits = gson.fromJson(PERSON_MOVIES_JSON, TraktPersonMoviesDto::class.java)

        val details = person.toDomain(credits)

        assertEquals("500", details.id)
        assertEquals("Jeff Bridges", details.name)
        assertEquals("19500101", details.birthDate)
        assertNull(details.deathDate)
        assertEquals("Actor", details.actorActress)
        assertEquals("Los Angeles, California, USA", details.placeOfBirth)
        assertEquals("https://walter-r2.trakt.tv/person.webp", details.photoUrl)
        assertEquals(listOf("Acting", "Directing"), details.filmographySections.map { it.section })

        val acting = details.filmographySections.first().filmography
        assertEquals("12601", acting.first().id)
        assertEquals("TRON: Legacy", acting.first().title)
        assertEquals("2010", acting.first().year)

        val directing = details.filmographySections[1].filmography
        assertEquals("12601", directing.first().id)
    }

    private companion object {
        const val TRENDING_JSON = """
            {
              "watchers": 100,
              "movie": {
                "title": "TRON: Legacy",
                "year": 2010,
                "ids": {"trakt": 12601, "slug": "tron-legacy-2010", "imdb": "tt1104001", "tmdb": 20526},
                "images": {"poster": ["walter-r2.trakt.tv/poster.webp"]},
                "released": "2010-12-17",
                "rating": 7.335591793060303,
                "votes": 12345
              }
            }
        """

        const val MOVIE_JSON = """
            {
              "title": "TRON: Legacy",
              "year": 2010,
              "ids": {"trakt": 12601, "slug": "tron-legacy-2010", "imdb": "tt1104001", "tmdb": 20526},
              "images": {"poster": ["walter-r2.trakt.tv/poster.webp"]},
              "overview": "Overview",
              "released": "2010-12-17",
              "runtime": 125,
              "country": "us",
              "languages": ["en"],
              "genres": ["adventure", "science-fiction"],
              "certification": "PG",
              "original_title": "TRON: Legacy",
              "rating": 7.9,
              "votes": 12345,
              "trailer": "https://youtube.com/watch?v=test"
            }
        """

        const val PEOPLE_JSON = """
            {
              "cast": [{
                "characters": ["Kevin Flynn", "CLU"],
                "person": {
                  "name": "Jeff Bridges",
                  "ids": {"trakt": 200, "slug": "jeff-bridges", "imdb": "nm0000313"},
                  "images": {"poster": ["walter-r2.trakt.tv/person.webp"]}
                }
              }],
              "crew": {
                "directing": [{
                  "jobs": ["Director"],
                  "person": {"name": "Joseph Kosinski", "ids": {"trakt": 100, "slug": "joseph-kosinski", "imdb": "nm2676052"}}
                }],
                "writing": [{
                  "jobs": ["Writer"],
                  "person": {"name": "Writer Person", "ids": {"trakt": 102, "slug": "writer-person", "imdb": "nm0000002"}}
                }]
              }
            }
        """

        const val RELATED_JSON = """
            [{
              "title": "Oblivion",
              "year": 2013,
              "ids": {"trakt": 101, "slug": "oblivion-2013", "imdb": "tt1483013"}
            }]
        """

        const val PERSON_JSON = """
            {
              "name": "Jeff Bridges",
              "ids": {"trakt": 500, "slug": "jeff-bridges", "imdb": "nm0000313"},
              "images": {"poster": ["walter-r2.trakt.tv/person.webp"]},
              "biography": "Bio",
              "birthday": "1950-01-01",
              "death": null,
              "place_of_birth": "Los Angeles, California, USA",
              "known_for_department": "Actor"
            }
        """

        const val PERSON_MOVIES_JSON = """
            {
              "cast": [{
                "characters": ["Kevin Flynn"],
                "movie": {
                  "title": "TRON: Legacy",
                  "year": 2010,
                  "ids": {"trakt": 12601, "slug": "tron-legacy-2010", "imdb": "tt1104001"}
                }
              }],
              "crew": {
                "directing": [{
                  "jobs": ["Director"],
                  "movie": {
                    "title": "TRON: Legacy",
                    "year": 2010,
                    "ids": {"trakt": 12601, "slug": "tron-legacy-2010", "imdb": "tt1104001"}
                  }
                }]
              }
            }
        """
    }
}
