package mg.com.filmmetre.presentation.trakt.TraktPersonFilmographyFragment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.domain.model.TraktFilmographyItem

class TraktPersonFilmographyViewModel : ViewModel() {

    val liveData = MutableLiveData<List<TraktFilmographyItem>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    fun parseFilmography(filmography: List<TraktFilmographyItem>) {
        if (filmography.isNotEmpty()) {
            liveData.value = filmography
            errMsg.value = false
            isLoading.value = false
        } else {
            errMsg.value = true
            isLoading.value = false
        }
    }
}
