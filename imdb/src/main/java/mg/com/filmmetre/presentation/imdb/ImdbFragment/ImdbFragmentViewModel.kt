package mg.com.filmmetre.presentation.imdb.ImdbFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.imdb.R
import mg.com.filmmetre.model.main.TextList

class ImdbFragmentViewModel : ViewModel() {

    fun createList(context: Context): MutableList<TextList> {
        val list: MutableList<TextList> = mutableListOf()
        list.add(TextList("TR", context.getString(R.string.ImdbTrending)))
        list.add(TextList("BO", context.getString(R.string.ImdbBoxOffice)))
        list.add(TextList("AN", context.getString(R.string.ImdbAnticipated)))
        list.add(TextList("PO", context.getString(R.string.Popular)))
        list.add(TextList("MW", context.getString(R.string.ImdbMostWatched)))
        return list
    }
}
