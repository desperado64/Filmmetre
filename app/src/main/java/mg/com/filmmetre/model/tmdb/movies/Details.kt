package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.tmdb.*

open class Details {

    @SerializedName("adult")
    var adult: Boolean? = null

    @SerializedName("backdrop_path")
    var backdrop_path: String? = null

    @SerializedName("belongs_to_collection")
    var belongs_to_collection: BelongsToCollection? = null

    @SerializedName("budget")
    var budget = 0

    @SerializedName("genres")
    var genres: List<Genres>? = null

    @SerializedName("homepage")
    var homepage: String? = null

    @SerializedName("id")
    var id = 0

    @SerializedName("imdb_id")
    var imdb_id: String? = null

    @SerializedName("original_language")
    var original_language: String? = null

    @SerializedName("original_title")
    var original_title: String? = null

    @SerializedName("overview")
    var overview: String? = null

    @SerializedName("popularity")
    var popularity = 0.0

    @SerializedName("poster_path")
    var poster_path: String? = null

    @SerializedName("production_companies")
    var production_companies: List<ProductionCompanies>? = null

    @SerializedName("production_countries")
    var production_countries: List<ProductionCountries>? = null

    @SerializedName("release_date")
    var release_date: String? = null

    @SerializedName("revenue")
    var revenue = 0

    @SerializedName("runtime")
    var runtime: Int? = null

    @SerializedName("spoken_languages")
    var spoken_languages: List<SpokenLanguages>? = null

    @SerializedName("status")
    var status: String? = null

    @SerializedName("tagline")
    var tagline: String? = null

    @SerializedName("title")
    var title: String? = null

    @SerializedName("video")
    var video: Boolean? = null

    @SerializedName("vote_average")
    var vote_average: Double? = null

    @SerializedName("vote_count")
    var vote_count = 0
}


