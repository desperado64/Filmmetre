package mg.com.filmmetre.ui.tmdb.TmdbSearchFragment

import android.provider.CalendarContract
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.Abstract.IEntity
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.model.tmdb.movies.Search
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.retrofit.IRService
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient
import retrofit2.Retrofit

class TmdbSearchViewModel : ViewModel() {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun Search(title:String,language:String)
    {
        val posterList = mutableListOf<PosterList>()
        val service : IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(IRTmdbService::class.java)
        val single: Single<Search> = service.getSearchMovie(TmdbLinked.GetSearchMovie(title,language))

        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Search>(){
                    override fun onSuccess(t: Search) {
                        if (t.results!=null)
                        {
                            for (m in t.results!!)  {
                                val rating:String = Math.round(m.vote_average).toString()
                                val link:String = TmdbLinked.GetImages(m.poster_path)
                                posterList.add(PosterList(m.id.toString(),m.title,link,rating,m.release_date))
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