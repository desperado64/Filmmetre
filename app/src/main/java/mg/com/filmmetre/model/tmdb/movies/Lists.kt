package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Lists {

    @SerializedName("id")
    var id = 0

    @SerializedName("page")
    var page = 0

    @SerializedName("results")
    var results: List<Results>? = null

    @SerializedName("total_pages")
    var total_pages = 0

    @SerializedName("total_results")
    var total_results = 0

    inner class Results {

        @SerializedName("description")
        var description: String? = null

        @SerializedName("favorite_count")
        var favorite_count = 0

        @SerializedName("id")
        var id = 0

        @SerializedName("item_count")
        var item_count = 0

        @SerializedName("iso_639_1")
        var iso_639_1: String? = null

        @SerializedName("list_type")
        var list_type: String? = null

        @SerializedName("name")
        var name: String? = null

        @SerializedName("poster_path")
        var poster_path: String? = null
    }
}