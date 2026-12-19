package mg.com.filmmetre.ui.tmdb.TmdbMovieCreditsFragment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.tmdb.movies.Credits
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class TmdbMovieCreditsViewModel : ViewModel() {

    val liveData = MutableLiveData<Credits>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun parseCredits(movieId:Int,language:String)
    {
        val service = RetrofitClient().getClient2(TmdbLinked.base_url).create(IRTmdbService::class.java)
        val single = service.getMovieCredits(TmdbLinked.GetCredits(movieId,language))

        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Credits>(){
                    override fun onSuccess(t: Credits) {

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