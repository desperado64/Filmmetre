package mg.com.filmmetre.util.functions

import mg.com.filmmetre.BuildConfig

class ConstVariable {

    companion object {
        const val POSITION:String = "POSITION"
        const val ID:String = "ID"
        const val PARCEABLE:String = "PARCEABLE"
        const val CAST:String = "CAST"
        const val CREW:String = "CREW"
        const val TYPE:String = "TYPE"
        const val TITLE = "TITLE"
        const val PREF_SEARCH_WEBSITE = "PREF_SEARCH_WEBSITE"
        const val PREF_HOMEPAGE = "PREF_HOMEPAGE"
        const val PREF_IMDB_LANGUAGE = "PREF_IMDB_LANGUAGE"
        const val PREF_TMDB_LANGUAGE = "PREF_TMDB_LANGUAGE"
        const val PREF_APP_LANGUAGE = "PREF_APP_LANGUAGE"

        const val PREF_PERSONALIZED_KEY_AD = "PREF_PERSONALIZED_KEY_AD"
        val ADMOB_UNIT = BuildConfig.ADMOB_APP_ID
        val ADMOB_INTERSTITIAL_ADS = BuildConfig.ADMOB_INTERSTITIAL_ID
        val ADMOB_BANNER_ADS = BuildConfig.ADMOB_BANNER_ID
        val ASUS_TEST_DEVICE = BuildConfig.ADMOB_TEST_DEVICE_ID
        const val PRIVACY_POLICY = "http://s10kaptan.name.tr/mymobileapss/privacypolicy.html"
    }
}
