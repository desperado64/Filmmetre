package mg.com.filmmetre.ui.imdb.ImdbSearchFragment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.imdb.movies.Search
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.modul.imdb.ImdbLinked
import mg.com.filmmetre.util.functions.StringFormat
import mg.com.filmmetre.util.retrofit.IRImdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class ImdbSearchViewModel : ViewModel() {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun Search(title:String,language:String)
    {
        val posterList = mutableListOf<PosterList>()
        val service : IRImdbService = RetrofitClient().getClient2(ImdbLinked.base_url).create(IRImdbService::class.java)
        val single:Single<Search> = service.getSearchMovie(ImdbLinked.Search(title,language))

        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Search>(){
                    override fun onSuccess(t: Search) {
                        if (t.data!=null)
                        {
                            for (m in t.data!!.movies!!){
                                val d:Double = m.rating?.toDouble() ?: 0.toDouble()
                                val rating:String = Math.round(d).toString()
                                val link:String = m.urlPoster ?: ""
                                val date = StringFormat.convertPointDate(m.releaseDate?:"00000000")
                                posterList.add(PosterList(m.idIMDB,m.title,link,rating,date))
                            }

                            liveData.value = posterList;
                            errMsg.value = false;
                            isLoading.value = false;
                        }
                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                })
        )
    }

    
}