package mg.com.filmmetre.presentation.tmdb.Activity.details

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbMovieDetails
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbDetailsViewModel : ViewModel() {

    val liveData = MutableLiveData<TmdbMovieDetails>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getMovieDetailsUseCase = TmdbServiceLocator.getTmdbMovieDetailsUseCase

    fun parseDetails(movieId: Int, language: String, forceRefresh: Boolean = false) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getMovieDetailsUseCase(movieId, language, forceRefresh)
                .onSuccess { details ->
                    liveData.value = details
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB details could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TmdbDetailsViewModel"
    }
}
