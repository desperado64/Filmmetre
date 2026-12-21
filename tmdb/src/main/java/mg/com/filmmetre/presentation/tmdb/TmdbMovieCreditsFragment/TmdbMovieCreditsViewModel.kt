package mg.com.filmmetre.presentation.tmdb.TmdbMovieCreditsFragment

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbCredits
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbMovieCreditsViewModel : ViewModel() {

    val liveData = MutableLiveData<TmdbCredits>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getMovieCreditsUseCase = TmdbServiceLocator.getTmdbMovieCreditsUseCase

    fun parseCredits(movieId: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getMovieCreditsUseCase(movieId, language)
                .onSuccess { credits ->
                    liveData.value = credits
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB movie credits could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TmdbMovieCreditsVM"
    }
}
