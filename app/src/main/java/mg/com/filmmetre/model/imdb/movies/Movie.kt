package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Movie {

    @SerializedName("title")
    var title: String? = null

    @SerializedName("originalTitle")
    var originalTitle: String? = null

    @SerializedName("year")
    var year: String? = null

    @SerializedName("releaseDate")
    var releaseDate: String? = null

    @SerializedName("directors")
    var directors: List<Director>? = null

    @SerializedName("writers")
    var writers: List<Writer>? = null

    @SerializedName("runtime")
    var runtime: String? = null

    @SerializedName("urlPoster")
    var urlPoster: String? = null

    @SerializedName("countries")
    var countries: ArrayList<String>? = null

    @SerializedName("languages")
    var languages: ArrayList<String>? = null

    @SerializedName("genres")
    var genres: ArrayList<String>? = null

    @SerializedName("plot")
    var plot: String? = null

    @SerializedName("simplePlot")
    var simplePlot: String? = null

    @SerializedName("idIMDB")
    var idIMDB: String? = null

    @SerializedName("urlIMDB")
    var urlIMDB: String? = null

    @SerializedName("rating")
    var rating: String? = null

    @SerializedName("metascore")
    var metascore: String? = null

    @SerializedName("rated")
    var rated: String? = null

    @SerializedName("votes")
    var votes: String? = null

    @SerializedName("type")
    var type: String? = null

    @SerializedName("rank")
    var rank: Int? = null // Top ve Bottom olacak
}