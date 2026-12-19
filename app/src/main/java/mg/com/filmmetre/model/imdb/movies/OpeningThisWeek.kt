package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class OpeningThisWeek  {

    @SerializedName("openingThisWeek")
    var openingThisWeek: String? = null

    @SerializedName("movies")
    var movies: List<Movie>? = null
}