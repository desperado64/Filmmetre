package mg.com.filmmetre.tmdb.di

import mg.com.filmmetre.data.remote.TmdbApiProvider
import mg.com.filmmetre.data.repository.TmdbRepositoryImpl
import mg.com.filmmetre.domain.repository.TmdbRepository
import mg.com.filmmetre.domain.usecase.FindTmdbByImdbIdUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbListUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbMovieCreditsUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbMovieDetailsUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbPersonDetailsUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbPersonMovieCreditsUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbRecommendationsUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbReviewsUseCase
import mg.com.filmmetre.domain.usecase.GetTmdbSimilarUseCase
import mg.com.filmmetre.domain.usecase.SearchTmdbMoviesUseCase

object TmdbServiceLocator {

    private val tmdbRepository: TmdbRepository by lazy {
        TmdbRepositoryImpl(TmdbApiProvider.api)
    }

    val getTmdbListUseCase: GetTmdbListUseCase by lazy {
        GetTmdbListUseCase(tmdbRepository)
    }

    val getTmdbMovieDetailsUseCase: GetTmdbMovieDetailsUseCase by lazy {
        GetTmdbMovieDetailsUseCase(tmdbRepository)
    }

    val getTmdbMovieCreditsUseCase: GetTmdbMovieCreditsUseCase by lazy {
        GetTmdbMovieCreditsUseCase(tmdbRepository)
    }

    val getTmdbRecommendationsUseCase: GetTmdbRecommendationsUseCase by lazy {
        GetTmdbRecommendationsUseCase(tmdbRepository)
    }

    val getTmdbSimilarUseCase: GetTmdbSimilarUseCase by lazy {
        GetTmdbSimilarUseCase(tmdbRepository)
    }

    val getTmdbPersonDetailsUseCase: GetTmdbPersonDetailsUseCase by lazy {
        GetTmdbPersonDetailsUseCase(tmdbRepository)
    }

    val getTmdbPersonMovieCreditsUseCase: GetTmdbPersonMovieCreditsUseCase by lazy {
        GetTmdbPersonMovieCreditsUseCase(tmdbRepository)
    }

    val getTmdbReviewsUseCase: GetTmdbReviewsUseCase by lazy {
        GetTmdbReviewsUseCase(tmdbRepository)
    }

    val searchTmdbMoviesUseCase: SearchTmdbMoviesUseCase by lazy {
        SearchTmdbMoviesUseCase(tmdbRepository)
    }

    val findTmdbByImdbIdUseCase: FindTmdbByImdbIdUseCase by lazy {
        FindTmdbByImdbIdUseCase(tmdbRepository)
    }
}
