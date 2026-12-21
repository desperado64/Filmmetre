package mg.com.filmmetre.presentation.tmdb.TmdbPeopleCreditsFragment

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbPersonMovieCredits
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbPeopleCreditsViewModel : ViewModel() {

    val liveData = MutableLiveData<TmdbPersonMovieCredits>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getPersonMovieCreditsUseCase = TmdbServiceLocator.getTmdbPersonMovieCreditsUseCase

    fun parseMovieCredits(personId: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getPersonMovieCreditsUseCase(personId, language)
                .onSuccess { credits ->
                    liveData.value = credits
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB person credits could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TmdbPeopleCreditsVM"
    }
}
