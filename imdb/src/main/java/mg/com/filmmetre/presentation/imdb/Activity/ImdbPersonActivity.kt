package mg.com.filmmetre.presentation.imdb.Activity

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import mg.com.filmmetre.imdb.R
import mg.com.filmmetre.presentation.imdb.Activity.person.ImdbPersonFragment
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge

class ImdbPersonActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.imdb_person_activity)
        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.container))
//        MutualMethods.statusBatColor(this,window)

        if (savedInstanceState == null) {

            val personId: String = intent.extras?.getString(ConstVariable.ID) ?: "0"

            supportFragmentManager.beginTransaction()
                .replace(R.id.container, ImdbPersonFragment.newInstance(personId))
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
