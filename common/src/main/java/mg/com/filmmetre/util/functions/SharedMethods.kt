package mg.com.filmmetre.util.functions

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.view.Window
import androidx.core.content.ContextCompat
import mg.com.filmmetre.common.R
import java.util.*

object SharedMethods {

    fun statusBatColor(context: Context, window: Window){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

            window.statusBarColor = ContextCompat.getColor(context, R.color.primaryColor)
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
