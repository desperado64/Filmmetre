package mg.com.filmmetre.ui.imdb.Activity.person

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableSingleObserver
import io.reactivex.schedulers.Schedulers
import mg.com.filmmetre.model.imdb.names.Person
import mg.com.filmmetre.modul.imdb.ImdbLinked
import mg.com.filmmetre.util.retrofit.IRImdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient

class ImdbPersonViewModel : ViewModel() {

    val liveData = MutableLiveData<Person>()
    val errMsg = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()

    private val disposable = CompositeDisposable()

    fun parsePerson(personId:String,language:String)
    {
        val service = RetrofitClient().getClient2(ImdbLinked.base_url).create(IRImdbService::class.java)
        val single = service.getPerson(ImdbLinked.Person(personId,language))
        disposable.add(
            single.subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread())
                .subscribeWith(object : DisposableSingleObserver<Person>()
                {
                    override fun onSuccess(t: Person) {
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