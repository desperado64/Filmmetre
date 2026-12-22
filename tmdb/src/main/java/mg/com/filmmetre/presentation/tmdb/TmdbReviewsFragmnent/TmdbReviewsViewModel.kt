package mg.com.filmmetre.presentation.tmdb.TmdbReviewsFragmnent

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbReview
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbReviewsViewModel : ViewModel() {

    val liveData = MutableLiveData<List<TmdbReview>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getReviewsUseCase = TmdbServiceLocator.getTmdbReviewsUseCase

    fun parseReviews(movieId: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getReviewsUseCase(movieId, language)
                .onSuccess { reviews ->
                    liveData.value = reviews
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB reviews could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TmdbReviewsViewModel"
    }
}
