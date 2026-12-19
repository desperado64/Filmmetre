package mg.com.filmmetre.ui.tmdb.TmdbPeopleCreditsFragment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.tmdb.people.MovieCredits
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient


class TmdbPeopleCreditsViewModel : ViewModel() {

    val liveData = MutableLiveData<MovieCredits>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun parseMovieCredits(personId:Int,language:String)
    {
        val service = RetrofitClient().getClient2(TmdbLinked.base_url).create(IRTmdbService::class.java)
        val single = service.getPeopleMovieCredits(TmdbLinked.GetPeopleMovieCredits(personId,language))

        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<MovieCredits>(){
                    override fun onSuccess(t: MovieCredits) {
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