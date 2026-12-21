package mg.com.filmmetre.data.remote.request

import mg.com.filmmetre.tmdb.BuildConfig
import java.net.URLEncoder
import java.util.Locale

object TmdbRequestFactory {

    private val apiKey: String
        get() = BuildConfig.TMDB_API_KEY

    private fun encode(value: String): String = URLEncoder.encode(value, "UTF-8")

    private fun normalizeLanguage(language: String): String {
        val trimmed = language.trim()
        val parts = trimmed.split("-")
        return if (parts.size == 2 && parts[0].isNotEmpty() && parts[1].isNotEmpty()) {
            parts[0].lowercase(Locale.ROOT) + "-" + parts[1].uppercase(Locale.ROOT)
        } else {
            trimmed.lowercase(Locale.ROOT)
        }
    }

    private fun languageParam(language: String): String = encode(normalizeLanguage(language))

    fun nowPlaying(language: String): String =
        "3/movie/now_playing?api_key=${encode(apiKey)}&language=${languageParam(language)}&page=1"

    fun upcoming(language: String): String =
        "3/movie/upcoming?api_key=${encode(apiKey)}&language=${languageParam(language)}&page=1"

    fun popular(language: String): String =
        "3/movie/popular?api_key=${encode(apiKey)}&language=${languageParam(language)}&page=1"

    fun topRated(language: String): String =
        "3/movie/top_rated?api_key=${encode(apiKey)}&language=${languageParam(language)}&page=1"

    fun movieDetails(id: Int, language: String): String =
        "3/movie/$id?api_key=${encode(apiKey)}&language=${languageParam(language)}"

    fun movieCredits(id: Int, language: String): String =
        "3/movie/$id/credits?api_key=${encode(apiKey)}&language=${languageParam(language)}"

    fun recommendations(id: Int, language: String): String =
        "3/movie/$id/recommendations?api_key=${encode(apiKey)}&language=${languageParam(language)}&page=1"

    fun similar(id: Int, language: String): String =
        "3/movie/$id/similar?api_key=${encode(apiKey)}&language=${languageParam(language)}&page=1"

    fun personDetails(id: Int, language: String): String =
        "3/person/$id?api_key=${encode(apiKey)}&language=${languageParam(language)}"

    fun personMovieCredits(id: Int, language: String): String =
        "3/person/$id/movie_credits?api_key=${encode(apiKey)}&language=${languageParam(language)}"

    fun reviews(id: Int, language: String): String =
        "3/movie/$id/reviews?api_key=${encode(apiKey)}&language=${languageParam(language)}"

    fun searchMovies(query: String, language: String): String =
        "3/search/movie?api_key=${encode(apiKey)}&language=${languageParam(language)}&query=${encode(query)}&page=1&include_adult=false"

    fun find(imdbId: String, language: String): String =
        "3/find/${encode(imdbId)}?api_key=${encode(apiKey)}&language=${languageParam(language)}&external_source=imdb_id"
}
