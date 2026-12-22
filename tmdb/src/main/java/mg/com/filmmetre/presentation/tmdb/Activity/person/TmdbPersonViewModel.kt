package mg.com.filmmetre.presentation.tmdb.Activity.person

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TmdbPersonDetails
import mg.com.filmmetre.tmdb.di.TmdbServiceLocator

class TmdbPersonViewModel : ViewModel() {

    val liveData = MutableLiveData<TmdbPersonDetails>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getPersonDetailsUseCase = TmdbServiceLocator.getTmdbPersonDetailsUseCase

    fun parsePerson(personId: Int, language: String, forceRefresh: Boolean = false) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getPersonDetailsUseCase(personId, language, forceRefresh)
                .onSuccess { details ->
                    liveData.value = details
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "TMDB person could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TmdbPersonViewModel"
    }
}
