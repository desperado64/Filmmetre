package mg.com.filmmetre.presentation.tmdb.Activity.poster

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbImageUrl
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.domain.usecase.TmdbListType
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.base.BaseViewModel
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbPosterViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getTmdbListUseCase = TmdbServiceLocator.getTmdbListUseCase

    fun loadPosters(position: Int, language: String) {
        val type = when (position) {
            0 -> TmdbListType.NOW_PLAYING
            1 -> TmdbListType.UPCOMING
            2 -> TmdbListType.POPULAR
            3 -> TmdbListType.TOP_RATED
            else -> {
                errMsg.value = true
                return
            }
        }

        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getTmdbListUseCase(type, language)
                .onSuccess { movies ->
                    liveData.value = movies.map { it.toPosterList() }.toMutableList()
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB list could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private fun TmdbMovieSummary.toPosterList(): PosterList = PosterList(
        id = id.toString(),
        longText = title,
        link = TmdbImageUrl.build(posterPath),
        rating = roundedRating,
        shortText = releaseDate
    )

    private companion object {
        const val TAG = "TmdbPosterViewModel"
    }
}
