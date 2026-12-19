package mg.com.filmmetre.ui.imdb.ImdbDetailsTabFragment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.adapter.SingListAdapter
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.model.imdb.movies.Director
import mg.com.filmmetre.model.imdb.movies.SimilarMovies
import mg.com.filmmetre.model.imdb.movies.Writer
import mg.com.filmmetre.model.main.SingleList
import mg.com.filmmetre.ui.imdb.Activity.ImdbDetailsLeftActivity
import mg.com.filmmetre.ui.imdb.Activity.ImdbDeteilsRightActivity
import mg.com.filmmetre.ui.imdb.Activity.ImdbPersonActivity
import mg.com.filmmetre.ui.tmdb.Activity.TmdbDetailsLeftActivity
import mg.com.filmmetre.ui.tmdb.Activity.TmdbDetailsRightActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods

class ImdbDetailsTabViewModel : ViewModel() {

    fun getDirector( mDataList: RecyclerView, directors: List<Director>,  requireActivity: FragmentActivity) {
        val singleList = mutableListOf<SingleList>()
        for (item in directors)
            singleList.add(SingleList(item.id,item.name))

        mDataList.adapter = SingListAdapter(singleList)
        mDataList.addOnItemTouchListener(RecyclerItemClickListener(requireActivity,mDataList,object : RecyclerItemClickListener.OnItemClickListener{
            override fun onItemClick(view: View?, position: Int) {
                val bundle = Bundle()
                bundle.putString(ConstVariable.ID,singleList[position].id)
                val intent = Intent(requireActivity,ImdbPersonActivity::class.java)
                intent.putExtras(bundle)
                requireActivity.startActivity(intent)

                SharedMethods.showInterstitialAd(requireActivity)
            }

            override fun onLongItemClick(view: View?, position: Int) {

            }

        }))

    }

    fun getWriter(mDataList: RecyclerView,writers: List<Writer>,requireActivity: FragmentActivity) {

        val singleList = mutableListOf<SingleList>()
        for (item in writers)
            singleList.add(SingleList(item.id,item.name))

        mDataList.adapter = SingListAdapter(singleList)
        mDataList.addOnItemTouchListener(RecyclerItemClickListener(requireActivity,mDataList,object : RecyclerItemClickListener.OnItemClickListener{
            override fun onItemClick(view: View?, position: Int) {
                val bundle = Bundle()
                bundle.putString(ConstVariable.ID,singleList[position].id)
                val intent = Intent(requireActivity,ImdbPersonActivity::class.java)
                intent.putExtras(bundle)
                requireActivity.startActivity(intent)

                SharedMethods.showInterstitialAd(requireActivity)
            }

            override fun onLongItemClick(view: View?, position: Int) {

            }

        }))

    }

    fun getSimilarMovies( mDataList: RecyclerView, similarmovies: List<SimilarMovies>, requireActivity: FragmentActivity) {

        val singleList = mutableListOf<SingleList>()
        for (item in similarmovies)
            singleList.add(SingleList(item.id,item.name))

        mDataList.adapter = SingListAdapter(singleList)
        mDataList.addOnItemTouchListener(RecyclerItemClickListener(requireActivity,mDataList,object : RecyclerItemClickListener.OnItemClickListener{
            override fun onItemClick(view: View?, position: Int) {
                val bundle = Bundle()
                bundle.putString(ConstVariable.ID,singleList[position].id)
                var intent: Intent? = null;
                if (requireActivity.javaClass == ImdbDetailsLeftActivity::class.java)
                    intent = Intent(requireActivity, ImdbDeteilsRightActivity::class.java)
                else
                    intent = Intent(requireActivity, ImdbDetailsLeftActivity::class.java)
                intent.putExtras(bundle)
                requireActivity.startActivity(intent)

                SharedMethods.showInterstitialAd(requireActivity)
            }

            override fun onLongItemClick(view: View?, position: Int) {

            }

        }))

    }
}