package mg.com.filmmetre.presentation.mutual.Activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import mg.com.filmmetre.R
import mg.com.filmmetre.presentation.mutual.Activity.about.AboutFragment
import mg.com.filmmetre.util.functions.EdgeToEdge
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods

class AboutActivity : AppCompatActivity() {

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout)
        setSupportActionBar(findViewById(R.id.toolbar))
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.mainfragment))

//        SharedMethods.setLocale(this, SharedPreferences().getAppLanguage(this))

        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)

        if (savedInstanceState == null) {
            SpecialFragmentMethods.replaceFragment(supportFragmentManager,R.id.mainfragment,AboutFragment.newInstance())
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId)
        {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                return true;
            }
        }

        return super.onOptionsItemSelected(item)
    }
}