package mg.com.filmmetre.di

import mg.com.filmmetre.imdb.di.ImdbServiceLocator
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

/**
 * App-level composition root for features that need both IMDb and TMDb.
 * Feature-local dependencies live in their own ServiceLocator objects.
 */
object ServiceLocator {

    val getMovieDetailsUseCase
        get() = ImdbServiceLocator.getMovieDetailsUseCase

    val getTmdbMovieDetailsUseCase
        get() = TmdbServiceLocator.getTmdbMovieDetailsUseCase

    val findTmdbByImdbIdUseCase
        get() = TmdbServiceLocator.findTmdbByImdbIdUseCase
}
