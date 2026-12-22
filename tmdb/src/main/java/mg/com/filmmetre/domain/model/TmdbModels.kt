package mg.com.filmmetre.domain.model

object TmdbImageUrl {
    private const val BASE = "https://image.tmdb.org/t/p/w500"

    fun build(path: String?): String =
        if (path.isNullOrBlank()) "" else BASE + path
}

data class TmdbMovieSummary(
    val id: Int,
    val title: String?,
    val originalTitle: String?,
    val posterPath: String?,
    val releaseDate: String?,
    val voteAverage: Double,
    val voteCount: Int,
    val overview: String?,
    val originalLanguage: String?,
    val popularity: Double
) {
    val posterUrl: String get() = TmdbImageUrl.build(posterPath)
    val roundedRating: String get() = Math.round(voteAverage).toString()
}

data class TmdbGenre(
    val id: Int,
    val name: String?
)

data class TmdbCompany(
    val id: Int,
    val name: String?,
    val logoPath: String?,
    val originCountry: String?
) {
    val logoUrl: String get() = TmdbImageUrl.build(logoPath)
}

data class TmdbCountry(
    val iso31661: String?,
    val name: String?
)

data class TmdbLanguage(
    val iso6391: String?,
    val name: String?
)

data class TmdbMovieDetails(
    val id: Int,
    val title: String?,
    val originalTitle: String?,
    val originalLanguage: String?,
    val releaseDate: String?,
    val runtime: Int?,
    val voteAverage: Double?,
    val voteCount: Int,
    val popularity: Double,
    val budget: Long,
    val revenue: Long,
    val posterPath: String?,
    val backdropPath: String?,
    val overview: String?,
    val homepage: String?,
    val imdbId: String?,
    val status: String?,
    val tagline: String?,
    val adult: Boolean?,
    val video: Boolean?,
    val genres: List<TmdbGenre>,
    val productionCompanies: List<TmdbCompany>,
    val productionCountries: List<TmdbCountry>,
    val spokenLanguages: List<TmdbLanguage>
) {
    val posterUrl: String get() = TmdbImageUrl.build(posterPath)
}

data class TmdbCastMember(
    val id: Int,
    val name: String?,
    val character: String?,
    val profilePath: String?,
    val knownForDepartment: String?
)

data class TmdbCrewMember(
    val id: Int,
    val name: String?,
    val profilePath: String?,
    val job: String?,
    val department: String?
)

data class TmdbCredits(
    val id: Int,
    val cast: List<TmdbCastMember>,
    val crew: List<TmdbCrewMember>
)

data class TmdbPersonDetails(
    val id: Int,
    val name: String?,
    val birthday: String?,
    val deathday: String?,
    val knownForDepartment: String?,
    val gender: Int,
    val biography: String?,
    val popularity: Double,
    val placeOfBirth: String?,
    val profilePath: String?,
    val alsoKnownAs: List<String>,
    val adult: Boolean?,
    val imdbId: String?,
    val homepage: String?
) {
    val posterUrl: String get() = TmdbImageUrl.build(profilePath)
}

data class TmdbPersonCastCredit(
    val id: Int,
    val title: String?,
    val originalTitle: String?,
    val character: String?,
    val posterPath: String?,
    val voteAverage: Double
) {
    val posterUrl: String get() = TmdbImageUrl.build(posterPath)
}

data class TmdbPersonCrewCredit(
    val id: Int,
    val title: String?,
    val posterPath: String?,
    val job: String?,
    val department: String?,
    val voteAverage: Double
) {
    val posterUrl: String get() = TmdbImageUrl.build(posterPath)
}

data class TmdbPersonMovieCredits(
    val id: Int,
    val cast: List<TmdbPersonCastCredit>,
    val crew: List<TmdbPersonCrewCredit>
)

data class TmdbReview(
    val id: String?,
    val author: String?,
    val avatarPath: String?,
    val rating: Double?,
    val content: String?,
    val createdAt: String?,
    val updatedAt: String?
) {
    val avatarUrl: String get() = TmdbImageUrl.build(avatarPath)
}

data class TmdbFind(
    val movieResults: List<TmdbMovieSummary>
)
