package mg.com.filmmetre.presentation.mutual.AppInfoFragment

import android.content.Context
import android.graphics.Typeface
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.RelativeSizeSpan
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import android.text.style.URLSpan
import androidx.lifecycle.ViewModel
import mg.com.filmmetre.BuildConfig
import mg.com.filmmetre.R

class AppInfoViewModel : ViewModel() {

    fun getAboutData(context: Context): CharSequence {
        val appVersion = BuildConfig.VERSION_NAME
        val builder = SpannableStringBuilder()

        append(builder, "FilmMetre v$appVersion", 1.25f, true)
        builder.append("\n\n")
        append(builder, "Developer Muzaffer GÖK (2015 - 2026)", 1.0f, false)
        builder.append("\n\n")
        append(builder, "muzaffergok064@yahoo.com", 0.85f, false)
        builder.append("\n\n\n")
        append(builder, context.getString(R.string.about_support_text), 1.0f, false)
        builder.append("\n\n")

        val linkStart = builder.length
        val linkText = context.getString(R.string.about_support_link)
        builder.append(linkText)
        val linkEnd = builder.length
        builder.setSpan(
            URLSpan(context.getString(R.string.about_support_url)),
            linkStart,
            linkEnd,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        builder.setSpan(
            UnderlineSpan(),
            linkStart,
            linkEnd,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        return builder
    }

    private fun append(
        builder: SpannableStringBuilder,
        value: String,
        sizeScale: Float,
        bold: Boolean
    ) {
        val start = builder.length
        builder.append(value)
        val end = builder.length
        builder.setSpan(
            RelativeSizeSpan(sizeScale),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        if (bold) {
            builder.setSpan(
                StyleSpan(Typeface.BOLD),
                start,
                end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
    }
}
