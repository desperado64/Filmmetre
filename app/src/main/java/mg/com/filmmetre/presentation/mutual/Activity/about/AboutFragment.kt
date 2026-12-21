package mg.com.filmmetre.presentation.mutual.Activity.about

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.SingListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.presentation.mutual.AppInfoFragment.AppInfoFragment
import mg.com.filmmetre.presentation.mutual.ChangelogFragment.ChangelogFragment
import mg.com.filmmetre.presentation.mutual.LicenceFragment.LicenceFragment
import mg.com.filmmetre.util.functions.ConstVariable


class AboutFragment : Fragment() {

    companion object {
        fun newInstance() = AboutFragment()
    }

    private lateinit var viewModel: AboutViewModel
    private var menuView: View? = null

    private val backCallback = object : OnBackPressedCallback(false) {
        override fun handleOnBackPressed() {
            childFragmentManager.popBackStack()
        }
    }

    private val backStackListener = FragmentManager.OnBackStackChangedListener {
        updateMenuState()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.about_menu_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(AboutViewModel::class.java)

        menuView = view.findViewById(R.id.include)
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, backCallback)
        childFragmentManager.addOnBackStackChangedListener(backStackListener)
        updateMenuState()

        val mDataList: RecyclerView = view.findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(
            requireContext(),
            150,
            R.dimen.fab_margin_2,
            mDataList
        )

        mDataList.adapter = SingListAdapter(viewModel.getAboutList(requireContext()))

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View?, position: Int) {
                        when (position) {
                            0 -> openSubFragment(AppInfoFragment.newInstance())
                            1 -> openSubFragment(LicenceFragment.newInstance())
                            2 -> openSubFragment(ChangelogFragment.newInstance())
                            3 -> {
                                val browserIntent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(ConstVariable.PRIVACY_POLICY)
                                )
                                startActivity(browserIntent)
                            }
                        }
                    }

                    override fun onLongItemClick(view: View?, position: Int) {
                    }
                })
        )
    }

    override fun onDestroyView() {
        childFragmentManager.removeOnBackStackChangedListener(backStackListener)
        backCallback.remove()
        menuView = null
        super.onDestroyView()
    }

    private fun updateMenuState() {
        val subShown = childFragmentManager.backStackEntryCount > 0
        menuView?.visibility = if (subShown) View.GONE else View.VISIBLE
        backCallback.isEnabled = subShown
        if (!subShown) {
            requireActivity().title = getString(R.string.action_about)
        }
    }

    private fun openSubFragment(fragment: Fragment) {
        menuView?.visibility = View.GONE
        childFragmentManager.beginTransaction()
            .replace(R.id.base_fragment, fragment)
            .addToBackStack(null)
            .commit()
    }
}
