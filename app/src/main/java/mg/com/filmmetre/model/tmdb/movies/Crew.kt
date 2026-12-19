package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Crew  {

    @SerializedName("adult")
    var adult: Boolean? = null

    @SerializedName("gender")
    var gender:Int?=null

    @SerializedName("id")
    var id=0

    @SerializedName("known_for_department")
    var known_for_department:String?=null

    @SerializedName("name")
    var name: String? = null

    @SerializedName("original_name")
    var original_name: String? = null

    @SerializedName("popularity")
    var popularity = 0.0

    @SerializedName("profile_path")
    var profile_path: String? = null

    @SerializedName("credit_id")
    var credit_id: String? = null

    @SerializedName("department")
    var department: String? = null

    @SerializedName("job")
    var job: String? = null


}

