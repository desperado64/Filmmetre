package mg.com.filmmetre.presentation.tmdb.Activity

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.presentation.tmdb.Activity.poster.TmdbPosterFragment
import mg.com.filmmetre.util.functions.ConstVariable

class TmdbPosterActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tmdb_poster_activity)

        if (savedInstanceState == null) {

            supportActionBar?.setHomeButtonEnabled(true)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)

            val position = intent.extras?.getInt(ConstVariable.POSITION) ?: 0

            supportActionBar?.title = "Tmdb " + getTitle(position)

            supportFragmentManager.beginTransaction()
                .replace(R.id.container, TmdbPosterFragment.newInstance(position))
                .commitNow()
        }
    }

    fun getTitle(position:Int) : String
    {
        when (position) {
            0 -> return getString(R.string.NowPlaying)
            1 -> return getString(R.string.UpComing)
            2 -> return getString(R.string.Popular)
            3 -> return getString(R.string.TopRating)
            else -> return getString(R.string.Unknown)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId)
        {
            android.R.id.home ->
            {
                onBackPressed()
                return true;
            }
        }

        return super.onOptionsItemSelected(item)
    }
}
