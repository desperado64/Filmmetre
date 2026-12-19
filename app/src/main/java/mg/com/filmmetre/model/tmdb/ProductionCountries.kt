package mg.com.filmmetre.model.tmdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class ProductionCountries {

    @SerializedName("iso_3166_1")
    var iso_3166_1: String? = null

    @SerializedName("name")
    var name: String? = null
}
