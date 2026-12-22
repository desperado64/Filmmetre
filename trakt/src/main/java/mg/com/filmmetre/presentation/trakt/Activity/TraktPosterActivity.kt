package mg.com.filmmetre.presentation.trakt.Activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.presentation.trakt.Activity.poster.TraktPosterFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge

class TraktPosterActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.trakt_poster_activity)
        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.container))
        if (savedInstanceState == null) {

            val position = intent.extras?.getInt(ConstVariable.POSITION) ?: 0

            supportActionBar?.title = getString(R.string.Trakt) + " " + getTitle(position)

            supportFragmentManager.beginTransaction()
                .replace(R.id.container, TraktPosterFragment.newInstance(position))
                .commitNow()
        }
    }

    fun getTitle(position: Int): String {
        when (position) {
            0 -> return getString(R.string.TraktTrending)
            1 -> return getString(R.string.TraktBoxOffice)
            2 -> return getString(R.string.TraktAnticipated)
            3 -> return getString(R.string.Popular)
            4 -> return getString(R.string.TraktMostWatched)
            else -> return getString(R.string.Unknown)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }
}
