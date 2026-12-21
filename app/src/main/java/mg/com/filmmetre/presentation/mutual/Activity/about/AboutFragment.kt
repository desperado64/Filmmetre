package mg.com.filmmetre.presentation.mutual.Activity.about

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.system.Os.link
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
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
import mg.com.filmmetre.util.functions.SpecialFragmentMethods


class AboutFragment : Fragment()
{
    companion object {
        fun newInstance() = AboutFragment()
    }

    private lateinit var viewModel: AboutViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       return inflater.inflate(R.layout.lst_recyclerview, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(AboutViewModel::class.java)

        setBarTitle(getString(R.string.action_about))

        val mDataList: RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(
            this.requireContext(),
            150,
            R.dimen.fab_margin_2,
            mDataList
        )

        mDataList.adapter = SingListAdapter(viewModel.getAboutList(this.requireContext()))

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View?, position: Int) {
                        when (position) {
                            0 -> {
                                setBarTitle(getString(R.string.action_about))
                                SpecialFragmentMethods.replaceFragment(
                                    parentFragmentManager,
                                    R.id.mainfragment,
                                    AppInfoFragment.newInstance()
                                )
                            }
                            1 -> {
                                setBarTitle(getString(R.string.licence_information))
                                SpecialFragmentMethods.replaceFragment(
                                    parentFragmentManager,
                                    R.id.mainfragment,
                                    LicenceFragment.newInstance()
                                )
                            }
                            2 -> {
                                setBarTitle(getString(R.string.changelog))
                                SpecialFragmentMethods.replaceFragment(
                                    parentFragmentManager,
                                    R.id.mainfragment,
                                    ChangelogFragment.newInstance()
                                )
                            }
                            3 -> {
                                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(ConstVariable.PRIVACY_POLICY))
                                startActivity(browserIntent)
                            }
                            else -> {
                                setBarTitle(getString(R.string.action_about))
                                SpecialFragmentMethods.replaceFragment(
                                    parentFragmentManager,
                                    R.id.mainfragment,
                                    ChangelogFragment.newInstance()
                                )
                            }
                        }

                    }

                    override fun onLongItemClick(view: View?, position: Int) {

                    }

                })
        )
    }


    private fun setBarTitle(title: String) {
       activity?.title = title
    }
}