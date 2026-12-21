package mg.com.filmmetre.presentation.trakt.Activity

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import com.google.android.material.floatingactionbutton.FloatingActionButton
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.presentation.trakt.Activity.details.TraktDetailsFragment
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge
import mg.com.filmmetre.util.functions.SharedMethods

open class TraktDetailsLeftActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.trakt_details_activity)
        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.content_root))
//        MutualMethods.statusBatColor(this,window)

        // Ads disabled: AdmobClass().newInterstitialAd(this)

        if (savedInstanceState == null) {

            val id = intent.extras?.getString(ConstVariable.ID) ?: "0"

            val fab: FloatingActionButton = findViewById(R.id.fab)
            fab.setOnClickListener { view ->
                val bundle = Bundle()
                bundle.putString(ConstVariable.ID,id)
                bundle.putString(ConstVariable.TYPE,getString(R.string.Trakt))
                val intent = Intent().setClassName(
                    this,
                    "mg.com.filmmetre.presentation.mutual.Activity.RatingActivity"
                )
                intent.putExtras(bundle)
                startActivity(intent)

                // Ads disabled: SharedMethods.showInterstitialAd(this)
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.container, TraktDetailsFragment.newInstance(id))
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
