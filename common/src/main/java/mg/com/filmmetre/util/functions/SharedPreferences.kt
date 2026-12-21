package mg.com.filmmetre.util.functions

import android.content.Context
import androidx.preference.PreferenceManager
import mg.com.filmmetre.common.R

class SharedPreferences {

    fun getSearchWbsite(context: Context): String
    {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context);
        return prefences.getString(ConstVariable.PREF_SEARCH_WEBSITE,"Tmdb") ?: "Tmdb"
    }

    fun getHomepage(context: Context): String
    {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context);
        return prefences.getString(ConstVariable.PREF_HOMEPAGE,"nav_tmdb_now_playing") ?: "nav_tmdb_now_playing"
    }

    fun getImdbLanguage(context: Context): String
    {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context);
        return prefences.getString(ConstVariable.PREF_IMDB_LANGUAGE,"en-US") ?: "en-US"
    }

    fun getTmdbLanguage(context: Context): String
    {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context);
        return prefences.getString(ConstVariable.PREF_TMDB_LANGUAGE,"en-US") ?: "en-US"
    }

    fun getAppLanguage(context: Context): String
    {
        val prefences = PreferenceManager.getDefaultSharedPreferences(context);
        return prefences.getString(ConstVariable.PREF_APP_LANGUAGE,"en") ?: "en"
    }

    fun convertHomepageRid(item:String): Int
    {
        when(item)
        {
            "nav_imdb_this_week"-> return R.id.nav_imdb_this_week
            "nav_imdb_now_playing"-> return R.id.nav_imdb_now_playing
            "nav_imdb_coming_soon"-> return R.id.nav_imdb_coming_soon
            "nav_imdb_top"-> return R.id.nav_imdb_top
            "nav_imdb_bottom"-> return R.id.nav_imdb_bottom
            "nav_tmdb_now_playing"-> return R.id.nav_tmdb_now_playing
            "nav_tmdb_up_coming"-> return R.id.nav_tmdb_up_coming
            "nav_tmdb_popular"-> return R.id.nav_tmdb_popular
            "nav_tmdb_top_rating"-> return R.id.nav_tmdb_top_rating
            else->return R.id.nav_tmdb_now_playing
        }
    }

    fun isPersonalized(context: Context):Boolean{
        val prefences = PreferenceManager.getDefaultSharedPreferences(context)
        return prefences.getBoolean(ConstVariable.PREF_PERSONALIZED_KEY_AD,true) ?: true
    }
}