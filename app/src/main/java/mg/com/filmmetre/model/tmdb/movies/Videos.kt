package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Videos {

    @SerializedName("id")
    var id = 0

    @SerializedName("results")
    var results: List<Results>? = null

    inner class Results {

        @SerializedName("id")
        var id: String? = null

        @SerializedName("iso_639_1")
        var iso_639_1: String? = null

        @SerializedName("iso_3166_1")
        var iso_3166_1: String? = null

        @SerializedName("key")
        var key: String? = null

        @SerializedName("name")
        var name: String? = null

        @SerializedName("site")
        var site: String? = null

        @SerializedName("size")
        var size = 0

        @SerializedName("type")
        var type: String? = null
    }
}