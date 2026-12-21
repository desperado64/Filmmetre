package mg.com.filmmetre.presentation.mutual.ChangelogFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
// Ads disabled: import com.google.android.gms.ads.AdView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import mg.com.filmmetre.R
import mg.com.filmmetre.presentation.mutual.Activity.about.AboutFragment
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.SpecialFragmentMethods

class ChangelogFragment :Fragment() {

    companion object{
        fun newInstance() = ChangelogFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.webview_fab,container,false)
    }

    lateinit var viewModel: ChangelogViewModel
//    private val mAdView: AdView? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(ChangelogViewModel::class.java)

        val wvContent = view.findViewById<WebView>(R.id.wvContent)
        val fab = view.findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener { view ->
            SpecialFragmentMethods.replaceFragment(parentFragmentManager,
                R.id.mainfragment,
                AboutFragment.newInstance())
        }

        val str =  viewModel.getChangelog(this.requireContext());
        SpecialFragmentMethods.loadAdvancedDataWebview(wvContent,str)

//        AdmobClass().newBanner(requireView(), requireActivity())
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
