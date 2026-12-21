package mg.com.filmmetre.presentation.tmdb.TmdbSearchFragment

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbSearchViewModel : ViewModel() {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val searchMoviesUseCase = TmdbServiceLocator.searchTmdbMoviesUseCase

    fun Search(title: String, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            searchMoviesUseCase(title, language)
                .onSuccess { movies ->
                    liveData.value = movies.map { it.toPosterList() }.toMutableList()
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB search could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private fun TmdbMovieSummary.toPosterList(): PosterList = PosterList(
        id = id.toString(),
        longText = title,
        link = posterUrl,
        rating = roundedRating,
        shortText = releaseDate
    )

    private companion object {
        const val TAG = "TmdbSearchViewModel"
    }
}
