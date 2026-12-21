package mg.com.filmmetre.util.functions

import android.content.Context
import androidx.preference.PreferenceManager
import mg.com.filmmetre.common.R

class SharedPreferences {

    fun migrateLegacy(context: Context) {
        val prefs = PreferenceManager.getDefaultSharedPreferences(context)
        val editor = prefs.edit()

        if (!prefs.contains(ConstVariable.PREF_TRAKT_LANGUAGE) &&
            prefs.contains(LEGACY_PREF_TRAKT_LANGUAGE)
        ) {
            editor.putString(
                ConstVariable.PREF_TRAKT_LANGUAGE,
                prefs.getString(LEGACY_PREF_TRAKT_LANGUAGE, "en-US")
            )
            editor.remove(LEGACY_PREF_TRAKT_LANGUAGE)
        }

        if (!prefs.contains(NEW_TRAKT_LANGUAGE_PREF_KEY) &&
            prefs.contains(LEGACY_TRAKT_LANGUAGE_PREF_KEY)
        ) {
            editor.putString(
                NEW_TRAKT_LANGUAGE_PREF_KEY,
                prefs.getString(LEGACY_TRAKT_LANGUAGE_PREF_KEY, "en-us")
            )
            editor.remove(LEGACY_TRAKT_LANGUAGE_PREF_KEY)
        }

        val homepage = prefs.getString(ConstVariable.PREF_HOMEPAGE, null)
        if (homepage != null && homepage.startsWith(LEGACY_NAV_PREFIX)) {
            editor.putString(
                ConstVariable.PREF_HOMEPAGE,
                homepage.replaceFirst(LEGACY_NAV_PREFIX, NEW_NAV_PREFIX)
            )
        }

        val search = prefs.getString(ConstVariable.PREF_SEARCH_WEBSITE, null)
        if (search == LEGACY_SEARCH_VALUE) {
            editor.putString(ConstVariable.PREF_SEARCH_WEBSITE, NEW_SEARCH_VALUE)
        }

        editor.apply()
    }

    fun getSearchWbsite(context: Context): String {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        val value = prefences.getString(ConstVariable.PREF_SEARCH_WEBSITE, "Tmdb") ?: "Tmdb"
        return if (value == LEGACY_SEARCH_VALUE) NEW_SEARCH_VALUE else value
    }

    fun getHomepage(context: Context): String {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        val value = prefences.getString(ConstVariable.PREF_HOMEPAGE, "nav_tmdb_now_playing")
            ?: "nav_tmdb_now_playing"
        return if (value.startsWith(LEGACY_NAV_PREFIX)) {
            value.replaceFirst(LEGACY_NAV_PREFIX, NEW_NAV_PREFIX)
        } else {
            value
        }
    }

    fun getTraktLanguage(context: Context): String {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        return prefences.getString(ConstVariable.PREF_TRAKT_LANGUAGE, null)
            ?: prefences.getString(LEGACY_PREF_TRAKT_LANGUAGE, "en-US")
            ?: "en-US"
    }

    fun getTmdbLanguage(context: Context): String {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        return prefences.getString(ConstVariable.PREF_TMDB_LANGUAGE, "en-US") ?: "en-US"
    }

    fun getAppLanguage(context: Context): String {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        return prefences.getString(ConstVariable.PREF_APP_LANGUAGE, "en") ?: "en"
    }

    fun convertHomepageRid(item: String): Int {
        val normalized = if (item.startsWith(LEGACY_NAV_PREFIX)) {
            item.replaceFirst(LEGACY_NAV_PREFIX, NEW_NAV_PREFIX)
        } else {
            item
        }
        when (normalized) {
            "nav_trakt_this_week" -> return R.id.nav_trakt_this_week
            "nav_trakt_now_playing" -> return R.id.nav_trakt_now_playing
            "nav_trakt_coming_soon" -> return R.id.nav_trakt_coming_soon
            "nav_trakt_top" -> return R.id.nav_trakt_top
            "nav_trakt_bottom" -> return R.id.nav_trakt_bottom
            "nav_tmdb_now_playing" -> return R.id.nav_tmdb_now_playing
            "nav_tmdb_up_coming" -> return R.id.nav_tmdb_up_coming
            "nav_tmdb_popular" -> return R.id.nav_tmdb_popular
            "nav_tmdb_top_rating" -> return R.id.nav_tmdb_top_rating
            else -> return R.id.nav_tmdb_now_playing
        }
    }

    fun isPersonalized(context: Context): Boolean {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        return prefences.getBoolean(ConstVariable.PREF_PERSONALIZED_KEY_AD, true) ?: true
    }

    private companion object {
        const val LEGACY_PREF_TRAKT_LANGUAGE = "PREF_IMDB_LANGUAGE"
        const val LEGACY_TRAKT_LANGUAGE_PREF_KEY = "key_imdb"
        const val NEW_TRAKT_LANGUAGE_PREF_KEY = "key_trakt"
        const val LEGACY_NAV_PREFIX = "nav_imdb_"
        const val NEW_NAV_PREFIX = "nav_trakt_"
        const val LEGACY_SEARCH_VALUE = "Imdb"
        const val NEW_SEARCH_VALUE = "Trakt"
    }
}
