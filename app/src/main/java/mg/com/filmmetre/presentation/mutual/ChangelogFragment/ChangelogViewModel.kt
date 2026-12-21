package mg.com.filmmetre.presentation.mutual.ChangelogFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.R

class ChangelogViewModel : ViewModel() {

    fun getChangelog(context: Context) :String
    {
        val bilgi = "<html><head></head><body>" +
                "<font face='verdana' size='2'>" +
                "<li>" + context.getString(R.string.changelog_0) + "</li>" +
//                "<li>" + context.getString(R.string.changelog_1) + "</li>" +
                "</font>" +
                "</body></html>"

        return bilgi

    }
}