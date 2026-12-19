package mg.com.filmmetre.util.firebase

import mg.com.filmmetre.R
import android.content.Context
import android.os.Bundle
import android.util.DisplayMetrics
import android.util.Log
import android.view.View
import android.widget.FrameLayout
import androidx.fragment.app.FragmentActivity
import com.google.ads.mediation.admob.AdMobAdapter
import com.google.android.gms.ads.*
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods


class AdmobClass {

    private fun getTestDevices() : List<String>
    {
        val testDevices = ArrayList<String>()
        testDevices.add(AdRequest.DEVICE_ID_EMULATOR)
        testDevices.add(ConstVariable.ASUS_TEST_DEVICE)

        return testDevices
    }

    private fun adsInitialize(context: Context)
    {
        val requestConfiguration = RequestConfiguration.Builder()
            .setTestDeviceIds(getTestDevices())
            .build()

        MobileAds.initialize(context)
        MobileAds.setRequestConfiguration(requestConfiguration)
    }

    fun newInterstitialAd(context: Context) {
        val tag = "INS_ADS_TAG"
        adsInitialize(context)

    //    var mInterstitialAd: InterstitialAd? = null

        val adRequest =  personalized()//if(SharedPreferences().isPersonalized(context)) personalized() else nonpersonalized()

        InterstitialAd.load(
            context,
            ConstVariable.ADMOB_INTERSTITIAL_ADS,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    Log.d(tag, adError.message)
                    SharedMethods.mInterstitialAd = null
                }

                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    Log.d(tag, "Ad was loaded.")
                    SharedMethods.mInterstitialAd = interstitialAd
                }
            })


        SharedMethods.mInterstitialAd?.let {
            it.fullScreenContentCallback = object: FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                Log.d(tag, "Ad was dismissed.")
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError?) {
                Log.d(tag, "Ad failed to show.")
            }

            override fun onAdShowedFullScreenContent() {
                Log.d(tag, "Ad showed fullscreen content.")
                SharedMethods.mInterstitialAd = null;
            }
        }
        }

        //SharedMethods.mInterstitialAd = mInterstitialAd

    }

    fun newBanner(view: View,activity: FragmentActivity) : AdView
    {
        adsInitialize(view.context)

        val adRequest =  personalized()//if(SharedPreferences().isPersonalized(context)) personalized() else nonpersonalized()

        val layout: FrameLayout = view.findViewById(R.id.ads_frame)
        val adView = AdView(view.context)
        adView.adUnitId = ConstVariable.ADMOB_BANNER_ADS
        adView.adSize = getAdSize(layout,activity) //(AdSize.BANNER);
        layout.addView(adView)

        adView.loadAd(adRequest)

        return adView
    }

    private fun getAdSize(layout: FrameLayout,activity: FragmentActivity) : AdSize
    {
        val outMetrics = DisplayMetrics()

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            val display = activity.display
            display?.getRealMetrics(outMetrics)
        } else {
            @Suppress("DEPRECATION")
            val display = activity.windowManager.defaultDisplay
            @Suppress("DEPRECATION")
            display.getMetrics(outMetrics)
        }

        val density = outMetrics.density

        var adWidthPixels = layout.width.toFloat()
        if (adWidthPixels == 0f) {
            adWidthPixels = outMetrics.widthPixels.toFloat()
        }

        val adWidth = (adWidthPixels / density).toInt()
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(layout.context, adWidth)
    }



    private fun personalized(): AdRequest {
        return AdRequest.Builder()
            .build()
    }

    private fun nonpersonalized(): AdRequest {

        val extras = Bundle()
        extras.putString("npa", "1")

        return AdRequest.Builder()
            .addNetworkExtrasBundle(AdMobAdapter::class.java, extras)
            .build()
    }
}