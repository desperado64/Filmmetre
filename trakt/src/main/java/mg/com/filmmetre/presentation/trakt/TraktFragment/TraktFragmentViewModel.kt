package mg.com.filmmetre.presentation.trakt.TraktFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.model.main.TextList

class TraktFragmentViewModel : ViewModel() {

    fun createList(context: Context): MutableList<TextList> {
        val list: MutableList<TextList> = mutableListOf()
        list.add(TextList("TR", context.getString(R.string.TraktTrending)))
        list.add(TextList("BO", context.getString(R.string.TraktBoxOffice)))
        list.add(TextList("AN", context.getString(R.string.TraktAnticipated)))
        list.add(TextList("PO", context.getString(R.string.Popular)))
        list.add(TextList("MW", context.getString(R.string.TraktMostWatched)))
        return list
    }
}
