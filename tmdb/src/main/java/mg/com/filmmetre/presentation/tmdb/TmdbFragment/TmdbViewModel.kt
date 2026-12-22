package mg.com.filmmetre.presentation.tmdb.TmdbFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.model.main.TextList

class TmdbViewModel : ViewModel() {
    // TODO: Implement the ViewModel

    fun createList(context: Context):MutableList<TextList>
    {
        val list: MutableList<TextList> = mutableListOf()
        list.add(TextList("NW",context.getString(R.string.NowPlaying)))
        list.add(TextList("UC",context.getString(R.string.UpComing)))
        list.add(TextList("P",context.getString(R.string.Popular)))
        list.add(TextList("TR",context.getString(R.string.TopRating)))
       // list.add(TextList("L",context.getString(R.string.Latest)))

        return list;
    }


}
