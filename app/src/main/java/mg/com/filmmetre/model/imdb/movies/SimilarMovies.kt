package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity


class SimilarMovies {

     @SerializedName("name")
     var name: String? = null

     @SerializedName("id")
     var id: String? = null
 }