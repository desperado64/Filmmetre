package mg.com.filmmetre.model.imdb.names

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.imdb.About

class Person {

    @SerializedName("data")
    var data: Data? = null

    @SerializedName("about")
    var about: About? = null

    inner class Data {

        @SerializedName("names")
        var names: List<Name>? = null
    }
}