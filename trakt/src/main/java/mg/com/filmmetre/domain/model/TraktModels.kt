package mg.com.filmmetre.domain.model

import mg.com.filmmetre.util.functions.StringFormat

data class TraktMovieSummary(
    val id: String?,
    val title: String?,
    val posterUrl: String?,
    val rating: Double?,
    val releaseDate: String?,
    val year: Int?
) {
    val formattedRating: String
        get() = StringFormat.formatRating(rating, fallback = "0")
}

data class TraktPersonRef(
    val id: String?,
    val name: String?
)

data class TraktCastMember(
    val id: String?,
    val name: String?,
    val character: String?,
    val photoUrl: String?,
    val imdbUrl: String?,
    val characterUrl: String?,
    val isMain: Boolean
)

data class TraktTrailer(
    val title: String?,
    val description: String?,
    val videoUrl: String?,
    val duration: String?
)

data class TraktMovieDetails(
    val id: String?,
    val imdbId: String? = null,
    val title: String?,
    val originalTitle: String?,
    val year: Int?,
    val releaseDate: String?,
    val runtimeMinutes: Int?,
    val posterUrl: String?,
    val imdbUrl: String?,
    val countries: List<String>,
    val languages: List<String>,
    val genres: List<String>,
    val plot: String?,
    val simplePlot: String?,
    val rating: Double?,
    val metascore: Int?,
    val rated: String?,
    val votes: Int?,
    val type: String?,
    val directors: List<TraktPersonRef>,
    val writers: List<TraktPersonRef>,
    val actors: List<TraktCastMember>,
    val similarMovies: List<TraktPersonRef>,
    val trailer: TraktTrailer?
) {
    val formattedYear: String get() = year?.toString() ?: ""
    val formattedRuntime: String get() = runtimeMinutes?.toString() ?: ""
    val formattedRating: String
        get() = StringFormat.formatRating(rating)
    val formattedMetascore: String get() = metascore?.toString() ?: ""
    val formattedVotes: String get() = votes?.toString() ?: ""
}

fun TraktMovieDetails.toSummary(): TraktMovieSummary = TraktMovieSummary(
    id = id,
    title = title,
    posterUrl = posterUrl,
    rating = rating,
    releaseDate = releaseDate,
    year = year
)

data class TraktFilmographyItem(
    val id: String?,
    val title: String?,
    val year: String?
)

data class TraktFilmographySection(
    val section: String?,
    val filmography: List<TraktFilmographyItem>
)

data class TraktPersonDetails(
    val id: String?,
    val name: String?,
    val photoUrl: String?,
    val height: String?,
    val bio: String?,
    val actorActress: String?,
    val starSign: String?,
    val birthDate: String?,
    val deathDate: String?,
    val placeOfBirth: String?,
    val placeOfDeath: String?,
    val uniqueName: String?,
    val nicknames: List<String>,
    val alternateNames: List<String>,
    val trivia: List<String>,
    val filmographySections: List<TraktFilmographySection>
)
