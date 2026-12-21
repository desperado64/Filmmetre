package mg.com.filmmetre.presentation.tmdb.TmdbRecommendationsFragment

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbMovieSummary
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbRecommendationsViewModel : ViewModel() {

    val liveData = MutableLiveData<List<TmdbMovieSummary>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getRecommendationsUseCase = TmdbServiceLocator.getTmdbRecommendationsUseCase

    fun parseRecommendations(movieId: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getRecommendationsUseCase(movieId, language)
                .onSuccess { movies ->
                    liveData.value = movies
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB recommendations could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TmdbRecommendationsVM"
    }
}
