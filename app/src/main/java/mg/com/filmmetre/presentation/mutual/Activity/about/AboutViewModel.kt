package mg.com.filmmetre.presentation.mutual.Activity.about

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.R
import mg.com.filmmetre.model.main.SingleList

class AboutViewModel : ViewModel() {

    fun getAboutList(context: Context) : MutableList<SingleList>{
        val singleList: MutableList<SingleList> = mutableListOf()
        singleList.add(SingleList("1",context.getString(R.string.action_about)))
        singleList.add(SingleList("2",context.getString(R.string.licence_information)))
        singleList.add(SingleList("3",context.getString(R.string.changelog)))
        singleList.add(SingleList("4",context.getString(R.string.privacy_policy)))

        return singleList
    }
}