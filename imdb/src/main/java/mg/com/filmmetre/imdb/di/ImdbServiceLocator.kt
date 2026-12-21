package mg.com.filmmetre.imdb.di

import mg.com.filmmetre.data.remote.ImdbApiProvider
import mg.com.filmmetre.data.repository.ImdbRepositoryImpl
import mg.com.filmmetre.domain.repository.ImdbRepository
import mg.com.filmmetre.domain.usecase.GetComingSoonUseCase
import mg.com.filmmetre.domain.usecase.GetInTheatersUseCase
import mg.com.filmmetre.domain.usecase.GetMovieDetailsUseCase
import mg.com.filmmetre.domain.usecase.GetPersonDetailsUseCase

object ImdbServiceLocator {

    private val imdbRepository: ImdbRepository by lazy {
        ImdbRepositoryImpl(ImdbApiProvider.api)
    }

    val getInTheatersUseCase: GetInTheatersUseCase by lazy {
        GetInTheatersUseCase(imdbRepository)
    }

    val getComingSoonUseCase: GetComingSoonUseCase by lazy {
        GetComingSoonUseCase(imdbRepository)
    }

    val getMovieDetailsUseCase: GetMovieDetailsUseCase by lazy {
        GetMovieDetailsUseCase(imdbRepository)
    }

    val getPersonDetailsUseCase: GetPersonDetailsUseCase by lazy {
        GetPersonDetailsUseCase(imdbRepository)
    }
}
