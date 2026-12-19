package mg.com.filmmetre.model.tmdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.Concrete.Entity

open class Posters {

    @SerializedName("page")
    var page = 0

    @SerializedName("results")
    var results: List<Results>? = null

    @SerializedName("total_pages")
    var total_pages = 0

    @SerializedName("total_results")
    var total_results = 0
}