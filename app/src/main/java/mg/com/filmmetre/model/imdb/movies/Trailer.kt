package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.imdb.Quality

class Trailer {

    @SerializedName("title")
    var title: String? = null

    @SerializedName("description")
    var description: String? = null

    @SerializedName("videoURL")
    var videoURL: String? = null

    @SerializedName("duration")
    var duration: String? = null

    @SerializedName("qualities")
    var qualities: List<Quality>? = null
}