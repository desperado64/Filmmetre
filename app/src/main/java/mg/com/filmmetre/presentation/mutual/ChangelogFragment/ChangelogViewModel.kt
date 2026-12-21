package mg.com.filmmetre.presentation.mutual.ChangelogFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.model.CollapseText

class ChangelogViewModel : ViewModel() {

    fun getList(context: Context): List<CollapseText> {
        return listOf(
            CollapseText(
                "v1.0.3",
                context.getString(R.string.changelog_0)
            )
        )
    }
}
