package mg.com.filmmetre.presentation.trakt.Activity.person

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.domain.model.TraktPersonDetails
import mg.com.filmmetre.trakt.databinding.TraktPersonFragmentBinding
import mg.com.filmmetre.presentation.trakt.TraktPersonFilmographyFragment.TraktPersonFilmographyFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods
import mg.com.filmmetre.util.functions.StringFormat
import mg.com.filmmetre.util.functions.TabLayoutFunc
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners

class TraktPersonFragment : Fragment() {

    companion object {
        fun newInstance(personId: String): TraktPersonFragment {
            val bundle = Bundle()
            bundle.putString(ConstVariable.ID, personId)
            val args = TraktPersonFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TraktPersonViewModel

    private var _binding: TraktPersonFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = TraktPersonFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TraktPersonViewModel::class.java)

        val personId = arguments?.getString(ConstVariable.ID) ?: ""
        val language = SharedPreferences().getTraktLanguage(requireContext())
        viewModel.parsePerson(personId, language)

        val lblOverview = binding.include.lblOverview
        val include = binding.include.root

        lblOverview.btnOverview.setOnClickListener {
            lblOverview.tvOverview.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parsePerson(personId, language, true)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()
    }

    private fun observeLiveData() {
        val include = binding.include.root

        viewModel.liveData.observe(viewLifecycleOwner) { person ->
            if (person != null) {
                include.visibility = View.VISIBLE
                loadToolbox(person)
            }
        }

        viewModel.errMsg.observe(viewLifecycleOwner) { isError ->
            if (isError) {
                view?.let {
                    Snackbar.make(it, getString(R.string.SomethingWentWrong), Snackbar.LENGTH_LONG).show()
                }
                include.visibility = View.GONE
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.pgLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                include.visibility = View.GONE
            }
        }
    }

    private fun loadToolbox(person: TraktPersonDetails) {
        val movieDetailTitle2 = binding.include.movieDetailTitle2
        val traktPersonInfo = binding.include.traktPersonInfo
        val lblOverview = binding.include.lblOverview
        val tabLayout = binding.include.tabLayout

        movieDetailTitle2.tvTitle.text = person.name

        movieDetailTitle2.tvUpPosterDesc.text = person.birthDate
            ?.takeIf { it.isNotBlank() }
            ?.let { StringFormat.convertPointDate(it) }
            ?: getString(R.string.Unknown)
        movieDetailTitle2.tvDownPosterDesc.text = person.deathDate
            ?.takeIf { it.isNotBlank() }
            ?.let { StringFormat.convertPointDate(it) }
            ?: "-"

        val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
        glide.SetImageView(person.photoUrl, this.requireContext(), movieDetailTitle2.ivPoster, 5)

        lblOverview.tvOverview.text = person.bio
        traktPersonInfo.tvDepartment.text = person.actorActress ?: getString(R.string.Unknown)
        traktPersonInfo.tvPlaceOfBirth.text = person.placeOfBirth ?: getString(R.string.Unknown)

        if (person.filmographySections.isNotEmpty()) {
            for ((index, value) in person.filmographySections.withIndex()) {
                value.section?.let { TabLayoutFunc.addTablayout(tabLayout, index, it) }
            }

            selectFilmography(person, 0)

            tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: TabLayout.Tab?) {
                    if (tab != null) {
                        selectFilmography(person, tab.position)
                    }
                }

                override fun onTabUnselected(tab: TabLayout.Tab?) {
                }

                override fun onTabReselected(tab: TabLayout.Tab?) {
                }
            })
        }
    }

    private fun selectFilmography(person: TraktPersonDetails, position: Int) {
        val section = person.filmographySections.getOrNull(position) ?: return
        SpecialFragmentMethods.replaceFragment(
            childFragmentManager,
            R.id.mainfragment,
            TraktPersonFilmographyFragment.newInstance(section.filmography)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
