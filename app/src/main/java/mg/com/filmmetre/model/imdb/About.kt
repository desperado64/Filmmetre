package mg.com.filmmetre.model.imdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class About  {
    @SerializedName("version")
    var version: String? = null

    @SerializedName("serverTime")
    var serverTime: String? = null
}