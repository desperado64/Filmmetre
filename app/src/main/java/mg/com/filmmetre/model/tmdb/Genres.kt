package mg.com.filmmetre.model.tmdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Genres {

    @SerializedName("id")
    var id = 0

    @SerializedName("name")
    var name: String? = null
}
