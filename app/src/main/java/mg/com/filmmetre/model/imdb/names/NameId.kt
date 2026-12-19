package mg.com.filmmetre.model.imdb.names

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class NameId {

    @SerializedName("name")
    var name: String? = null

    @SerializedName("id")
    var id: String? = null
}