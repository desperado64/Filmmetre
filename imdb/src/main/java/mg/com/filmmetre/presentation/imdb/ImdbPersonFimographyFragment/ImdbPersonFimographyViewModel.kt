package mg.com.filmmetre.presentation.imdb.ImdbPersonFimographyFragment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.domain.model.ImdbFilmographyItem

class ImdbPersonFimographyViewModel : ViewModel() {

    val liveData = MutableLiveData<List<ImdbFilmographyItem>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    fun parseFilmography(filmography: List<ImdbFilmographyItem>) {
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
