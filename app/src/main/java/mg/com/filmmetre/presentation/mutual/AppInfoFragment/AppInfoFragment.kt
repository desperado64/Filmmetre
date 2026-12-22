package mg.com.filmmetre.presentation.mutual.AppInfoFragment


import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.floatingactionbutton.FloatingActionButton
import mg.com.filmmetre.R


class AppInfoFragment : Fragment() {
    companion object {
        fun newInstance() = AppInfoFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.about_fragment, container, false)
    }

    lateinit var viewModel: AppInfoViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(AppInfoViewModel::class.java)

        requireActivity().title = getString(R.string.action_about)

        val aboutText = view.findViewById<TextView>(R.id.aboutText)
        aboutText.text = viewModel.getAboutData(requireContext())
        aboutText.movementMethod = LinkMovementMethod.getInstance()

        val fab = view.findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
