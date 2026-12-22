package mg.com.filmmetre.presentation.mutual.LicenceFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.model.CollapseText

class LicenceViewModel : ViewModel() {

    fun getList(context: Context): List<CollapseText> {
        return listOf(
            CollapseText(
                context.getString(R.string.licence_title_icons8),
                context.getString(R.string.licence_1) + "\nhttps://icons8.com"
            ),
            CollapseText(
                context.getString(R.string.licence_title_trakt),
                context.getString(R.string.licence_2) +
                        "\n" + context.getString(R.string.trakt_attribution) +
                        "\nhttps://trakt.tv"
            ),
            CollapseText(
                context.getString(R.string.licence_title_tmdb),
                context.getString(R.string.licence_3) + "\nhttps://www.themoviedb.org/documentation/api"
            ),
            CollapseText(
                context.getString(R.string.licence_title_retrofit),
                context.getString(R.string.licence_4) + "\nhttps://square.github.io/retrofit"
            ),
            CollapseText(
                context.getString(R.string.licence_title_glide),
                context.getString(R.string.licence_5) + "\nhttps://github.com/bumptech/glide"
            )
        )
    }
}
