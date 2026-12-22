package mg.com.filmmetre.presentation.mutual.ChangelogFragment

import android.content.Context
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.model.CollapseText

class ChangelogViewModel : ViewModel() {

    fun getList(context: Context): List<CollapseText> {
        val notReleased = context.getString(R.string.changelog_not_released)
        return listOf(
            CollapseText(
                "v1.1.0 (19) — 22.12.2026",
                context.getString(R.string.changelog_110)
            ),
            CollapseText(
                "v1.0.2 (17) — 19.03.2021",
                context.getString(R.string.changelog_102)
            ),
            CollapseText(
                "v1.0.1 (16) — 01.03.2021",
                context.getString(R.string.changelog_101)
            ),
            CollapseText(
                "v1.0.0 (15) — 25.02.2021",
                context.getString(R.string.changelog_100_15)
            ),
            CollapseText(
                "v1.0.0 (14) — $notReleased",
                context.getString(R.string.changelog_100_14)
            ),
            CollapseText(
                "0.6.1 Beta (13) — 01.12.2017",
                context.getString(R.string.changelog_061)
            ),
            CollapseText(
                "0.6 Beta (12) — 30.07.2017",
                context.getString(R.string.changelog_060)
            ),
            CollapseText(
                "0.5.2 Beta (11) — 19.11.2016",
                context.getString(R.string.changelog_052)
            ),
            CollapseText(
                "0.5.1 Beta (10) — 11.08.2016",
                context.getString(R.string.changelog_051)
            ),
            CollapseText(
                context.getString(R.string.changelog_before_050_title),
                context.getString(R.string.changelog_050_and_earlier)
            )
        )
    }
}
