package mg.com.filmmetre.util.firebase

//import android.annotation.SuppressLint
//import android.content.Context
//import android.util.Log
//import androidx.preference.PreferenceManager
//import com.google.ads.consent.*
//import android.content.SharedPreferences
//import mg.com.filmmetre.util.functions.ConstVariable
//import java.net.URL


class GDPR {

//    private var mForm: ConsentForm? = null
//    private var mConsentInformation: ConsentInformation? = null
//
//    fun AeAPermissions(context: Context)
//    {
//        mConsentInformation = ConsentInformation.getInstance(context)
//        val publisherIds = arrayOf("pub-2702073105566893");
//        mConsentInformation?.let {
//            it.requestConsentInfoUpdate(publisherIds, object : ConsentInfoUpdateListener {
//                override fun onConsentInfoUpdated(consentStatus: ConsentStatus?) {
//                    if (it.isRequestLocationInEeaOrUnknown) {
//                        when (consentStatus) {
//                            ConsentStatus.PERSONALIZED -> updatePersonalized(context)
//                            ConsentStatus.NON_PERSONALIZED -> updateNonPersonalized(context)
//                            ConsentStatus.UNKNOWN -> permissionform(context)
//                            else -> permissionform(context);
//                        }
//
//                    } else {
//                        it.consentStatus = ConsentStatus.PERSONALIZED
//                        updatePersonalized(context)
//                    }
//                }
//
//                override fun onFailedToUpdateConsentInfo(reason: String?) {
//                    Log.e("GDPR_CONSEPT_FAILED", reason ?: "onFailedToUpdateConsentInfo")
//                    endApp();
//                }
//
//            })
//        }
//    }
//
//    private fun permissionform(context: Context) {
//        val privacyUrl: URL = URL("https://yadi.sk/i/-GtrOvsZ3Xab6D")
//
//        val form = ConsentForm.Builder(context,privacyUrl)
//            .withListener(object : ConsentFormListener() {
//                override fun onConsentFormLoaded() {
//                    if(!mForm!!.isShowing())
//                        mForm!!.show();
//                }
//
//                override fun onConsentFormError(reason: String?) {
//                    Log.e("GDPR_FORM_FAILED", reason ?: "onConsentFormError")
//                    endApp();
//                }
//
//                override fun onConsentFormOpened() {
//                    //super.onConsentFormOpened()
//                     Log.e("GDPR_FORM_OPENED", "GDPR_FORM_OPENED")
//                }
//
//                override fun onConsentFormClosed(
//                    consentStatus: ConsentStatus?,
//                    userPrefersAdFree: Boolean?
//                ) {
//                    when (consentStatus) {
//                        ConsentStatus.PERSONALIZED -> updatePersonalized(context)
//                        ConsentStatus.NON_PERSONALIZED -> updateNonPersonalized(context)
//                        ConsentStatus.UNKNOWN -> permissionform(context)
//                        else -> permissionform(context);
//                    }
//                }
//            }).withPersonalizedAdsOption()
//            .withNonPersonalizedAdsOption()
//            .build()
//
//        mForm = form
//        mForm?.load()
//
//    }
//
//    private fun updateNonPersonalized(context: Context) {
//        val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(context).edit()
//        editor.putBoolean(ConstVariable.PREF_PERSONALIZED_KEY_AD,false);
//        editor.apply()
//    }
//
//
//    private fun updatePersonalized(context: Context) {
//        val editor:SharedPreferences.Editor = PreferenceManager.getDefaultSharedPreferences(context).edit()
//        editor.putBoolean(ConstVariable.PREF_PERSONALIZED_KEY_AD,true);
//        editor.apply()
//    }
//
//    private fun endApp() {
//        Log.e("GDPR_FORM_ENAPP", "GDPR_FORM_ENAPP")
//    }
}