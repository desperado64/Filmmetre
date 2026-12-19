package mg.com.filmmetre.model.tmdb.people

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Details {

    @SerializedName("birthday")
    var birthday: String? = null

    @SerializedName("known_for_department")
    var known_for_department: String? = null

    @SerializedName("deathday")
    var deathday: String? = null

    @SerializedName("id")
    var id = 0

    @SerializedName("name")
    var name: String? = null

    @SerializedName("also_known_as")
    lateinit var also_known_as: Array<String>

    @SerializedName("gender")
    var gender = 0

    @SerializedName("biography")
    var biography: String? = null

    @SerializedName("popularity")
    var popularity = 0.0

    @SerializedName("place_of_birth")
    var place_of_birth: String? = null

    @SerializedName("profile_path")
    var profile_path: String? = null

    @SerializedName("adult")
    var adult: Boolean? = null

    @SerializedName("imdb_id")
    var imdb_id: String? = null

    @SerializedName("homepage")
    var homepage: String? = null
}