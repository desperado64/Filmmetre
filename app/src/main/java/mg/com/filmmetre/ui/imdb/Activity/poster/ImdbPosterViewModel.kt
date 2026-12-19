package mg.com.filmmetre.ui.imdb.Activity.poster

import android.app.Application
import androidx.lifecycle.MutableLiveData
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.internal.LinkedTreeMap
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.model.imdb.movies.*
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.modul.imdb.ImdbLinked
import mg.com.filmmetre.ui.base.BaseViewModel
import mg.com.filmmetre.util.functions.StringFormat
import mg.com.filmmetre.util.retrofit.IRImdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class ImdbPosterViewModel(application: Application) : BaseViewModel(application) {

    val liveData = MutableLiveData<MutableList<PosterList>>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun parseBottom(dataList: RecyclerView) {
        val posterList = mutableListOf<PosterList>()
        val service: IRImdbService = RetrofitClient().getClient2(ImdbLinked.base_url).create(
            IRImdbService::class.java
        )
        val single: Single<Bottom> = service.getBottom(ImdbLinked.Bottom())
        disposable.add(single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
            .subscribeWith(object : DisposableSingleObserver<Bottom>(){
                override fun onSuccess(t: Bottom) {
                    val data: TopBottom.Data? = t.data
                    data?.let {
                        it.movies.let {
                            ConvertMPoster(it)?.let { it1 -> posterList.addAll(it1) }

                            liveData.value = posterList;
                            loadAdapter(posterList, dataList)
                        }
                    }
                }

                override fun onError(e: Throwable) {
                    errMsg.value = true;
                    println(e.message)
                }

            }))

    }

    fun paseTop(dataList: RecyclerView) {
        val posterList = mutableListOf<PosterList>()
        val service: IRImdbService = RetrofitClient().getClient2(ImdbLinked.base_url).create(
            IRImdbService::class.java
        )
        val single: Single<Top> = service.getTop(ImdbLinked.Top())
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Top>(){
                    override fun onSuccess(t: Top) {
                        val data: TopBottom.Data? = t.data
                        data?.let {
                            it.movies.let {
                                ConvertMPoster(it)?.let { it1 -> posterList.addAll(it1) }

                                liveData.value = posterList;
                                loadAdapter(posterList, dataList)
                            }
                        }
                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                })
        )
    }

    fun parseComingSoon(dataList: RecyclerView,language:String) {
        val posterList = mutableListOf<PosterList>()
        val service: IRImdbService = RetrofitClient().getClient2(ImdbLinked.base_url).create(
            IRImdbService::class.java
        )
        val single: Single<ComingSoon> = service.getComingSoon(ImdbLinked.ComingSoon(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<ComingSoon>(){
                    override fun onSuccess(t: ComingSoon) {
                        val data: ComingSoon.Data? = t.data;
                        data.let {
                            it?.comingSoon?.get(0)?.movies.let {
                                ConvertMPoster(it)?.let { it1 -> posterList.addAll(it1) }

                                liveData.value = posterList;
                                loadAdapter(posterList, dataList)
                            }
                        }
                    }

                    override fun onError(e: Throwable) {
                        errMsg.value = true;
                        println(e.message)
                    }

                })
        )

    }

    fun parseNowPlaying(dataList: RecyclerView,language:String) {
        val posterList = mutableListOf<PosterList>()
        val service: IRImdbService = RetrofitClient().getClient2(ImdbLinked.base_url).create(
            IRImdbService::class.java
        )
        val single: Single<InTheater> = service.getInTheater(ImdbLinked.InTheaters(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<InTheater>(){
                    override fun onSuccess(t: InTheater) {
                        val data: InTheater.IData? = t.data
                        data.let {
                            val np = data?.inTheaters
                            val otw: LinkedTreeMap<String, Any> =
                                np?.get(1) as LinkedTreeMap<String, Any>
                            val l1 = otw.get("movies") as List<Movie>
                            posterList.addAll(ConvertMPoster1(l1))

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

    fun parseThisWeek(dataList: RecyclerView,language:String) {
        val posterList = mutableListOf<PosterList>()
        val service: IRImdbService = RetrofitClient().getClient2(ImdbLinked.base_url).create(IRImdbService::class.java)
        val single: Single<InTheater> = service.getInTheater(ImdbLinked.InTheaters(language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<InTheater>(){
                    override fun onSuccess(t: InTheater) {
                       val data: InTheater.IData? = t.data
                        data.let {
                            val np = data?.inTheaters
                            val otw: LinkedTreeMap<String, Any> =
                                np?.get(0) as LinkedTreeMap<String, Any>
                            val l1 = otw.get("movies") as List<Movie>
                            posterList.addAll(ConvertMPoster1(l1))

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
        dataList.adapter = PosterListAdapter(posterList)

        errMsg.value = false;
        isLoading.value = false;


    }

    private fun ConvertMPoster(list: List<Movie>?): List<PosterList>? {
        val mps: MutableList<PosterList> = ArrayList()
        if (list != null) {
            for (m in list) {
                val longText = m.title
                val shortText = m.releaseDate?.let { StringFormat.convertPointDate(it) }
                val link = m.urlPoster
                val id = m.idIMDB
                val rating = m.rating

                mps.add(PosterList(id,longText,link,rating,shortText))
            }
        }
        return mps
    }

    private fun ConvertMPoster1(list: List<Movie>): List<PosterList> {
        val mps: MutableList<PosterList> = ArrayList()
        for (i in list.indices) {

            val obj: Any = list[i]
            val t: LinkedTreeMap<Any, Any> = obj as LinkedTreeMap<Any, Any>
            val longText = t["title"].toString()
            val shortText = (StringFormat.convertPointDate(t["releaseDate"].toString()))
            val link = t["urlPoster"].toString()
            val id = t["idIMDB"].toString()
            val str = if (t.containsKey("rating")) t["rating"].toString() else "0"
            val rating = str

            mps.add(PosterList(id,longText,link,rating,shortText))
        }
        return mps
    }

    
}