package mg.com.filmmetre.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TmdbMovieSummaryDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("title") val title: String? = null,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("vote_count") val voteCount: Int = 0,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("original_language") val originalLanguage: String? = null,
    @SerializedName("popularity") val popularity: Double = 0.0
)

data class TmdbPageDto(
    @SerializedName("page") val page: Int = 0,
    @SerializedName("results") val results: List<TmdbMovieSummaryDto>? = null,
    @SerializedName("total_pages") val totalPages: Int = 0,
    @SerializedName("total_results") val totalResults: Int = 0
)

data class TmdbGenreDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String? = null
)

data class TmdbCompanyDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String? = null,
    @SerializedName("logo_path") val logoPath: String? = null,
    @SerializedName("origin_country") val originCountry: String? = null
)

data class TmdbCountryDto(
    @SerializedName("iso_3166_1") val iso31661: String? = null,
    @SerializedName("name") val name: String? = null
)

data class TmdbLanguageDto(
    @SerializedName("iso_639_1") val iso6391: String? = null,
    @SerializedName("name") val name: String? = null
)

data class TmdbMovieDetailsDto(
    @SerializedName("adult") val adult: Boolean? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("budget") val budget: Long = 0,
    @SerializedName("genres") val genres: List<TmdbGenreDto>? = null,
    @SerializedName("homepage") val homepage: String? = null,
    @SerializedName("id") val id: Int = 0,
    @SerializedName("imdb_id") val imdbId: String? = null,
    @SerializedName("original_language") val originalLanguage: String? = null,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("production_companies") val productionCompanies: List<TmdbCompanyDto>? = null,
    @SerializedName("production_countries") val productionCountries: List<TmdbCountryDto>? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("revenue") val revenue: Long = 0,
    @SerializedName("runtime") val runtime: Int? = null,
    @SerializedName("spoken_languages") val spokenLanguages: List<TmdbLanguageDto>? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("tagline") val tagline: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("video") val video: Boolean? = null,
    @SerializedName("vote_average") val voteAverage: Double? = null,
    @SerializedName("vote_count") val voteCount: Int = 0
)

data class TmdbCastDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String? = null,
    @SerializedName("character") val character: String? = null,
    @SerializedName("profile_path") val profilePath: String? = null,
    @SerializedName("known_for_department") val knownForDepartment: String? = null
)

data class TmdbCrewDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String? = null,
    @SerializedName("profile_path") val profilePath: String? = null,
    @SerializedName("job") val job: String? = null,
    @SerializedName("department") val department: String? = null
)

data class TmdbCreditsDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("cast") val cast: List<TmdbCastDto>? = null,
    @SerializedName("crew") val crew: List<TmdbCrewDto>? = null
)

data class TmdbPersonDetailsDto(
    @SerializedName("birthday") val birthday: String? = null,
    @SerializedName("known_for_department") val knownForDepartment: String? = null,
    @SerializedName("deathday") val deathday: String? = null,
    @SerializedName("id") val id: Int = 0,
    @SerializedName("name") val name: String? = null,
    @SerializedName("also_known_as") val alsoKnownAs: List<String>? = null,
    @SerializedName("gender") val gender: Int = 0,
    @SerializedName("biography") val biography: String? = null,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("place_of_birth") val placeOfBirth: String? = null,
    @SerializedName("profile_path") val profilePath: String? = null,
    @SerializedName("adult") val adult: Boolean? = null,
    @SerializedName("imdb_id") val imdbId: String? = null,
    @SerializedName("homepage") val homepage: String? = null
)

data class TmdbPersonCastDto(
    @SerializedName("character") val character: String? = null,
    @SerializedName("credit_id") val creditId: String? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("vote_count") val voteCount: Int = 0,
    @SerializedName("video") val video: Boolean? = null,
    @SerializedName("adult") val adult: Boolean? = null,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("title") val title: String? = null,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("id") val id: Int = 0,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("original_language") val originalLanguage: String? = null,
    @SerializedName("original_title") val originalTitle: String? = null
)

data class TmdbPersonCrewDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("department") val department: String? = null,
    @SerializedName("original_language") val originalLanguage: String? = null,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("job") val job: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("vote_count") val voteCount: Int = 0,
    @SerializedName("video") val video: Boolean? = null,
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("popularity") val popularity: Double = 0.0,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("adult") val adult: Boolean? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("credit_id") val creditId: String? = null
)

data class TmdbPersonMovieCreditsDto(
    @SerializedName("cast") val cast: List<TmdbPersonCastDto>? = null,
    @SerializedName("crew") val crew: List<TmdbPersonCrewDto>? = null,
    @SerializedName("id") val id: Int = 0
)

data class TmdbAuthorDetailsDto(
    @SerializedName("name") val name: String? = null,
    @SerializedName("username") val username: String? = null,
    @SerializedName("avatar_path") val avatarPath: String? = null,
    @SerializedName("rating") val rating: Double? = null
)

data class TmdbReviewDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("author") val author: String? = null,
    @SerializedName("author_details") val authorDetails: TmdbAuthorDetailsDto? = null,
    @SerializedName("content") val content: String? = null,
    @SerializedName("url") val url: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("updated_at") val updatedAt: String? = null
)

data class TmdbReviewsPageDto(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("page") val page: Int = 0,
    @SerializedName("results") val results: List<TmdbReviewDto>? = null,
    @SerializedName("total_pages") val totalPages: Int = 0,
    @SerializedName("total_results") val totalResults: Int = 0
)

data class TmdbFindDto(
    @SerializedName("movie_results") val movieResults: List<TmdbMovieSummaryDto>? = null
)
