package mg.com.filmmetre.model.imdb.names

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Salary {

    @SerializedName("nameId")
    var nameId: NameId? = null

    @SerializedName("year")
    var year: String? = null

    @SerializedName("salary")
    var salary: String? = null
}