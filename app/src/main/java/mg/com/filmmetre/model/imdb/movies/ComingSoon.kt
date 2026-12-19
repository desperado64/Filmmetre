package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.imdb.About

class ComingSoon  {

    @SerializedName("data")
    var data: Data? = null

    @SerializedName("about")
    var about: About? = null

    inner class Data {

        @SerializedName("comingSoon")
        var comingSoon: List<Future>? = null
    }
}