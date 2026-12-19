package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.imdb.About

open class Details  {
    @SerializedName("data")
    var data:Data? = null

    @SerializedName("about")
    var about:About? = null

    inner class Data
    {
        @SerializedName("movies")
        var movies:List<Movie>? = null

        inner class Movie
        {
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

            @SerializedName("actors")
            var actors: List<Actor>? = null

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

            @SerializedName("trailer")
            var trailer: Trailer? = null

            @SerializedName("votes")
            var votes: String? = null

            @SerializedName("type")
            var type: String? = null

            @SerializedName("similarMovies")
            var similarMovies: List<SimilarMovies>? = null
        }
    }

}