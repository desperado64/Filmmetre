package mg.com.filmmetre.model.tmdb.people

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Cast {

    @SerializedName("character")
    var character: String? = null

    @SerializedName("credit_id")
    var credit_id: String? = null

    @SerializedName("release_date")
    var release_date: String? = null

    @SerializedName("vote_count")
    var vote_count = 0

    @SerializedName("video")
    var video: Boolean? = null

    @SerializedName("adult")
    var adult: Boolean? = null

    @SerializedName("vote_average")
    var vote_average = 0.0

    @SerializedName("title")
    var title: String? = null

    @SerializedName("genre_ids")
    lateinit var genre_ids: IntArray

    @SerializedName("original_language")
    var original_language: String? = null

    @SerializedName("original_title")
    var original_title: String? = null

    @SerializedName("popularity")
    var popularity = 0.0

    @SerializedName("id")
    var id = 0

    @SerializedName("backdrop_path")
    var backdrop_path: String? = null

    @SerializedName("overview")
    var overview: String? = null

    @SerializedName("poster_path")
    var poster_path: String? = null
}