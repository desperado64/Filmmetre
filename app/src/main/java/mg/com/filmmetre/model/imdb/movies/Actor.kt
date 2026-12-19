package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Actor  {

    @SerializedName("actorName")
    var actorName: String? = null

    @SerializedName("urlProfile")
    var urlProfile: String? = null

    @SerializedName("urlPhoto")
    var urlPhoto: String? = null

    @SerializedName("actorId")
    var actorId: String? = null

    @SerializedName("character")
    var character: String? = null

    @SerializedName("isMain")
    var isMain = false
}