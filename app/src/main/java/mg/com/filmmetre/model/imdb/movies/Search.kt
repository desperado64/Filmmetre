package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.imdb.About

class Search {

    @SerializedName("data")
    var data: Data? = null

    @SerializedName("about")
    var about:About? = null

    inner class Data {

        @SerializedName("movies")
        var movies:List<Movie>? = null
    }
}