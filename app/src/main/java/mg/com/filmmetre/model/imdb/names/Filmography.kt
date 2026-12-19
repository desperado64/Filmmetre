package mg.com.filmmetre.model.imdb.names

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Filmography  {

    @SerializedName("title")
    var title: String? = null

    @SerializedName("year")
    var year: String? = null

    @SerializedName("remarks")
    lateinit var remarks: Array<String>

    @SerializedName("imdbid")
    var imdbid: String? = null
}