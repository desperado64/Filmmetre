package mg.com.filmmetre.presentation.trakt.Activity.details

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
import mg.com.filmmetre.domain.model.TraktCastMember
import mg.com.filmmetre.domain.model.TraktMovieDetails
import mg.com.filmmetre.trakt.di.TraktServiceLocator
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.base.BaseViewModel
import mg.com.filmmetre.presentation.trakt.Activity.TraktPersonActivity
import mg.com.filmmetre.util.functions.ConstVariable

class TraktDetailsViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<TraktMovieDetails>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val getMovieDetailsUseCase = TraktServiceLocator.getMovieDetailsUseCase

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
                    Log.e(TAG, "Trakt movie details could not be loaded", error)
                    errMsg.value = true
                }
            isLoading.value = false
        }
    }

    fun setCast(
        actors: List<TraktCastMember>?,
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
                        val intent = Intent(requireActivity, TraktPersonActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity.startActivity(intent)
                    }

                    override fun onLongItemClick(view: View?, position: Int) {
                    }
                })
        )
    }

    private companion object {
        const val TAG = "TraktDetailsViewModel"
    }
}
