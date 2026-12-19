package mg.com.filmmetre.util.firebase

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.ump.*
import mg.com.filmmetre.util.functions.ConstVariable


class EUMessagesConsent {

    private var consentInformation: ConsentInformation? = null
    private var consentForm: ConsentForm? = null


    fun create(context: Context, activity: Activity)
    {
        ConsentDebugSettings.Builder(context)
            .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA)
            .addTestDeviceHashedId(ConstVariable.ASUS_TEST_DEVICE)
            .build()


        val params = ConsentRequestParameters.Builder()
            .setTagForUnderAgeOfConsent(false)
            .setAdMobAppId(ConstVariable.ADMOB_UNIT)
            //.setConsentDebugSettings(debugSettings)
            .build()

        consentInformation = UserMessagingPlatform.getConsentInformation(context)
        consentInformation?.let {
            it.requestConsentInfoUpdate(activity, params,
                object : ConsentInformation.OnConsentInfoUpdateSuccessListener {
                    override fun onConsentInfoUpdateSuccess() {
                        if (it.isConsentFormAvailable) loadForm(context,activity)
                    }

                },
                object : ConsentInformation.OnConsentInfoUpdateFailureListener {
                    override fun onConsentInfoUpdateFailure(p0: FormError?) {
                        Log.e("EU_ERROR_1", p0.toString())
                    }

                })
        }
    }

    private fun loadForm(context: Context,activity: Activity) {
        UserMessagingPlatform.loadConsentForm(context,
            object : UserMessagingPlatform.OnConsentFormLoadSuccessListener {
                override fun onConsentFormLoadSuccess(pConsetForm: ConsentForm?) {
                    consentForm = pConsetForm;
                    consentInformation?.let {
                        if(it.consentStatus == ConsentInformation.ConsentStatus.REQUIRED)
                        {
                            pConsetForm?.show(activity,object : ConsentForm.OnConsentFormDismissedListener{
                                override fun onConsentFormDismissed(p0: FormError?) {
                                    loadForm(context,activity)
                                }

                            })
                        }
                    }
                }

            },
            object : UserMessagingPlatform.OnConsentFormLoadFailureListener {
                override fun onConsentFormLoadFailure(p0: FormError?) {
                    Log.e("EU_ERROR_2", p0.toString())
                }

            }
        )
    }
}