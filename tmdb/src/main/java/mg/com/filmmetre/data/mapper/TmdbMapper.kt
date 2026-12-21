package mg.com.filmmetre.data.mapper

import mg.com.filmmetre.data.remote.dto.TmdbCastDto
import mg.com.filmmetre.data.remote.dto.TmdbCompanyDto
import mg.com.filmmetre.data.remote.dto.TmdbCountryDto
import mg.com.filmmetre.data.remote.dto.TmdbCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbCrewDto
import mg.com.filmmetre.data.remote.dto.TmdbFindDto
import mg.com.filmmetre.data.remote.dto.TmdbGenreDto
import mg.com.filmmetre.data.remote.dto.TmdbLanguageDto
import mg.com.filmmetre.data.remote.dto.TmdbMovieDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbMovieSummaryDto
import mg.com.filmmetre.data.remote.dto.TmdbPageDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonCastDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonCrewDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonDetailsDto
import mg.com.filmmetre.data.remote.dto.TmdbPersonMovieCreditsDto
import mg.com.filmmetre.data.remote.dto.TmdbReviewDto
import mg.com.filmmetre.data.remote.dto.TmdbReviewsPageDto
import mg.com.filmmetre.domain.model.TmdbCastMember
import mg.com.filmmetre.domain.model.TmdbCompany
import mg.com.filmmetre.domain.model.TmdbCountry
import mg.com.filmmetre.domain.model.TmdbCredits
import mg.com.filmmetre.domain.model.TmdbCrewMember
import mg.com.filmmetre.domain.model.TmdbFind
import mg.com.filmmetre.domain.model.TmdbGenre
import mg.com.filmmetre.domain.model.TmdbLanguage
import mg.com.filmmetre.domain.model.TmdbMovieDetails
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.domain.model.TmdbPersonCastCredit
import mg.com.filmmetre.domain.model.TmdbPersonCrewCredit
import mg.com.filmmetre.domain.model.TmdbPersonDetails
import mg.com.filmmetre.domain.model.TmdbPersonMovieCredits
import mg.com.filmmetre.domain.model.TmdbReview

fun TmdbPageDto.toMovies(): List<TmdbMovieSummary> =
    results.orEmpty().map { it.toDomain() }

fun TmdbMovieSummaryDto.toDomain(): TmdbMovieSummary = TmdbMovieSummary(
    id = id,
    title = title,
    originalTitle = originalTitle,
    posterPath = posterPath,
    releaseDate = releaseDate,
    voteAverage = voteAverage,
    voteCount = voteCount,
    overview = overview,
    originalLanguage = originalLanguage,
    popularity = popularity
)

fun TmdbMovieDetailsDto.toDomain(): TmdbMovieDetails = TmdbMovieDetails(
    id = id,
    title = title,
    originalTitle = originalTitle,
    originalLanguage = originalLanguage,
    releaseDate = releaseDate,
    runtime = runtime,
    voteAverage = voteAverage,
    voteCount = voteCount,
    popularity = popularity,
    budget = budget,
    revenue = revenue,
    posterPath = posterPath,
    backdropPath = backdropPath,
    overview = overview,
    homepage = homepage,
    imdbId = imdbId,
    status = status,
    tagline = tagline,
    adult = adult,
    video = video,
    genres = genres.orEmpty().map { it.toDomain() },
    productionCompanies = productionCompanies.orEmpty().map { it.toDomain() },
    productionCountries = productionCountries.orEmpty().map { it.toDomain() },
    spokenLanguages = spokenLanguages.orEmpty().map { it.toDomain() }
)

fun TmdbCreditsDto.toDomain(): TmdbCredits = TmdbCredits(
    id = id,
    cast = cast.orEmpty().map { it.toDomain() },
    crew = crew.orEmpty().map { it.toDomain() }
)

fun TmdbPersonDetailsDto.toDomain(): TmdbPersonDetails = TmdbPersonDetails(
    id = id,
    name = name,
    birthday = birthday,
    deathday = deathday,
    knownForDepartment = knownForDepartment,
    gender = gender,
    biography = biography,
    popularity = popularity,
    placeOfBirth = placeOfBirth,
    profilePath = profilePath,
    alsoKnownAs = alsoKnownAs.orEmpty().filterNotNull(),
    adult = adult,
    imdbId = imdbId,
    homepage = homepage
)

fun TmdbPersonMovieCreditsDto.toDomain(): TmdbPersonMovieCredits = TmdbPersonMovieCredits(
    id = id,
    cast = cast.orEmpty().map { it.toDomain() },
    crew = crew.orEmpty().map { it.toDomain() }
)

fun TmdbReviewsPageDto.toReviews(): List<TmdbReview> =
    results.orEmpty().map { it.toDomain() }

fun TmdbFindDto.toDomain(): TmdbFind = TmdbFind(
    movieResults = movieResults.orEmpty().map { it.toDomain() }
)

private fun TmdbGenreDto.toDomain(): TmdbGenre = TmdbGenre(id = id, name = name)

private fun TmdbCompanyDto.toDomain(): TmdbCompany = TmdbCompany(
    id = id,
    name = name,
    logoPath = logoPath,
    originCountry = originCountry
)

private fun TmdbCountryDto.toDomain(): TmdbCountry = TmdbCountry(
    iso31661 = iso31661,
    name = name
)

private fun TmdbLanguageDto.toDomain(): TmdbLanguage = TmdbLanguage(
    iso6391 = iso6391,
    name = name
)

private fun TmdbCastDto.toDomain(): TmdbCastMember = TmdbCastMember(
    id = id,
    name = name,
    character = character,
    profilePath = profilePath,
    knownForDepartment = knownForDepartment
)

private fun TmdbCrewDto.toDomain(): TmdbCrewMember = TmdbCrewMember(
    id = id,
    name = name,
    profilePath = profilePath,
    job = job,
    department = department
)

private fun TmdbPersonCastDto.toDomain(): TmdbPersonCastCredit = TmdbPersonCastCredit(
    id = id,
    title = title,
    originalTitle = originalTitle,
    character = character,
    posterPath = posterPath,
    voteAverage = voteAverage
)

private fun TmdbPersonCrewDto.toDomain(): TmdbPersonCrewCredit = TmdbPersonCrewCredit(
    id = id,
    title = title,
    posterPath = posterPath,
    job = job,
    department = department,
    voteAverage = voteAverage
)

private fun TmdbReviewDto.toDomain(): TmdbReview = TmdbReview(
    id = id,
    author = author,
    avatarPath = authorDetails?.avatarPath,
    rating = authorDetails?.rating,
    content = content,
    createdAt = createdAt,
    updatedAt = updatedAt
)
