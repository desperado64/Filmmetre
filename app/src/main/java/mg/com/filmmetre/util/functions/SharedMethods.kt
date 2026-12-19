package mg.com.filmmetre.util.functions

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.util.Log
import android.view.Window
import androidx.core.content.ContextCompat
import com.google.android.gms.ads.interstitial.InterstitialAd
import mg.com.filmmetre.R
import java.util.*

object SharedMethods {

    var mInterstitialAd: InterstitialAd? = null

    fun statusBatColor(context: Context, window: Window){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

            window.statusBarColor = ContextCompat.getColor(context, R.color.primaryColor)
        }
    }


    fun showInterstitialAd(activity: Activity)
    {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(activity)
        } else {
            Log.d("TAG", "The interstitial ad wasn't ready yet.")
        }
    }

    fun setLocale(activity: Activity, languageCode: String?) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        val resources: Resources = activity.resources
        val config: Configuration = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }
    
}