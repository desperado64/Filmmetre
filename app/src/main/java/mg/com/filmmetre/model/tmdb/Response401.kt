package mg.com.filmmetre.model.tmdb

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Response401 {

    @SerializedName("status_message")
    val status_message: String? = null

    @SerializedName("success")
    val success = false

    @SerializedName("status_code")
    val status_code = 0
}