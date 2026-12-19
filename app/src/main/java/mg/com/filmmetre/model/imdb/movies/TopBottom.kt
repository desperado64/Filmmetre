package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.imdb.About

open class TopBottom {

    @SerializedName("data")
    var data:Data? = null
    @SerializedName("about")
    var about: About? = null

    inner class Data {

        @SerializedName("movies")
        var movies: List<Movie>? = null
    }
}


