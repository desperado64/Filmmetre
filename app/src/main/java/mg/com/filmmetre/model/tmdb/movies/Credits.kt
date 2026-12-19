package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Credits  {

    @SerializedName("id")
    var id = 0

    @SerializedName("cast")
    var cast: List<Cast>? = null

    @SerializedName("crew")
    var crew: List<Crew>? = null
}