package mg.com.filmmetre.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TraktIdsDto(
    @SerializedName("trakt") val trakt: Int? = null,
    @SerializedName("slug") val slug: String? = null,
    @SerializedName("imdb") val imdb: String? = null,
    @SerializedName("tmdb") val tmdb: Int? = null
)

data class TraktImagesDto(
    @SerializedName("fanart") val fanart: List<String>? = null,
    @SerializedName("poster") val poster: List<String>? = null,
    @SerializedName("logo") val logo: List<String>? = null
)

data class TraktMovieDto(
    @SerializedName("title") val title: String? = null,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("ids") val ids: TraktIdsDto? = null,
    @SerializedName("images") val images: TraktImagesDto? = null,
    @SerializedName("tagline") val tagline: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("released") val released: String? = null,
    @SerializedName("runtime") val runtime: Int? = null,
    @SerializedName("country") val country: String? = null,
    @SerializedName("languages") val languages: List<String>? = null,
    @SerializedName("genres") val genres: List<String>? = null,
    @SerializedName("certification") val certification: String? = null,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("rating") val rating: Double? = null,
    @SerializedName("votes") val votes: Int? = null,
    @SerializedName("trailer") val trailer: String? = null,
    @SerializedName("homepage") val homepage: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("language") val language: String? = null
)

data class TraktTrendingDto(
    @SerializedName("watchers") val watchers: Int? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktBoxOfficeDto(
    @SerializedName("revenue") val revenue: Long? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktAnticipatedDto(
    @SerializedName("list_count") val listCount: Int? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktWatchedDto(
    @SerializedName("watcher_count") val watcherCount: Int? = null,
    @SerializedName("play_count") val playCount: Int? = null,
    @SerializedName("collected_count") val collectedCount: Int? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktSearchResultDto(
    @SerializedName("type") val type: String? = null,
    @SerializedName("score") val score: Double? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktPersonDto(
    @SerializedName("name") val name: String? = null,
    @SerializedName("ids") val ids: TraktIdsDto? = null,
    @SerializedName("images") val images: TraktImagesDto? = null,
    @SerializedName("biography") val biography: String? = null,
    @SerializedName("birthday") val birthday: String? = null,
    @SerializedName("death") val death: String? = null,
    @SerializedName("place_of_birth") val placeOfBirth: String? = null,
    @SerializedName("gender") val gender: String? = null,
    @SerializedName("known_for_department") val knownForDepartment: String? = null,
    @SerializedName("homepage") val homepage: String? = null
)

data class TraktCastDto(
    @SerializedName("characters") val characters: List<String>? = null,
    @SerializedName("character") val character: String? = null,
    @SerializedName("person") val person: TraktPersonDto? = null
)

data class TraktCrewMemberDto(
    @SerializedName("jobs") val jobs: List<String>? = null,
    @SerializedName("job") val job: String? = null,
    @SerializedName("person") val person: TraktPersonDto? = null
)

data class TraktPeopleDto(
    @SerializedName("cast") val cast: List<TraktCastDto>? = null,
    @SerializedName("crew") val crew: Map<String, List<TraktCrewMemberDto>>? = null
)

data class TraktMovieCreditCastDto(
    @SerializedName("characters") val characters: List<String>? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktMovieCreditCrewDto(
    @SerializedName("jobs") val jobs: List<String>? = null,
    @SerializedName("movie") val movie: TraktMovieDto? = null
)

data class TraktPersonMoviesDto(
    @SerializedName("cast") val cast: List<TraktMovieCreditCastDto>? = null,
    @SerializedName("crew") val crew: Map<String, List<TraktMovieCreditCrewDto>>? = null
)

data class TraktTranslationDto(
    @SerializedName("title") val title: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("tagline") val tagline: String? = null,
    @SerializedName("language") val language: String? = null,
    @SerializedName("country") val country: String? = null
)
