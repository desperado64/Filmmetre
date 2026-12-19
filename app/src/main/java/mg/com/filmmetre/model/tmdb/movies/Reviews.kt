package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Reviews {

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

        @SerializedName("id")
        var id: String? = null

        @SerializedName("author")
        var author: String? = null

        @SerializedName("author_details")
        var author_details : AuthorDetails? = null

        @SerializedName("content")
        var content: String? = null

        @SerializedName("url")
        var url: String? = null

        @SerializedName("created_at")
        var created_at:String?=null

        @SerializedName("updated_at")
        var updated_at:String?=null

       inner class AuthorDetails {

           @SerializedName("name")
            var name: String? = null

           @SerializedName("surname")
            var surname: String? = null

           @SerializedName("avatar_path")
            var avatar_path: String? = null

           @SerializedName("rating")
            var rating: Int? = null
        }
    }


}


