package mg.com.filmmetre.presentation.tmdb.Activity

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.presentation.tmdb.Activity.person.TmdbPersonFragment
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences

class TmdbPersonActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tmdb_person_activity)
        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.container))

//        MutualMethods.statusBatColor(this,window)

        if (savedInstanceState == null) {

            val personId:Int = intent.extras?.getString(ConstVariable.ID)?.toInt() ?: 0

            supportFragmentManager.beginTransaction()
                .replace(R.id.container, TmdbPersonFragment.newInstance(personId))
                .commitNow()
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

    override fun onStart() {
        super.onStart()
        // mFirebaseAnalytics?.let { FirebaseAnalyticsClass().logEvent(it,"MainActivity","Activity","Start") }
        // Ads disabled: AdmobClass().newInterstitialAd(this)
//        SharedMethods.setLocale(this, SharedPreferences().getAppLanguage(this))
    }

    override fun onResume() {
        super.onResume()
        // Ads disabled: AdmobClass().newInterstitialAd(this)
//        SharedMethods.setLocale(this,SharedPreferences().getAppLanguage(this))
    }

    override fun onStop() {
        super.onStop()
        // mFirebaseAnalytics?.let { FirebaseAnalyticsClass().logEvent(it,"MainActivity","Activity","Stop") }

    }
}
