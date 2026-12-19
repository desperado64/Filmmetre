package mg.com.filmmetre.model.imdb.movies

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.imdb.About

class InTheater {

    @SerializedName("data")
    var data: IData? = null

    @SerializedName("about")
    var about: About? = null

    inner class IData
    {
        @SerializedName("inTheaters")
        var inTheaters = arrayOf(OpeningThisWeek(),InTheatersNow())
    }
}