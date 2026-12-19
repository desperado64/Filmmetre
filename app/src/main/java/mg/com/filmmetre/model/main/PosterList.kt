package mg.com.filmmetre.model.main

class PosterList(id: String?, longText: String?, link: String?, rating: String?, shortText: String?) {
    var id:String? = null
    var longText: String? = null
    var link: String? = null
    var rating: String? = null
    var shortText: String? = null

    init {
        this.id = id
        this.longText = longText
        this.link = link
        this.rating = rating
        this.shortText = shortText
    }
}