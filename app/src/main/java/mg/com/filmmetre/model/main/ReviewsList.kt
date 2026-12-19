package mg.com.filmmetre.model.main

class ReviewsList(
    id: String?,
    author: String?,
    avatar: String?,
    rating: String?,
    content: String?,
    cretedAt: String?,
    updatedAt: String?
)


{
    var id: String? = null
    var author: String? = null
    var avatar: String? = null
    var rating: String? = null
    var content: String? = null
    var cretedAt: String? = null
    var updatedAt: String? = null

    init {
        this.id = id
        this.author = author
        this.avatar = avatar
        this.rating = rating
        this.content = content
        this.cretedAt = cretedAt
        this.updatedAt = updatedAt
    }
}