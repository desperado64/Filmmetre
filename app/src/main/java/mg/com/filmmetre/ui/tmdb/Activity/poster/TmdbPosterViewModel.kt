package mg.com.filmmetre.ui.tmdb.Activity.poster

import android.app.Application
import android.widget.Toast
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.model.tmdb.movies.NowPlaying
import mg.com.filmmetre.model.tmdb.movies.Popular
import mg.com.filmmetre.model.tmdb.movies.TopRated
import mg.com.filmmetre.model.tmdb.movies.UpComing
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.ui.base.BaseViewModel
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TmdbPosterViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun _TopRating(dataList:RecyclerView,language:String) {

        val posterList = mutableListOf<PosterList>()
        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(
            IRTmdbService::class.java)
        val single:Single<TopRated> = service.getTopRating(TmdbLinked.TopRating(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<TopRated>(){
                    override fun onSuccess(t: TopRated) {
                        if (t.results!=null)
                      {
                        for (m in t.results!!)                        {
                            val rating:String = Math.round(m.vote_average).toString()
                            val link:String = TmdbLinked.GetImages(m.poster_path)
                            posterList.add(PosterList(m.id.toString(),m.title,link,rating,m.release_date))
                        }

                          liveData.value = posterList;
                          loadAdapter(posterList, dataList)
                      }
                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                })
        )
    }

    public fun loadAdapter( posterList: MutableList<PosterList>, dataList: RecyclerView)
    {
        val adapter: PosterListAdapter = PosterListAdapter(posterList)
        dataList.adapter = adapter

        errMsg.value = false;
        isLoading.value = false;

    }

    fun _Popular(dataList:RecyclerView,language: String) {
        val posterList = mutableListOf<PosterList>()
        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(
            IRTmdbService::class.java)
        val single = service.getPopular(TmdbLinked.Popular(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Popular>(){
                    override fun onSuccess(t: Popular) {
                     if (t.results!=null)
                    {
                        for (m in t.results!!)                        {
                            val rating:String = Math.round(m.vote_average).toString()
                            val link:String = TmdbLinked.GetImages(m.poster_path)
                            posterList.add(PosterList(m.id.toString(),m.title,link,rating,m.release_date))
                        }

                        liveData.value = posterList;
                        loadAdapter(posterList, dataList)
                    }
                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                }))

    }

    fun _UpComing(dataList:RecyclerView,language:String) {
        val posterList = mutableListOf<PosterList>()
        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(IRTmdbService::class.java)
        val single = service.getUpComing(TmdbLinked.UpComing(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<UpComing>(){
                    override fun onSuccess(t: UpComing) {
                        if (t.results!=null)
                    {
                        for (m in t.results!!)                        {
                            val rating:String = Math.round(m.vote_average).toString()
                            val link:String = TmdbLinked.GetImages(m.poster_path)
                            posterList.add(PosterList(m.id.toString(),m.title,link,rating,m.release_date))
                        }

                        liveData.value = posterList;
                        loadAdapter(posterList, dataList)
                    }
                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                })
        )
    }

    fun _NowPlaying(dataList:RecyclerView,language:String) {
        val posterList = mutableListOf<PosterList>()
        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(
            IRTmdbService::class.java)
        val single = service.getNowPlaying(TmdbLinked.NowPlaying(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<NowPlaying>(){
                    override fun onSuccess(t: NowPlaying) {
                        if (t.results!=null)
                    {
                        for (m in t.results!!)                        {
                            val rating:String = Math.round(m.vote_average).toString()
                            val link:String = TmdbLinked.GetImages(m.poster_path)
                            posterList.add(PosterList(m.id.toString(),m.title,link,rating,m.release_date))
                        }

                        liveData.value = posterList;
                        loadAdapter(posterList, dataList)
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