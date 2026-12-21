package mg.com.filmmetre.presentation.imdb.ImdbFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.imdb.R
import mg.com.filmmetre.model.main.TextList

class ImdbFragmentViewModel : ViewModel() {
    // TODO: Implement the ViewModel

    fun createList(context:Context):MutableList<TextList>
    {
        val list: MutableList<TextList> = mutableListOf()
        list.add(TextList("TW",context.getString(R.string.ThisWeek)))
        list.add(TextList("NP",context.getString(R.string.NowPlaying)))
        list.add(TextList("CS",context.getString(R.string.ComingSoon)))
        list.add(TextList("T",context.getString(R.string.Top)))
        list.add(TextList("B",context.getString(R.string.Bottom)))

        return list;
    }
}
