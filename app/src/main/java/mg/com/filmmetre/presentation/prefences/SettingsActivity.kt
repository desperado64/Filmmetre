package mg.com.filmmetre.presentation.prefences

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
//import androidx.preference.PreferenceFragmentCompat
import mg.com.filmmetre.R
import mg.com.filmmetre.util.functions.EdgeToEdge
//import mg.com.filmmetre.util.functions.SharedMethods
//import mg.com.filmmetre.util.functions.SharedPreferences

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout)
        mg.com.filmmetre.util.functions.SharedPreferences().migrateLegacy(this)
        setSupportActionBar(findViewById(R.id.toolbar))
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.mainfragment))
//        SharedMethods.setLocale(this, SharedPreferences().getAppLanguage(this))

        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.mainfragment, SettingsFragment())
                .commit()
        }
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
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