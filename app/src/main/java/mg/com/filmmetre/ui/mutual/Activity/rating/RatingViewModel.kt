package mg.com.filmmetre.ui.mutual.Activity.rating

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.main.RatingResults
import mg.com.filmmetre.model.tmdb.find.Find
import mg.com.filmmetre.modul.imdb.ImdbLinked
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.retrofit.IRImdbService
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class RatingViewModel : ViewModel() {

    val liveData = MutableLiveData<RatingResults>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()
    private val ratingResult = RatingResults()

    fun parseTmdbDetails(movieId: Int,language:String)
    {

        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(
            IRTmdbService::class.java)
        val single: Single<mg.com.filmmetre.model.tmdb.movies.Details> = service.getDetails(TmdbLinked.GetDetails(movieId,language))

        disposable.add(

            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<mg.com.filmmetre.model.tmdb.movies.Details>()
                {
                    override fun onSuccess(t: mg.com.filmmetre.model.tmdb.movies.Details) {

                        ratingResult.tmdbDetails = t;
                        liveData.value = ratingResult;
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

    fun parseImdbDetails(id: String,language:String)
    {
        val service = RetrofitClient().getClient2(ImdbLinked.base_url).create(IRImdbService::class.java)
        val single = service.getDetails(ImdbLinked.Movie(id,language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object :
                    DisposableSingleObserver<mg.com.filmmetre.model.imdb.movies.Details>() {
                    override fun onSuccess(t: mg.com.filmmetre.model.imdb.movies.Details) {
                        t.data?.let {
                            it.movies?.let {
                                ratingResult.imdbDetails = t;
                                liveData.value = ratingResult;
                                errMsg.value = false;
                                isLoading.value = false;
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

    fun parseTmdbFindDetails(externalId: String,language: String)
    {
        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(
            IRTmdbService::class.java)
        val single: Single<Find> = service.getFind(TmdbLinked.Find(externalId,language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<mg.com.filmmetre.model.tmdb.find.Find>(){
                    override fun onSuccess(t: Find) {
                        ratingResult.tmdbFind = t
                        liveData.value = ratingResult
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
}