package mg.com.filmmetre.ui.tmdb.Activity.person

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.tmdb.people.Details
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.retrofit.IRTmdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient


class TmdbPersonViewModel : ViewModel() {

    val liveData = MutableLiveData<Details>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun parsePerson(personId:Int,language:String)
    {
        val service: IRTmdbService = RetrofitClient().getClient2(TmdbLinked.base_url).create(IRTmdbService::class.java)
        val single = service.getPersonDetails(TmdbLinked.GetPerson(personId,language))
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
}