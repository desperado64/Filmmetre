package mg.com.filmmetre.data.remote.request

import mg.com.filmmetre.imdb.BuildConfig
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object ImdbRequestFactory {

    private val apiKey: String
        get() = BuildConfig.IMDB_API_KEY

    private fun encode(value: String): String = URLEncoder.encode(value, "UTF-8")

    fun normalizeLanguage(language: String): String {
        val trimmed = language.trim()
        val parts = trimmed.split("-")
        return if (parts.size == 2 && parts[0].isNotEmpty() && parts[1].isNotEmpty()) {
            parts[0].lowercase(Locale.ROOT) + "-" + parts[1].uppercase(Locale.ROOT)
        } else {
            trimmed.lowercase(Locale.ROOT)
        }
    }

    fun inTheaters(language: String): String =
        "imdb/inTheaters?token=${encode(apiKey)}&format=json&language=${encode(normalizeLanguage(language))}"

    fun comingSoon(language: String, month: String = currentMonth()): String =
        "imdb/comingSoon?token=${encode(apiKey)}&format=json&language=${encode(normalizeLanguage(language))}&date=${encode(month)}"

    fun movieDetails(id: String, language: String): String =
        "imdb/idIMDB?idIMDB=${encode(id)}&token=${encode(apiKey)}&format=json&language=${encode(normalizeLanguage(language))}" +
            "&aka=0&business=0&seasons=0&seasonYear=0&technical=0&trailers=0&movieTrivia=0&awards=0" +
            "&moviePhotos=0&movieVideos=0&actors=1&biography=0&uniqueName=0&filmography=0&bornDied=0" +
            "&starSign=0&actorActress=1&actorTrivia=0&similarMovies=1&goofs=0&keyword=0&quotes=0" +
            "&fullSize=0&companyCredits=0&filmingLocations=0&directors=1&writers=1"

    fun personDetails(id: String, language: String): String =
        "imdb/idIMDB?idName=${encode(id)}&token=${encode(apiKey)}&format=json&language=${encode(normalizeLanguage(language))}" +
            "&filmography=1&bornDied=1&starSign=1&uniqueName=1&actorActress=1&actorTrivia=1" +
            "&actorPhotos=0&actorVideos=0&salary=1&spouses=1&tradeMark=1&fullSize=1&alternateNames=1"

    private fun currentMonth(): String =
        SimpleDateFormat("yyyy-MM", Locale.US).format(Date())
}
