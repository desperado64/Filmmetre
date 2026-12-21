package mg.com.filmmetre.data

import mg.com.filmmetre.data.remote.request.TmdbRequestFactory
import org.junit.Assert.assertTrue
import org.junit.Test

class TmdbRequestFactoryTest {

    @Test
    fun `builds list endpoints with normalized language`() {
        val nowPlaying = TmdbRequestFactory.nowPlaying("en-us")
        assertTrue(nowPlaying.startsWith("3/movie/now_playing?"))
        assertTrue(nowPlaying.contains("api_key="))
        assertTrue(nowPlaying.contains("language=en-US"))
        assertTrue(nowPlaying.contains("page=1"))

        assertTrue(TmdbRequestFactory.upcoming("tr-tr").contains("language=tr-TR"))
        assertTrue(TmdbRequestFactory.popular("en-US").startsWith("3/movie/popular?"))
        assertTrue(TmdbRequestFactory.topRated("en-US").startsWith("3/movie/top_rated?"))
    }

    @Test
    fun `builds details credits related and person endpoints`() {
        assertTrue(TmdbRequestFactory.movieDetails(123, "en-US").startsWith("3/movie/123?"))
        assertTrue(TmdbRequestFactory.movieCredits(123, "en-US").startsWith("3/movie/123/credits?"))
        assertTrue(TmdbRequestFactory.recommendations(123, "en-US").startsWith("3/movie/123/recommendations?"))
        assertTrue(TmdbRequestFactory.similar(123, "en-US").startsWith("3/movie/123/similar?"))
        assertTrue(TmdbRequestFactory.personDetails(42, "en-US").startsWith("3/person/42?"))
        assertTrue(TmdbRequestFactory.personMovieCredits(42, "en-US").startsWith("3/person/42/movie_credits?"))
        assertTrue(TmdbRequestFactory.reviews(123, "en-US").startsWith("3/movie/123/reviews?"))
    }

    @Test
    fun `encodes search query and builds find by imdb id`() {
        val search = TmdbRequestFactory.searchMovies("Star Wars: A New Hope", "en-US")
        assertTrue(search.startsWith("3/search/movie?"))
        assertTrue(search.contains("query=Star+Wars%3A+A+New+Hope"))
        assertTrue(search.contains("include_adult=false"))

        val find = TmdbRequestFactory.find("tt1234567", "en-US")
        assertTrue(find.startsWith("3/find/tt1234567?"))
        assertTrue(find.contains("external_source=imdb_id"))
    }
}
