package mg.com.filmmetre.data.mapper

import mg.com.filmmetre.data.remote.dto.ActorDto
import mg.com.filmmetre.data.remote.dto.FilmographySectionDto
import mg.com.filmmetre.data.remote.dto.MovieDto
import mg.com.filmmetre.data.remote.dto.NameDto
import mg.com.filmmetre.data.remote.dto.NamedRefDto
import mg.com.filmmetre.data.remote.dto.TrailerDto
import mg.com.filmmetre.domain.model.ImdbCastMember
import mg.com.filmmetre.domain.model.ImdbFilmographyItem
import mg.com.filmmetre.domain.model.ImdbFilmographySection
import mg.com.filmmetre.domain.model.ImdbMovieDetails
import mg.com.filmmetre.domain.model.ImdbMovieSummary
import mg.com.filmmetre.domain.model.ImdbPersonDetails
import mg.com.filmmetre.domain.model.ImdbPersonRef
import mg.com.filmmetre.domain.model.ImdbTrailer

fun MovieDto.toDomain(): ImdbMovieDetails = ImdbMovieDetails(
    id = idIMDB,
    title = title,
    originalTitle = originalTitle,
    year = year?.trim()?.toIntOrNull(),
    releaseDate = releaseDate,
    runtimeMinutes = runtime?.trim()?.toIntOrNull(),
    posterUrl = urlPoster,
    imdbUrl = urlIMDB,
    countries = countries?.filterNotNull().orEmpty(),
    languages = languages?.filterNotNull().orEmpty(),
    genres = genres?.filterNotNull().orEmpty(),
    plot = plot,
    simplePlot = simplePlot,
    rating = rating?.trim()?.toDoubleOrNull(),
    metascore = metascore?.trim()?.toIntOrNull(),
    rated = rated,
    votes = votes?.trim()?.toIntOrNull(),
    type = type,
    directors = directors.orEmpty().map { it.toDomain() },
    writers = writers.orEmpty().map { it.toDomain() },
    actors = actors.orEmpty().map { it.toDomain() },
    similarMovies = similarMovies.orEmpty().map { it.toDomain() },
    trailer = trailer?.toDomain()
)

fun MovieDto.toSummary(): ImdbMovieSummary = ImdbMovieSummary(
    id = idIMDB,
    title = title,
    posterUrl = urlPoster,
    rating = rating?.trim()?.toDoubleOrNull(),
    releaseDate = releaseDate,
    year = year?.trim()?.toIntOrNull()
)

fun NameDto.toDomain(): ImdbPersonDetails {
    val born = bornDeath
    return ImdbPersonDetails(
        id = idIMDB,
        name = name,
        photoUrl = urlPhoto,
        height = height,
        bio = bio,
        actorActress = actorActress,
        starSign = starSign,
        birthDate = born?.birthdate,
        deathDate = born?.dateOfDead,
        placeOfBirth = born?.placeOfBirth,
        placeOfDeath = born?.placeOfDeath,
        uniqueName = uniqueName,
        nicknames = nicknames?.filterNotNull().orEmpty(),
        alternateNames = alternateNames?.filterNotNull().orEmpty(),
        trivia = trivia?.filterNotNull().orEmpty(),
        filmographySections = filmographies.orEmpty().map { it.toDomain() }
    )
}

private fun NamedRefDto.toDomain(): ImdbPersonRef = ImdbPersonRef(id = id, name = name)

private fun ActorDto.toDomain(): ImdbCastMember = ImdbCastMember(
    id = idIMDB,
    name = name,
    character = character,
    photoUrl = urlPhoto,
    imdbUrl = urlIMDB,
    characterUrl = urlCharacter,
    isMain = main ?: false
)

private fun TrailerDto.toDomain(): ImdbTrailer = ImdbTrailer(
    title = title,
    description = description,
    videoUrl = videoURL,
    duration = duration
)

private fun FilmographySectionDto.toDomain(): ImdbFilmographySection = ImdbFilmographySection(
    section = section,
    filmography = filmography.orEmpty().map { item ->
        ImdbFilmographyItem(
            id = item.imdbId,
            title = item.title,
            year = item.year
        )
    }
)
