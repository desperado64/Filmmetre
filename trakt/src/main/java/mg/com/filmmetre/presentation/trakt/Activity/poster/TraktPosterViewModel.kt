package mg.com.filmmetre.presentation.trakt.Activity.poster

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TraktMovieSummary
import mg.com.filmmetre.domain.repository.TraktListType
import mg.com.filmmetre.trakt.di.TraktServiceLocator
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.base.BaseViewModel

class TraktPosterViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getMoviesUseCase = TraktServiceLocator.getMoviesUseCase

    fun loadPosters(position: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        val listType = when (position) {
            0 -> TraktListType.TRENDING
            1 -> TraktListType.BOX_OFFICE
            2 -> TraktListType.ANTICIPATED
            3 -> TraktListType.POPULAR
            4 -> TraktListType.MOST_WATCHED
            else -> {
                errMsg.value = true
                isLoading.value = false
                return
            }
        }

        viewModelScope.launch {
            val result = getMoviesUseCase(listType, language)

            result.onSuccess { movies ->
                if (movies.isEmpty()) {
                    errMsg.value = true
                } else {
                    liveData.value = movies.map { it.toPosterList() }.toMutableList()
                    errMsg.value = false
                }
            }.onFailure { error ->
                Log.e(TAG, "Trakt list could not be loaded", error)
                errMsg.value = true
            }
            isLoading.value = false
        }
    }

    private fun TraktMovieSummary.toPosterList(): PosterList = PosterList(
        id = id,
        longText = title,
        link = posterUrl,
        rating = formattedRating,
        shortText = releaseDate ?: ""
    )

    private companion object {
        const val TAG = "TraktPosterViewModel"
    }
}
