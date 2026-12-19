package mg.com.filmmetre.model.imdb.names

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Spouse {

    @SerializedName("nameId")
    var nameId: NameId? = null

    @SerializedName("dateFrom")
    var dateFrom: String? = null

    @SerializedName("dateTo")
    var dateTo: String? = null

    @SerializedName("childrens")
    var childrens: String? = null

    @SerializedName("status")
    var status: String? = null
}