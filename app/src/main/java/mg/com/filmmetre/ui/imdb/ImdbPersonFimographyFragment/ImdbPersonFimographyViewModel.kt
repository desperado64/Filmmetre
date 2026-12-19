package mg.com.filmmetre.ui.imdb.ImdbPersonFimographyFragment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.disposables.CompositeDisposable
import mg.com.filmmetre.model.imdb.names.Filmography


class ImdbPersonFimographyViewModel : ViewModel() {

    val liveData = MutableLiveData<List<Filmography>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

 //   private val disposable = CompositeDisposable()

    fun parseFilmography(filmography:List<Filmography>)
    {
        if (filmography.isNotEmpty())
        {
            liveData.value = filmography
            errMsg.value = false
            isLoading.value = false

        }else{
            errMsg.value = true
            isLoading.value = true
        }
    }

}