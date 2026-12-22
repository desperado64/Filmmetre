package mg.com.filmmetre.util.functions

import android.os.Build
import android.text.Html
import android.text.Spanned
import android.util.Log
import androidx.core.text.HtmlCompat

object StringFormat {

    fun formatRating(value: Double?, fallback: String = "", maxDecimals: Int = 2): String {
        if (value == null || value.isNaN() || value.isInfinite()) return fallback
        return String.format(java.util.Locale.US, "%.${maxDecimals}f", value)
            .trimEnd('0')
            .trimEnd('.')
    }

    fun convertPointDate(date:String):String
    {
        Log.e("Tarih",date)
        val y = if(date.length>=4)  date.substring(0, 4) else "0000";
        val m = if(date.length>=6)  date.substring(4, 6); else "00"
        val d = if(date.length==8)  date.substring(6, date.length) else "00"

        return d + "." + m + "." + y;
    }

    fun htmlStringToSpanned(htmlString:String) : Spanned
    {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) Html.fromHtml(htmlString,
            Html.FROM_HTML_MODE_LEGACY) else Html.fromHtml(htmlString)
    }
}