package mg.com.filmmetre.presentation.imdb.Activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import mg.com.filmmetre.imdb.R
import mg.com.filmmetre.presentation.imdb.Activity.poster.ImdbPosterFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge

class ImdbPosterActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.imdb_poster_activity)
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
                .replace(R.id.container, ImdbPosterFragment.newInstance(position))
                .commitNow()
        }
    }

    fun getTitle(position: Int): String {
        when (position) {
            0 -> return getString(R.string.ImdbTrending)
            1 -> return getString(R.string.ImdbBoxOffice)
            2 -> return getString(R.string.ImdbAnticipated)
            3 -> return getString(R.string.Popular)
            4 -> return getString(R.string.ImdbMostWatched)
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
