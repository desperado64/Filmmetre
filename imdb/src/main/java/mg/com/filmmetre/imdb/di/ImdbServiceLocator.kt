package mg.com.filmmetre.imdb.di

import mg.com.filmmetre.data.remote.ImdbApiProvider
import mg.com.filmmetre.data.repository.ImdbRepositoryImpl
import mg.com.filmmetre.domain.repository.ImdbRepository
import mg.com.filmmetre.domain.usecase.GetImdbMoviesUseCase
import mg.com.filmmetre.domain.usecase.GetMovieDetailsUseCase
import mg.com.filmmetre.domain.usecase.GetPersonDetailsUseCase
import mg.com.filmmetre.domain.usecase.SearchImdbMoviesUseCase

object ImdbServiceLocator {

    private val imdbRepository: ImdbRepository by lazy {
        ImdbRepositoryImpl(ImdbApiProvider.api)
    }

    val getMoviesUseCase: GetImdbMoviesUseCase by lazy {
        GetImdbMoviesUseCase(imdbRepository)
    }

    val searchMoviesUseCase: SearchImdbMoviesUseCase by lazy {
        SearchImdbMoviesUseCase(imdbRepository)
    }

    val getMovieDetailsUseCase: GetMovieDetailsUseCase by lazy {
        GetMovieDetailsUseCase(imdbRepository)
    }

    val getPersonDetailsUseCase: GetPersonDetailsUseCase by lazy {
        GetPersonDetailsUseCase(imdbRepository)
    }
}
