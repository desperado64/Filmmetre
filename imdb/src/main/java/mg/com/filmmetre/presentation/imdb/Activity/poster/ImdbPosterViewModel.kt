package mg.com.filmmetre.presentation.imdb.Activity.poster

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mg.com.filmmetre.imdb.di.ImdbServiceLocator
import mg.com.filmmetre.domain.model.ImdbMovieSummary
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.base.BaseViewModel
import mg.com.filmmetre.util.functions.StringFormat

class ImdbPosterViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getInTheatersUseCase = ImdbServiceLocator.getInTheatersUseCase
    private val getComingSoonUseCase = ImdbServiceLocator.getComingSoonUseCase

    fun loadPosters(position: Int, language: String) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            val result = when (position) {
                0, 1 -> getInTheatersUseCase(language)
                2 -> getComingSoonUseCase(language)
                else -> {
                    errMsg.value = true
                    isLoading.value = false
                    return@launch
                }
            }

            result.onSuccess { movies ->
                if (movies.isEmpty()) {
                    errMsg.value = true
                } else {
                    liveData.value = movies.map { it.toPosterList() }.toMutableList()
                    errMsg.value = false
                }
            }.onFailure { error ->
                Log.e(TAG, "IMDb list could not be loaded", error)
                errMsg.value = true
            }
            isLoading.value = false
        }
    }

    private fun ImdbMovieSummary.toPosterList(): PosterList = PosterList(
        id = id,
        longText = title,
        link = posterUrl,
        rating = formattedRating,
        shortText = releaseDate
            ?.takeIf { it.isNotBlank() }
            ?.let { StringFormat.convertPointDate(it) }
            ?: ""
    )

    private companion object {
        const val TAG = "ImdbPosterViewModel"
    }
}
