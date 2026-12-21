package mg.com.filmmetre.presentation.mutual.AppInfoFragment


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.floatingactionbutton.FloatingActionButton
import mg.com.filmmetre.R
import mg.com.filmmetre.util.functions.SpecialFragmentMethods


class AppInfoFragment : Fragment() {
    companion object {
        fun newInstance() = AppInfoFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.webview_fab, container, false)
    }

    lateinit var viewModel: AppInfoViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(AppInfoViewModel::class.java)

        requireActivity().title = getString(R.string.action_about)

        val wvContent = view.findViewById<WebView>(R.id.wvContent)
        val fab = view.findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val str = viewModel.getEditionAndDeveveloperInfo()
        SpecialFragmentMethods.loadAdvancedDataWebview(wvContent, str)
    }
}
