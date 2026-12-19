package mg.com.filmmetre.model.tmdb.people

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class MovieCredits {

    @SerializedName("cast")
    var cast: List<Cast>? = null

    @SerializedName("crew")
    var crew: List<Crew>? = null

    @SerializedName("id")
    var id = 0
}