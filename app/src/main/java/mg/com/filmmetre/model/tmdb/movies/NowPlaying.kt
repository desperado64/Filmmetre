package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.tmdb.Dates


class NowPlaying : Posters() {

    @SerializedName("dates")
    var dates: Dates? = null
}