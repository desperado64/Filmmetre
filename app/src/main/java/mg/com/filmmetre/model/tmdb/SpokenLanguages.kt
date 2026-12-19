package mg.com.filmmetre.model.tmdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class SpokenLanguages{

    @SerializedName("iso_639_1")
    var iso_639_1: String? = null

    @SerializedName("name")
    var name: String? = null
}
