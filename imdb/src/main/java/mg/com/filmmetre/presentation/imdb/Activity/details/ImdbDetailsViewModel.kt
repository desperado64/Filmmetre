package mg.com.filmmetre.presentation.imdb.Activity.details

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.domain.model.ImdbCastMember
import mg.com.filmmetre.domain.model.ImdbMovieDetails
import mg.com.filmmetre.imdb.di.ImdbServiceLocator
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.base.BaseViewModel
import mg.com.filmmetre.presentation.imdb.Activity.ImdbPersonActivity
import mg.com.filmmetre.util.functions.ConstVariable

class ImdbDetailsViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<ImdbMovieDetails>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getMovieDetailsUseCase = ImdbServiceLocator.getMovieDetailsUseCase

    fun parseDetails(id: String, language: String, forceRefresh: Boolean = false) {
        errMsg.value = false
        isLoading.value = true

        viewModelScope.launch {
            getMovieDetailsUseCase(id, language, forceRefresh)
                .onSuccess { details ->
                    liveData.value = details
                    errMsg.value = false
                }
                .onFailure { error ->
                    Log.e(TAG, "IMDb movie details could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    fun setCast(
        actors: List<ImdbCastMember>?,
        mDatalist: RecyclerView,
        context: Context?,
        requireActivity: FragmentActivity
    ) {
        val posterList = mutableListOf<PosterList>()

        actors?.forEach { item ->
            posterList.add(
                PosterList(
                    item.id,
                    item.name,
                    item.photoUrl,
                    "*",
                    item.character
                )
            )
        }

        mDatalist.adapter = PosterListAdapter(posterList)
        mDatalist.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDatalist,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View?, position: Int) {
                        val item = posterList.getOrNull(position) ?: return
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, item.id)
                        val intent = Intent(requireActivity, ImdbPersonActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity.startActivity(intent)
                    }

                    override fun onLongItemClick(view: View?, position: Int) {
                    }
                })
        )
    }

    private companion object {
        const val TAG = "ImdbDetailsViewModel"
    }
}
