package mg.com.filmmetre.model.tmdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class ProductionCompanies {

    @SerializedName("id")
    var id = 0

    @SerializedName("logo_path")
    var logo_path: String? = null

    @SerializedName("name")
    var name: String? = null

    @SerializedName("origin_country")
    var origin_country: String? = null
}
