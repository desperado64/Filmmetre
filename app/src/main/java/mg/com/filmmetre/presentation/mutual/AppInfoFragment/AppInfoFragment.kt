package mg.com.filmmetre.presentation.mutual.AppInfoFragment


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.FrameLayout
import androidx.core.view.marginBottom
import androidx.core.view.size
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
// Ads disabled: import com.google.android.gms.ads.AdView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import mg.com.filmmetre.R
import mg.com.filmmetre.presentation.mutual.Activity.about.AboutFragment
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.SpecialFragmentMethods


class AppInfoFragment : Fragment()
{
    companion object {
        fun newInstance() = AppInfoFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.webview_fab,container,false)
    }

    lateinit var viewModel: AppInfoViewModel
//    private var mAdView: AdView? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(AppInfoViewModel::class.java)

        val layout = view.findViewById<FrameLayout>(R.id.layout)
        val adsFrame = view.findViewById<FrameLayout>(R.id.ads_frame)
        val wvContent = view.findViewById<WebView>(R.id.wvContent)
        val fab = view.findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener { view ->
            SpecialFragmentMethods.replaceFragment(parentFragmentManager,R.id.mainfragment,AboutFragment.newInstance())
        }

        val str =  viewModel.getEditionAndDeveveloperInfo();
        SpecialFragmentMethods.loadAdvancedDataWebview(wvContent,str)

//        mAdView = AdmobClass().newBanner(requireView(), requireActivity())
//        val size:Int = adsFrame.height
//        layout.setPadding(0,0,0,size)
    }

//    // [START add_lifecycle_methods]
//    /** Called when leaving the activity  */
//    override fun onPause() {
//        super.onPause()
//        mAdView?.pause()
//    }
//
//    /** Called when returning to the activity  */
//    override fun onResume() {
//        super.onResume()
//        mAdView?.resume()
//    }
//
//    /** Called before the activity is destroyed  */
//    override fun onDestroy() {
//        super.onDestroy()
//        mAdView?.destroy()
//    }
//    // [END add_lifecycle_methods]
}
