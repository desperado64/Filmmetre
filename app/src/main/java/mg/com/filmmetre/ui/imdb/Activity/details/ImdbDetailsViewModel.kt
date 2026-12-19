package mg.com.filmmetre.ui.imdb.Activity.details

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.MutableLiveData
import androidx.recyclerview.widget.RecyclerView
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
//import kotlinx.android.synthetic.main.lst_recyclerview.*
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.model.imdb.movies.Actor
import mg.com.filmmetre.model.imdb.movies.Details
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.modul.imdb.ImdbLinked
import mg.com.filmmetre.ui.base.BaseViewModel
import mg.com.filmmetre.ui.imdb.Activity.ImdbPersonActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.retrofit.IRImdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class ImdbDetailsViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<Details>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()


    fun parseDetails(id:String,language:String)
    {
        val service = RetrofitClient().getClient2(ImdbLinked.base_url).create(IRImdbService::class.java)
        val single = service.getDetails(ImdbLinked.Movie(id,language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Details>(){
                    override fun onSuccess(t: Details) {
                        liveData.value = t;
                        errMsg.value = false;
                        isLoading.value = false;

                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                })
        )


    }

    fun setCast(actors: List<Actor>?,mDatalist: RecyclerView, context: Context?, requireActivity: FragmentActivity )
    {
        val posterList = mutableListOf<PosterList>()

        if (actors != null) {
            for (item in actors) {
                posterList.add(PosterList(item.actorId,item.actorName,item.urlPhoto,"*",item.character))
            }
        }

        val adapter = PosterListAdapter(posterList)
        mDatalist.adapter = adapter
        mDatalist.addOnItemTouchListener(RecyclerItemClickListener(context,mDatalist,object : RecyclerItemClickListener.OnItemClickListener{
            override fun onItemClick(view: View?, position: Int) {
                val bundle = Bundle()
                bundle.putString(ConstVariable.ID,posterList[position].id)
                val intent = Intent(requireActivity, ImdbPersonActivity::class.java)
                intent.putExtras(bundle)
                requireActivity.startActivity(intent)
            }

            override fun onLongItemClick(view: View?, position: Int) {

            }

        }))

    }


}