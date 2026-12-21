package mg.com.filmmetre.data

import com.google.gson.Gson
import mg.com.filmmetre.data.mapper.toDomain
import mg.com.filmmetre.data.remote.dto.ComingSoonResponseDto
import mg.com.filmmetre.data.remote.dto.InTheatersResponseDto
import mg.com.filmmetre.data.remote.dto.MovieDetailsResponseDto
import mg.com.filmmetre.data.remote.dto.PersonResponseDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ImdbMapperTest {

    private val gson = Gson()

    @Test
    fun `parses actual movie details response and maps actors and refs`() {
        val dto = gson.fromJson(MOVIE_DETAILS_JSON, MovieDetailsResponseDto::class.java)
        val movie = dto.data?.movies?.firstOrNull()?.toDomain()

        assertNotNull(movie)
        movie!!
        assertEquals("tt1375666", movie.id)
        assertEquals("Inception", movie.title)
        assertEquals(2010, movie.year)
        assertEquals(148, movie.runtimeMinutes)
        assertEquals(8.8, movie.rating ?: 0.0, 0.001)
        assertEquals(74, movie.metascore)
        assertEquals(2700000, movie.votes)
        assertEquals("PG-13", movie.rated)
        assertEquals("20100716", movie.releaseDate)
        assertEquals("https://example.com/inception.jpg", movie.posterUrl)
        assertEquals(listOf("United Kingdom", "United States"), movie.countries)
        assertEquals(listOf("English"), movie.languages)
        assertEquals(listOf("Adventure"), movie.genres)

        val actor = movie.actors.first()
        assertEquals("nm0000138", actor.id)
        assertEquals("Leonardo DiCaprio", actor.name)
        assertEquals("Cobb", actor.character)
        assertEquals("https://example.com/leo.jpg", actor.photoUrl)
        assertTrue(actor.isMain)

        assertEquals("nm0634240", movie.directors.first().id)
        assertEquals("Christopher Nolan", movie.directors.first().name)
        assertEquals("tt0816692", movie.similarMovies.first().id)
        assertEquals("Interstellar", movie.similarMovies.first().name)
    }

    @Test
    fun `parses person response with bornDeath and filmography sections`() {
        val dto = gson.fromJson(PERSON_JSON, PersonResponseDto::class.java)
        val person = dto.data?.names?.firstOrNull()?.toDomain()

        assertNotNull(person)
        person!!
        assertEquals("nm0000138", person.id)
        assertEquals("Leonardo DiCaprio", person.name)
        assertEquals("19741111", person.birthDate)
        assertEquals("Hollywood, Los Angeles, California, USA", person.placeOfBirth)
        assertEquals(null, person.deathDate)
        assertEquals("Actor", person.actorActress)
        assertEquals("Leonardo_DiCaprio", person.uniqueName)
        assertEquals(listOf("Leo"), person.nicknames)
        assertEquals(listOf("Leonardo Di Caprio"), person.alternateNames)
        assertEquals(1, person.filmographySections.size)
        assertEquals("Writer", person.filmographySections.first().section)
        val item = person.filmographySections.first().filmography.first()
        assertEquals("tt0883073", item.id)
        assertEquals("Greensburg", item.title)
        assertEquals("2008", item.year)
    }

    @Test
    fun `parses inTheaters and comingSoon id only responses`() {
        val inTheaters = gson.fromJson(IN_THEATERS_JSON, InTheatersResponseDto::class.java)
        val ids = inTheaters.data?.inTheaters?.mapNotNull { it.idIMDB }
        assertEquals(listOf("tt21357150", "tt42040029"), ids)

        val comingSoon = gson.fromJson(COMING_SOON_JSON, ComingSoonResponseDto::class.java)
        val comingSoonIds = comingSoon.data?.comingSoon
            ?.flatMap { it.movies.orEmpty() }
            ?.mapNotNull { it.idIMDB }
        assertEquals(listOf("tt42040029", "tt21357150"), comingSoonIds)
        assertFalse(comingSoon.error != null)
    }

    private companion object {
        const val MOVIE_DETAILS_JSON = """
            {
              "data": {
                "movies": [{
                  "year": 2010,
                  "releaseDate": "20100716",
                  "runtime": 148,
                  "countries": ["United Kingdom", "United States"],
                  "languages": ["English"],
                  "genres": ["Adventure"],
                  "plot": "Plot",
                  "simplePlot": "Simple plot",
                  "actors": [{
                    "character": "Cobb",
                    "urlCharacter": "https://example.com/character",
                    "main": true,
                    "idIMDB": "nm0000138",
                    "name": "Leonardo DiCaprio",
                    "urlIMDB": "https://example.com/leo",
                    "urlPhoto": "https://example.com/leo.jpg"
                  }],
                  "rating": 8.8,
                  "metascore": 74,
                  "rated": "PG-13",
                  "votes": 2700000,
                  "type": "movie",
                  "directors": [{"id": "nm0634240", "name": "Christopher Nolan"}],
                  "writers": [{"id": "nm0634240", "name": "Christopher Nolan"}],
                  "similarMovies": [{"id": "tt0816692", "name": "Interstellar"}],
                  "idIMDB": "tt1375666",
                  "title": "Inception",
                  "urlIMDB": "https://example.com/imdb",
                  "urlPoster": "https://example.com/inception.jpg"
                }]
              }
            }
        """

        const val PERSON_JSON = """
            {
              "data": {
                "names": [{
                  "birthName": "Leonardo Wilhelm DiCaprio",
                  "height": "6' (1.83 m)",
                  "bio": "Bio",
                  "nicknames": ["Leo"],
                  "starSign": "Scorpio",
                  "actorActress": "Actor",
                  "bornDeath": {
                    "placeOfBirth": "Hollywood, Los Angeles, California, USA",
                    "birthdate": "19741111"
                  },
                  "filmographies": [{
                    "section": "Writer",
                    "filmography": [{
                      "year": "2008",
                      "IMDBId": "tt0883073",
                      "title": "Greensburg"
                    }]
                  }],
                  "alternateNames": ["Leonardo Di Caprio"],
                  "trivia": ["Trivia"],
                  "idIMDB": "nm0000138",
                  "name": "Leonardo DiCaprio",
                  "urlIMDB": "https://example.com/leo",
                  "urlPhoto": "https://example.com/leo.jpg",
                  "uniqueName": "Leonardo_DiCaprio"
                }]
              }
            }
        """

        const val IN_THEATERS_JSON = """
            {
              "data": {"inTheaters": [{"idIMDB": "tt21357150"}, {"idIMDB": "tt42040029"}]}
            }
        """

        const val COMING_SOON_JSON = """
            {
              "data": {
                "comingSoon": [
                  {"date": "20261222", "movies": [{"idIMDB": "tt42040029"}]},
                  {"date": "20261223", "movies": [{"idIMDB": "tt21357150"}]}
                ]
              }
            }
        """
    }
}
