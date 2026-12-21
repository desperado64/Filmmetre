package mg.com.filmmetre.presentation.trakt.TraktDetailsTabFragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.adapter.SingListAdapter
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.domain.model.TraktPersonRef
import mg.com.filmmetre.model.main.SingleList
import mg.com.filmmetre.presentation.trakt.Activity.TraktDetailsLeftActivity
import mg.com.filmmetre.presentation.trakt.Activity.TraktDetailsRightActivity
import mg.com.filmmetre.presentation.trakt.Activity.TraktPersonActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods

class TraktDetailsTabViewModel : ViewModel() {

    fun getDirector(
        mDataList: RecyclerView,
        directors: List<TraktPersonRef>,
        requireActivity: FragmentActivity
    ) {
        val singleList = mutableListOf<SingleList>()
        for (item in directors) {
            singleList.add(SingleList(item.id, item.name))
        }

        mDataList.adapter = SingListAdapter(singleList)
        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                requireActivity,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View?, position: Int) {
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, singleList[position].id)
                        val intent = Intent(requireActivity, TraktPersonActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity.startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity)
                    }

                    override fun onLongItemClick(view: View?, position: Int) {
                    }
                })
        )
    }

    fun getWriter(
        mDataList: RecyclerView,
        writers: List<TraktPersonRef>,
        requireActivity: FragmentActivity
    ) {
        val singleList = mutableListOf<SingleList>()
        for (item in writers) {
            singleList.add(SingleList(item.id, item.name))
        }

        mDataList.adapter = SingListAdapter(singleList)
        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                requireActivity,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View?, position: Int) {
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, singleList[position].id)
                        val intent = Intent(requireActivity, TraktPersonActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity.startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity)
                    }

                    override fun onLongItemClick(view: View?, position: Int) {
                    }
                })
        )
    }

    fun getSimilarMovies(
        mDataList: RecyclerView,
        similarmovies: List<TraktPersonRef>,
        requireActivity: FragmentActivity
    ) {
        val singleList = mutableListOf<SingleList>()
        for (item in similarmovies) {
            singleList.add(SingleList(item.id, item.name))
        }

        mDataList.adapter = SingListAdapter(singleList)
        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                requireActivity,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View?, position: Int) {
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, singleList[position].id)
                        val intent = if (requireActivity.javaClass == TraktDetailsLeftActivity::class.java) {
                            Intent(requireActivity, TraktDetailsRightActivity::class.java)
                        } else {
                            Intent(requireActivity, TraktDetailsLeftActivity::class.java)
                        }
                        intent.putExtras(bundle)
                        requireActivity.startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity)
                    }

                    override fun onLongItemClick(view: View?, position: Int) {
                    }
                })
        )
    }
}
