package mg.com.filmmetre.presentation.mutual.Activity.rating

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.di.ServiceLocator
import mg.com.filmmetre.model.main.RatingResults

class RatingViewModel : ViewModel() {

    val liveData = MutableLiveData<RatingResults>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val ratingResult = RatingResults()
    private val getMovieDetailsUseCase = ServiceLocator.getMovieDetailsUseCase
    private val getTmdbMovieDetailsUseCase = ServiceLocator.getTmdbMovieDetailsUseCase
    private val findTmdbByImdbIdUseCase = ServiceLocator.findTmdbByImdbIdUseCase

    fun parseTmdbDetails(movieId: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getTmdbMovieDetailsUseCase(movieId, language)
                .onSuccess { details ->
                    ratingResult.tmdbDetails = details
                    liveData.value = ratingResult
                    errMsg.value = false
                }
                .onFailure { error ->
                    errMsg.value = true
                    Log.e(TAG, "TMDB details could not be loaded", error)
                }
            isLoading.value = false
        }
    }

    fun parseImdbDetails(id: String, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getMovieDetailsUseCase(id, language)
                .onSuccess { details ->
                    ratingResult.imdbDetails = details
                    liveData.value = ratingResult
                    errMsg.value = false
                }
                .onFailure { error ->
                    errMsg.value = true
                    Log.e(TAG, "IMDB details could not be loaded", error)
                }
            isLoading.value = false
        }
    }

    fun parseTmdbFindDetails(externalId: String, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            findTmdbByImdbIdUseCase(externalId, language)
                .onSuccess { find ->
                    ratingResult.tmdbFind = find
                    liveData.value = ratingResult
                    errMsg.value = false
                }
                .onFailure { error ->
                    errMsg.value = true
                    Log.e(TAG, "TMDB find could not be loaded", error)
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "RatingViewModel"
    }
}
