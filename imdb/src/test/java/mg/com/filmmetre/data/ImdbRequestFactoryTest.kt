package mg.com.filmmetre.data

import mg.com.filmmetre.data.remote.request.ImdbRequestFactory
import org.junit.Assert.assertTrue
import org.junit.Test

class ImdbRequestFactoryTest {

    @Test
    fun `builds in theaters request`() {
        val url = ImdbRequestFactory.inTheaters("en-us")
        assertTrue(url.startsWith("imdb/inTheaters?"))
        assertTrue(url.contains("format=json"))
        assertTrue(url.contains("language=en-US"))
        assertTrue(url.contains("token="))
        assertTrue(ImdbRequestFactory.movieDetails("tt1", "tr-tr").contains("language=tr-TR"))
    }

    @Test
    fun `builds coming soon request with month`() {
        val url = ImdbRequestFactory.comingSoon("tr-TR", "2026-12")
        assertTrue(url.startsWith("imdb/comingSoon?"))
        assertTrue(url.contains("language=tr-TR"))
        assertTrue(url.contains("date=2026-12"))
    }

    @Test
    fun `builds movie and person detail requests with required ids`() {
        val movieUrl = ImdbRequestFactory.movieDetails("tt1375666", "en-US")
        assertTrue(movieUrl.startsWith("imdb/idIMDB?"))
        assertTrue(movieUrl.contains("idIMDB=tt1375666"))
        assertTrue(movieUrl.contains("language=en-US"))
        assertTrue(movieUrl.contains("actors=1"))
        assertTrue(movieUrl.contains("directors=1"))
        assertTrue(movieUrl.contains("writers=1"))

        val personUrl = ImdbRequestFactory.personDetails("nm0000138", "en-US")
        assertTrue(personUrl.startsWith("imdb/idIMDB?"))
        assertTrue(personUrl.contains("idName=nm0000138"))
        assertTrue(personUrl.contains("filmography=1"))
    }
}
