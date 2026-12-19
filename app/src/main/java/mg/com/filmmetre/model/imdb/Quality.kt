package mg.com.filmmetre.model.imdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Quality {

    @SerializedName("quality")
    var quality: String? = null

    @SerializedName("videoURL")
    var videoURL: String? = null
}