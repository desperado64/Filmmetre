package mg.com.filmmetre.trakt.di

import mg.com.filmmetre.data.remote.TraktApiProvider
import mg.com.filmmetre.data.repository.TraktRepositoryImpl
import mg.com.filmmetre.domain.repository.TraktRepository
import mg.com.filmmetre.domain.usecase.GetTraktMoviesUseCase
import mg.com.filmmetre.domain.usecase.GetMovieDetailsUseCase
import mg.com.filmmetre.domain.usecase.GetPersonDetailsUseCase
import mg.com.filmmetre.domain.usecase.SearchTraktMoviesUseCase

object TraktServiceLocator {

    private val traktRepository: TraktRepository by lazy {
        TraktRepositoryImpl(TraktApiProvider.api)
    }

    val getMoviesUseCase: GetTraktMoviesUseCase by lazy {
        GetTraktMoviesUseCase(traktRepository)
    }

    val searchMoviesUseCase: SearchTraktMoviesUseCase by lazy {
        SearchTraktMoviesUseCase(traktRepository)
    }

    val getMovieDetailsUseCase: GetMovieDetailsUseCase by lazy {
        GetMovieDetailsUseCase(traktRepository)
    }

    val getPersonDetailsUseCase: GetPersonDetailsUseCase by lazy {
        GetPersonDetailsUseCase(traktRepository)
    }
}
