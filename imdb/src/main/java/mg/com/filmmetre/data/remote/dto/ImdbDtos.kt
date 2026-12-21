package mg.com.filmmetre.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ImdbApiErrorDto(
    @SerializedName("code") val code: Int? = null,
    @SerializedName("message") val message: String? = null
)

data class IdOnlyDto(
    @SerializedName("idIMDB") val idIMDB: String? = null
)

data class InTheatersDataDto(
    @SerializedName("inTheaters") val inTheaters: List<IdOnlyDto>? = null
)

data class InTheatersResponseDto(
    @SerializedName("data") val data: InTheatersDataDto? = null,
    @SerializedName("error") val error: ImdbApiErrorDto? = null
)

data class ComingSoonGroupDto(
    @SerializedName("date") val date: String? = null,
    @SerializedName("movies") val movies: List<IdOnlyDto>? = null
)

data class ComingSoonDataDto(
    @SerializedName("comingSoon") val comingSoon: List<ComingSoonGroupDto>? = null
)

data class ComingSoonResponseDto(
    @SerializedName("data") val data: ComingSoonDataDto? = null,
    @SerializedName("error") val error: ImdbApiErrorDto? = null
)

data class NamedRefDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null
)

data class ActorDto(
    @SerializedName("idIMDB") val idIMDB: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("character") val character: String? = null,
    @SerializedName("urlPhoto") val urlPhoto: String? = null,
    @SerializedName("urlIMDB") val urlIMDB: String? = null,
    @SerializedName("urlCharacter") val urlCharacter: String? = null,
    @SerializedName("main") val main: Boolean? = null
)

data class TrailerDto(
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("videoURL") val videoURL: String? = null,
    @SerializedName("duration") val duration: String? = null
)

data class MovieDto(
    @SerializedName("idIMDB") val idIMDB: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("originalTitle") val originalTitle: String? = null,
    @SerializedName("year") val year: String? = null,
    @SerializedName("releaseDate") val releaseDate: String? = null,
    @SerializedName("runtime") val runtime: String? = null,
    @SerializedName("urlPoster") val urlPoster: String? = null,
    @SerializedName("urlIMDB") val urlIMDB: String? = null,
    @SerializedName("countries") val countries: List<String>? = null,
    @SerializedName("languages") val languages: List<String>? = null,
    @SerializedName("genres") val genres: List<String>? = null,
    @SerializedName("plot") val plot: String? = null,
    @SerializedName("simplePlot") val simplePlot: String? = null,
    @SerializedName("rating") val rating: String? = null,
    @SerializedName("metascore") val metascore: String? = null,
    @SerializedName("rated") val rated: String? = null,
    @SerializedName("votes") val votes: String? = null,
    @SerializedName("type") val type: String? = null,
    @SerializedName("directors") val directors: List<NamedRefDto>? = null,
    @SerializedName("writers") val writers: List<NamedRefDto>? = null,
    @SerializedName("actors") val actors: List<ActorDto>? = null,
    @SerializedName("similarMovies") val similarMovies: List<NamedRefDto>? = null,
    @SerializedName("trailer") val trailer: TrailerDto? = null
)

data class MoviesDataDto(
    @SerializedName("movies") val movies: List<MovieDto>? = null
)

data class MovieDetailsResponseDto(
    @SerializedName("data") val data: MoviesDataDto? = null,
    @SerializedName("error") val error: ImdbApiErrorDto? = null
)

data class BornDeathDto(
    @SerializedName("birthdate") val birthdate: String? = null,
    @SerializedName("placeOfBirth") val placeOfBirth: String? = null,
    @SerializedName("dateOfDead") val dateOfDead: String? = null,
    @SerializedName("placeOfDeath") val placeOfDeath: String? = null
)

data class FilmographyItemDto(
    @SerializedName("IMDBId") val imdbId: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("year") val year: String? = null
)

data class FilmographySectionDto(
    @SerializedName("section") val section: String? = null,
    @SerializedName("filmography") val filmography: List<FilmographyItemDto>? = null
)

data class NameDto(
    @SerializedName("idIMDB") val idIMDB: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("urlPhoto") val urlPhoto: String? = null,
    @SerializedName("urlIMDB") val urlIMDB: String? = null,
    @SerializedName("height") val height: String? = null,
    @SerializedName("bio") val bio: String? = null,
    @SerializedName("actorActress") val actorActress: String? = null,
    @SerializedName("starSign") val starSign: String? = null,
    @SerializedName("uniqueName") val uniqueName: String? = null,
    @SerializedName("bornDeath") val bornDeath: BornDeathDto? = null,
    @SerializedName("nicknames") val nicknames: List<String>? = null,
    @SerializedName("alternateNames") val alternateNames: List<String>? = null,
    @SerializedName("trivia") val trivia: List<String>? = null,
    @SerializedName("filmographies") val filmographies: List<FilmographySectionDto>? = null
)

data class NamesDataDto(
    @SerializedName("names") val names: List<NameDto>? = null
)

data class PersonResponseDto(
    @SerializedName("data") val data: NamesDataDto? = null,
    @SerializedName("error") val error: ImdbApiErrorDto? = null
)
