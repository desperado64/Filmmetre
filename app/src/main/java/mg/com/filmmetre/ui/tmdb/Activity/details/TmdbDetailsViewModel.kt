package mg.com.filmmetre.ui.tmdb.Activity.details

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.tmdb.movies.Details
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class TmdbDetailsViewModel : ViewModel() {

    val liveData = MutableLiveData<Details>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun parseDetails(movieId:Int,language:String)
    {

        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(IRTmdbService::class.java)
        val single:Single<Details> = service.getDetails(TmdbLinked.GetDetails(movieId,language))

        disposable.add(

            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Details>()
                {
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



}