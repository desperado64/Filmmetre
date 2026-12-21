package mg.com.filmmetre.presentation.trakt.Activity.person

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.domain.model.TraktPersonDetails
import mg.com.filmmetre.trakt.di.TraktServiceLocator

class TraktPersonViewModel : ViewModel() {

    val liveData = MutableLiveData<TraktPersonDetails>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getPersonDetailsUseCase = TraktServiceLocator.getPersonDetailsUseCase

    fun parsePerson(personId: String, language: String, forceRefresh: Boolean = false) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getPersonDetailsUseCase(personId, language, forceRefresh)
                .onSuccess { person ->
                    liveData.value = person
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "Trakt person details could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    private companion object {
        const val TAG = "TraktPersonViewModel"
    }
}
