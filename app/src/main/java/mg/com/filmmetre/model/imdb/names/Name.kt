package mg.com.filmmetre.model.imdb.names

import com.google.gson.annotations.SerializedName
import mg.com.filmmetre.model.Abstract.IEntity

class Name {

    @SerializedName("dateOfBirth")
    var dateOfBirth: String? = null

    @SerializedName("placeOfBirth")
    var placeOfBirth: String? = null

    @SerializedName("height")
    var height: String? = null

    @SerializedName("bio")
    var bio: String? = null

    @SerializedName("urlPhoto")
    var urlPhoto: String? = null

    @SerializedName("urlIMDB")
    var urlIMDB: String? = null

    @SerializedName("name")
    var name: String? = null

    @SerializedName("nicknames")
    var nicknames: ArrayList<String>? = null

    @SerializedName("idIMDB")
    var idIMDB: String? = null

    @SerializedName("dateOfDead")
    var dateOfDead: String? = null

    @SerializedName("starSign")
    var starSign: String? = null

    @SerializedName("uniqueName")
    var uniqueName: String? = null

    @SerializedName("actorActress")
    var actorActress: String? = null

    @SerializedName("filmographies")
    var filmographies: List<FilmographyObject>? = null

    @SerializedName("trivia")
    var trivia: ArrayList<String>? = null

    @SerializedName("salaries")
    var salaries: List<Salary>? = null

    @SerializedName("spouse")
    var spouse: List<Spouse>? = null

    @SerializedName("tradeMark")
    var tradeMark: ArrayList<String>? = null

    @SerializedName("alternateNames")
    var alternateNames: ArrayList<String>? = null

    inner class FilmographyObject {

        @SerializedName("section")
        var section: String? = null

        @SerializedName("filmography")
        var filmography: List<Filmography>? = null
    }
}