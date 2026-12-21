package mg.com.filmmetre.presentation.mutual.Activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import mg.com.filmmetre.R
import mg.com.filmmetre.presentation.mutual.Activity.rating.RatingFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.EdgeToEdge
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods


class RatingActivity : AppCompatActivity() {


    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.rating_activity)
        setSupportActionBar(findViewById(R.id.toolbar))
        EdgeToEdge.setupWindow(this)
        EdgeToEdge.applyTopInset(findViewById(R.id.appbar))
        EdgeToEdge.applyContentInsets(findViewById(R.id.container))
//        MutualMethods.statusBatColor(this,window)

//        SharedMethods.setLocale(this, SharedPreferences().getAppLanguage(this))

        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)



        val id:String = intent.extras?.getString(ConstVariable.ID) ?: "0"
        val type:String = intent.extras?.getString(ConstVariable.TYPE) ?: ""

        if (savedInstanceState == null) {

            if (!type.equals(""))
            {
                SpecialFragmentMethods.replaceFragment(
                    supportFragmentManager, R.id.container, RatingFragment.newInstance(
                        id,
                        type
                    )
                )
            }

        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId)
        {
            android.R.id.home -> {
                onBackPressed()
                return true;
            }
        }

        return super.onOptionsItemSelected(item)
    }
}