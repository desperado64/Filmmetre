package mg.com.filmmetre.presentation.mutual.LicenceFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.R


class LicenceViewModel : ViewModel(){

    fun getLicence(context: Context) : String
    {
        val bilgi = "<html><head></head><body>" +
                "<font face='verdana' size='2'>" +
                "<ul>" +
                "<li>" + context.getString(R.string.licence_1) + "<br/>http://icons8.com" + "</li>" +
                "<li>" + context.getString(R.string.licence_2) + "</li>" +
                "<li>" + context.getString(R.string.licence_3) + "<br/> https://www.themoviedb.org/documentation/api" +"</li>" +
                "<li>" + context.getString(R.string.licence_4) + "<br/> https://square.github.io/retrofit" + "</li>" +
                "<li>" + context.getString(R.string.licence_5) + "<br/> https://github.com/bumptech/glide" + "</li>" +
                "<li>" + context.getString(R.string.licence_6) + "<br/> https://github.com/ReactiveX/RxJava" + "</li>" +
                "<li>" + context.getString(R.string.licence_7) + "<br/> https://github.com/ReactiveX/RxAndroid" + "</li>" +
                "</ul>" +
                "</font>" +
                "</body></html>"

        return bilgi
    }
}