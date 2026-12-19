package mg.com.filmmetre.modul.tmdb

import android.annotation.SuppressLint
import mg.com.filmmetre.BuildConfig

object TmdbLinked {
    private val api_key = BuildConfig.TMDB_API_KEY
    const val base_url = "https://api.themoviedb.org/"


    fun NowPlaying(language:String): String {
        return String.format("3/movie/now_playing?api_key=%1\$s&language=%2\$s&page=1", api_key,language)
    }

    fun UpComing(language:String): String {
        return String.format("3/movie/upcoming?api_key=%1\$s&language=%2\$s&page=1", api_key,language)
    }

    fun Popular(language: String): String {
        return String.format("3/movie/popular?api_key=%1\$s&language=%2\$s&page=1", api_key,language)
    }

    fun TopRating(language: String): String {
        return String.format("3/movie/top_rated?api_key=%1\$s&language=%2\$s&page=1", api_key,language)
    }

    fun GetLatest(language: String): String {
        return String.format("3/movie/latest?api_key=%1\$s&language=%2\$s", api_key,language)
    }

    fun GetImages(path: String?): String {
        return String.format("https://image.tmdb.org/t/p/w500%1\$s", path)
    }

    @SuppressLint("DefaultLocale")
    fun GetDetails(id: Int,language:String): String {
        return String.format("3/movie/%1\$d?api_key=%2\$s&language=%3\$s", id, api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetCredits(id: Int,language:String): String {
        return String.format("3/movie/%1\$d/credits?api_key=%2\$s&language=%3\$s", id, api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetRecommendations(id: Int,language:String): String {
        return String.format("3/movie/%1\$d/recommendations?api_key=%2\$s&language=%3\$s&page=1",id,api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetSimilar(id: Int,language:String): String {
        return String.format("3/movie/%1\$d/similar?api_key=%2\$s&language=%3\$s&page=1",id,api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetPeopleMovieCredits(id: Int,language:String): String {
        return String.format("3/person/%1\$d/movie_credits?api_key=%2\$s&language=%3\$s",id,api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetPerson(id: Int,language: String): String {
        return String.format("3/person/%1\$d?api_key=%2\$s&language=%3\$s", id, api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetReviewsMovie(id: Int,language:String): String {
        return String.format("3/movie/%1\$d/reviews?api_key=%2\$s&language=%3\$s", id, api_key,language)
    }

    @SuppressLint("DefaultLocale")
    fun GetSearchMovie(searchText: String,language:String): String {
        return String.format("3/search/movie?api_key=%2\$s&language=%3\$s&query=%1\$s&page=1&include_adult=false", searchText.replace(" ","%20"), api_key,language)
    }

    fun Find(externalId:String,language:String): String
    {
        return String.format("3/find/%1\$s?api_key=%2\$s&language=%4\$s&external_source=%3\$s",externalId, api_key,"imdb_id",language)
    }
}