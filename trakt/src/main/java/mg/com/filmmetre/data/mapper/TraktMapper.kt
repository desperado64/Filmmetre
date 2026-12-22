package mg.com.filmmetre.data.mapper

import mg.com.filmmetre.data.remote.dto.TraktCastDto
import mg.com.filmmetre.data.remote.dto.TraktCrewMemberDto
import mg.com.filmmetre.data.remote.dto.TraktIdsDto
import mg.com.filmmetre.data.remote.dto.TraktImagesDto
import mg.com.filmmetre.data.remote.dto.TraktMovieDto
import mg.com.filmmetre.data.remote.dto.TraktPeopleDto
import mg.com.filmmetre.data.remote.dto.TraktPersonDto
import mg.com.filmmetre.data.remote.dto.TraktPersonMoviesDto
import mg.com.filmmetre.data.remote.dto.TraktTranslationDto
import mg.com.filmmetre.domain.model.TraktCastMember
import mg.com.filmmetre.domain.model.TraktFilmographyItem
import mg.com.filmmetre.domain.model.TraktFilmographySection
import mg.com.filmmetre.domain.model.TraktMovieDetails
import mg.com.filmmetre.domain.model.TraktMovieSummary
import mg.com.filmmetre.domain.model.TraktPersonDetails
import mg.com.filmmetre.domain.model.TraktPersonRef
import mg.com.filmmetre.domain.model.TraktTrailer
import java.util.Locale

fun TraktIdsDto?.primaryId(): String? =
    this?.trakt?.toString() ?: this?.imdb ?: this?.slug

fun TraktMovieDto.toSummary(): TraktMovieSummary = TraktMovieSummary(
    id = ids.primaryId(),
    title = title,
    posterUrl = images.firstImageUrl(),
    rating = rating,
    releaseDate = formatReleaseDate(released),
    year = year
)

fun TraktMovieDto.toDomain(
    people: TraktPeopleDto? = null,
    relatedMovies: List<TraktMovieDto> = emptyList(),
    translation: TraktTranslationDto? = null
): TraktMovieDetails {
    val localizedTitle = translation?.title?.takeIf { it.isNotBlank() } ?: title
    val localizedOverview = translation?.overview?.takeIf { it.isNotBlank() } ?: overview
    val imdbId = ids?.imdb
    val directors = people?.crew?.get("directing").orEmpty()
        .mapNotNull { it.toPersonRef() }
        .distinctBy { it.id }
    val writers = people?.crew?.get("writing").orEmpty()
        .mapNotNull { it.toPersonRef() }
        .distinctBy { it.id }

    return TraktMovieDetails(
        id = ids.primaryId(),
        imdbId = imdbId,
        title = localizedTitle,
        originalTitle = originalTitle ?: title,
        year = year,
        releaseDate = formatReleaseDate(released),
        runtimeMinutes = runtime,
        posterUrl = images.firstImageUrl(),
        imdbUrl = imdbId?.let { "https://www.imdb.com/title/$it/" },
        countries = listOfNotNull(country?.let(::countryDisplayName)),
        languages = (languages ?: listOfNotNull(language)).map(::languageDisplayName).distinct(),
        genres = genres.orEmpty().map(::genreDisplayName),
        plot = localizedOverview,
        simplePlot = localizedOverview,
        rating = rating,
        metascore = null,
        rated = certification,
        votes = votes,
        type = "movie",
        directors = directors,
        writers = writers,
        actors = people?.cast.orEmpty().mapNotNull { it.toCastMember() },
        similarMovies = relatedMovies.mapNotNull { movie ->
            movie.ids.primaryId()?.let { TraktPersonRef(id = it, name = movie.title) }
        },
        trailer = trailer?.takeIf { it.isNotBlank() }?.let {
            TraktTrailer(title = "Trailer", description = null, videoUrl = it, duration = null)
        }
    )
}

fun TraktPersonDto.toDomain(credits: TraktPersonMoviesDto? = null): TraktPersonDetails {
    val sections = mutableListOf<TraktFilmographySection>()

    val castItems = credits?.cast.orEmpty()
        .mapNotNull { it.movie?.toFilmographyItem() }
        .distinctBy { it.id }
    if (castItems.isNotEmpty()) {
        sections.add(TraktFilmographySection(section = "Acting", filmography = castItems))
    }

    credits?.crew.orEmpty().forEach { (department, list) ->
        val items = list
            .mapNotNull { it.movie?.toFilmographyItem() }
            .distinctBy { it.id }
        if (items.isNotEmpty()) {
            sections.add(
                TraktFilmographySection(
                    section = department.replaceFirstChar { it.uppercaseChar() },
                    filmography = items
                )
            )
        }
    }

    return TraktPersonDetails(
        id = ids.primaryId(),
        name = name,
        photoUrl = images.firstImageUrl(),
        height = null,
        bio = biography,
        actorActress = knownForDepartment ?: gender,
        starSign = null,
        birthDate = normalizeDate(birthday),
        deathDate = normalizeDate(death),
        placeOfBirth = placeOfBirth,
        placeOfDeath = null,
        uniqueName = null,
        nicknames = emptyList(),
        alternateNames = emptyList(),
        trivia = emptyList(),
        filmographySections = sections
    )
}

private fun TraktMovieDto.toFilmographyItem(): TraktFilmographyItem? {
    val id = ids.primaryId() ?: return null
    return TraktFilmographyItem(
        id = id,
        title = title,
        year = year?.toString()
    )
}

private fun TraktCastDto.toCastMember(): TraktCastMember? {
    val person = person ?: return null
    return TraktCastMember(
        id = person.ids.primaryId(),
        name = person.name,
        character = characters?.joinToString(", ") ?: character,
        photoUrl = person.images.firstImageUrl(),
        imdbUrl = person.ids?.imdb?.let { "https://www.imdb.com/name/$it/" },
        characterUrl = null,
        isMain = false
    )
}

private fun TraktCrewMemberDto.toPersonRef(): TraktPersonRef? {
    val person = person ?: return null
    val id = person.ids.primaryId() ?: return null
    return TraktPersonRef(id = id, name = person.name)
}

private fun TraktImagesDto?.firstImageUrl(): String? {
    val raw = this?.poster?.firstOrNull() ?: this?.fanart?.firstOrNull() ?: return null
    return if (raw.startsWith("http://") || raw.startsWith("https://")) raw else "https://$raw"
}

private fun normalizeDate(date: String?): String? =
    date?.takeIf { it.isNotBlank() }?.replace("-", "")

private fun formatReleaseDate(date: String?): String? {
    val value = date?.takeIf { it.isNotBlank() } ?: return null
    return if (value.length >= 10 && value[4] == '-' && value[7] == '-') {
        "${value.substring(8, 10)}.${value.substring(5, 7)}.${value.substring(0, 4)}"
    } else {
        value
    }
}

private fun countryDisplayName(code: String): String {
    val normalized = code.trim().uppercase(Locale.ROOT)
    val name = Locale.Builder()
        .setLanguage("")
        .setRegion(normalized)
        .build()
        .getDisplayCountry(Locale.getDefault())
    return name.ifBlank { normalized }
}

private fun languageDisplayName(code: String): String {
    val normalized = code.trim()
    val name = Locale.forLanguageTag(normalized).getDisplayLanguage(Locale.getDefault())
    return name.ifBlank { normalized.uppercase(Locale.ROOT) }
}

private fun genreDisplayName(genre: String): String =
    genre.split('-', ' ')
        .filter { it.isNotBlank() }
        .joinToString(" ") { word -> word.replaceFirstChar { it.uppercaseChar() } }
