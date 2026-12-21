package mg.com.filmmetre.presentation.imdb.Activity.poster

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.ImdbMovieSummary
import mg.com.filmmetre.domain.repository.ImdbListType
import mg.com.filmmetre.imdb.di.ImdbServiceLocator
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.base.BaseViewModel

class ImdbPosterViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getMoviesUseCase = ImdbServiceLocator.getMoviesUseCase

    fun loadPosters(position: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        val listType = when (position) {
            0 -> ImdbListType.TRENDING
            1 -> ImdbListType.BOX_OFFICE
            2 -> ImdbListType.ANTICIPATED
            3 -> ImdbListType.POPULAR
            4 -> ImdbListType.MOST_WATCHED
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

    private fun ImdbMovieSummary.toPosterList(): PosterList = PosterList(
        id = id,
        longText = title,
        link = posterUrl,
        rating = formattedRating,
        shortText = releaseDate ?: ""
    )

    private companion object {
        const val TAG = "ImdbPosterViewModel"
    }
}
