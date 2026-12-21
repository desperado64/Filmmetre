package mg.com.filmmetre.presentation.prefences

import android.content.SharedPreferences
import android.os.Bundle
import androidx.preference.ListPreference
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.PreferenceManager
import mg.com.filmmetre.R
import mg.com.filmmetre.util.functions.ConstVariable
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.Charset

class SettingsFragment : PreferenceFragmentCompat() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preferences, rootKey) //addPreferencesFromResource(R.xml.preferences);

        val searchListPreference: ListPreference? = preferenceManager.findPreference<ListPreference>(getString(R.string.key_search))
        setListSummary(searchListPreference,getString(R.string.website_list_selected));
        searchListPreferenceSetOnClick(searchListPreference)

        val homepageListPreference: ListPreference? = preferenceManager.findPreference<ListPreference>(getString(R.string.key_homepage))
        setListEntries(homepageListPreference,setHomepageListEntries())
        setListSummary(homepageListPreference,getString(R.string.homepage_list_selected));
        homepageListPreferenceSetOnClick(homepageListPreference)

        val imdbLangListPreference: ListPreference? = preferenceManager.findPreference<ListPreference>(getString(R.string.key_imdb))
        setListEntries(imdbLangListPreference,readRawFile(R.raw.imdb_name))
        setListEntrieValues(imdbLangListPreference,readRawFile(R.raw.imdb_value))
        setListSummary(imdbLangListPreference,getString(R.string.trakt_detail_language_selected));
        imdbLangListPreferenceSetOnClick(imdbLangListPreference)

        val tmdbLangListPreference: ListPreference? = preferenceManager.findPreference<ListPreference>(getString(R.string.key_tmdb))
        setListEntries(tmdbLangListPreference,readRawFile(R.raw.tmdb_name))
        setListEntrieValues(tmdbLangListPreference,readRawFile(R.raw.tmdb_value))
        setListSummary(tmdbLangListPreference,getString(R.string.tmdb_list_selected));
        tmdbLangListPreferenceSetOnClick(tmdbLangListPreference)

//        val appLanguageListPreference: ListPreference? = preferenceManager.findPreference<ListPreference>(getString(R.string.key_applanguage))
//        setListSummary(appLanguageListPreference,getString(R.string.applanguage_list_selected));
//        appLanguageListPreferenceSetOnClick(appLanguageListPreference)

    }

    private fun appLanguageListPreferenceSetOnClick(appLanguageListPreference: ListPreference?) {
        appLanguageListPreference?.let {
            it.onPreferenceChangeListener =
                Preference.OnPreferenceChangeListener { preference, newValue ->
                    val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(requireContext()).edit()
                    editor.remove(ConstVariable.PREF_APP_LANGUAGE)
                    editor.putString(ConstVariable.PREF_APP_LANGUAGE,newValue.toString())
                    editor.apply()
                    it.value = newValue.toString()
                    setListSummary(it,getString(R.string.applanguage_list_selected))

                    false
                }
        }
    }

    private fun imdbLangListPreferenceSetOnClick(imdbLangListPreference: ListPreference?) {
        imdbLangListPreference?.let {
            it.onPreferenceChangeListener =
                Preference.OnPreferenceChangeListener { preference, newValue ->
                    val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(requireContext()).edit()
                    editor.remove(ConstVariable.PREF_IMDB_LANGUAGE)
                    editor.putString(ConstVariable.PREF_IMDB_LANGUAGE,newValue.toString())
                    editor.apply()
                    it.value = newValue.toString()
                    setListSummary(it,getString(R.string.trakt_detail_language_selected))

                    false
                }

        }
    }

    private fun tmdbLangListPreferenceSetOnClick(tmdbLangListPreference: ListPreference?) {
        tmdbLangListPreference?.let {
            it.onPreferenceChangeListener =
                Preference.OnPreferenceChangeListener { preference, newValue ->
                    val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(requireContext()).edit()
                    editor.remove(ConstVariable.PREF_TMDB_LANGUAGE)
                    editor.putString(ConstVariable.PREF_TMDB_LANGUAGE,newValue.toString())
                    editor.apply()
                    it.value = newValue.toString()
                    setListSummary(it,getString(R.string.tmdb_list_selected))

                    false
                }

        }
    }


    private fun setHomepageListEntries(): Array<String> {
        val arrayList = arrayListOf<String>()

        arrayList.add(getString(R.string.Trakt) + " " + getString(R.string.ImdbTrending))
        arrayList.add(getString(R.string.Trakt) + " " + getString(R.string.ImdbBoxOffice))
        arrayList.add(getString(R.string.Trakt) + " " + getString(R.string.ImdbAnticipated))
        arrayList.add(getString(R.string.Trakt) + " " + getString(R.string.Popular))
        arrayList.add(getString(R.string.Trakt) + " " + getString(R.string.ImdbMostWatched))

        arrayList.add(getString(R.string.Tmdb) + " " + getString(R.string.NowPlaying))
        arrayList.add(getString(R.string.Tmdb) + " " + getString(R.string.UpComing))
        arrayList.add(getString(R.string.Tmdb) + " " + getString(R.string.Popular))
        arrayList.add(getString(R.string.Tmdb) + " " + getString(R.string.TopRating))

        val array = arrayOf<String>()
        return arrayList.toArray(array)
    }

    private fun homepageListPreferenceSetOnClick(homepageListPreference: ListPreference?) {
        homepageListPreference?.let {
            it.onPreferenceChangeListener =
                Preference.OnPreferenceChangeListener { preference, newValue ->
                    val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(requireContext()).edit()
                    editor.remove(ConstVariable.PREF_HOMEPAGE)
                    editor.putString(ConstVariable.PREF_HOMEPAGE,newValue.toString())
                    editor.apply()
                    it.value = newValue.toString()
                    setListSummary(it,getString(R.string.homepage_list_selected))

                    false
                }

        }
    }

    private fun searchListPreferenceSetOnClick(searchListPreference: ListPreference?) {
        searchListPreference?.let {
            it.onPreferenceChangeListener =
                Preference.OnPreferenceChangeListener { preference, newValue ->
                    val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(requireContext()).edit()
                    editor.remove(ConstVariable.PREF_SEARCH_WEBSITE)
                    editor.putString(ConstVariable.PREF_SEARCH_WEBSITE,newValue.toString())
                    editor.apply()
                    it.value = newValue.toString()
                    setListSummary(it,getString(R.string.website_list_selected))

                   false
                }

        }
    }

    private fun setListSummary(listPreference:  ListPreference?,prefixSummary:String) {
        listPreference?.let {
            val str : String = prefixSummary  + " " + it.entry
            listPreference.summary = str
        }
    }

    private fun setListEntries(listPreference: ListPreference?,array: Array<String>) {
        listPreference?.let {
            it.entries = array
        }
    }

    private fun setListEntrieValues(listPreference: ListPreference?,array: Array<String>) {
        listPreference?.let {
            it.entryValues = array
        }
    }

    private fun readRawFile(rawId:Int): Array<String> {
        val arrayList = arrayListOf<String>()

        val file = requireContext().resources.openRawResource(rawId)
        val bufferedReader = BufferedReader(InputStreamReader(file, Charset.forName("UTF-8")))
        for(str in bufferedReader.readLines())
        {
            arrayList.add(str)
        }

        val array = arrayOf<String>()
        return arrayList.toArray(array)
    }
}