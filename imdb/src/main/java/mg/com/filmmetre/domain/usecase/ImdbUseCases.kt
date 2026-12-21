package mg.com.filmmetre.domain.usecase

import mg.com.filmmetre.domain.model.ImdbMovieDetails
import mg.com.filmmetre.domain.model.ImdbMovieSummary
import mg.com.filmmetre.domain.model.ImdbPersonDetails
import mg.com.filmmetre.domain.repository.ImdbRepository

class GetInTheatersUseCase(private val repository: ImdbRepository) {
    suspend operator fun invoke(language: String): Result<List<ImdbMovieSummary>> =
        repository.getInTheaters(language)
}

class GetComingSoonUseCase(private val repository: ImdbRepository) {
    suspend operator fun invoke(language: String, limit: Int = 30): Result<List<ImdbMovieSummary>> =
        repository.getComingSoon(language, limit)
}

class GetMovieDetailsUseCase(private val repository: ImdbRepository) {
    suspend operator fun invoke(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<ImdbMovieDetails> = repository.getMovieDetails(id, language, forceRefresh)
}

class GetPersonDetailsUseCase(private val repository: ImdbRepository) {
    suspend operator fun invoke(
        id: String,
        language: String,
        forceRefresh: Boolean = false
    ): Result<ImdbPersonDetails> = repository.getPersonDetails(id, language, forceRefresh)
}
