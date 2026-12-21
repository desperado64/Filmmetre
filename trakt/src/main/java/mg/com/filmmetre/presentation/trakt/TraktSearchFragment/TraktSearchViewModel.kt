package mg.com.filmmetre.presentation.trakt.TraktSearchFragment

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TraktMovieSummary
import mg.com.filmmetre.trakt.di.TraktServiceLocator
import mg.com.filmmetre.model.main.PosterList

class TraktSearchViewModel : ViewModel() {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val searchMoviesUseCase = TraktServiceLocator.searchMoviesUseCase

    fun search(title: String, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            searchMoviesUseCase(title, language)
                .onSuccess { movies ->
                    liveData.value = movies.map { it.toPosterList() }.toMutableList()
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "Trakt search could not be loaded", error)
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
        const val TAG = "TraktSearchViewModel"
    }
}
