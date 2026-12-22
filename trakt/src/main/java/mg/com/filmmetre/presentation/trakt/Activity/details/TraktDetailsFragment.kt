package mg.com.filmmetre.presentation.trakt.Activity.details

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.domain.model.TraktMovieDetails
import mg.com.filmmetre.trakt.databinding.TraktDetailsFragmentBinding
import mg.com.filmmetre.presentation.trakt.TraktDetailsTabFragment.TraktDetailsTabFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners

class TraktDetailsFragment : Fragment() {

    companion object {
        fun newInstance(movieId: String): TraktDetailsFragment {
            val fragment = TraktDetailsFragment()
            val bundle = Bundle()
            bundle.putString(ConstVariable.ID, movieId)
            fragment.arguments = bundle
            return fragment
        }
    }

    private lateinit var viewModel: TraktDetailsViewModel

    private var _binding: TraktDetailsFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = TraktDetailsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TraktDetailsViewModel::class.java)

        val lstRecyclerview = binding.include.lstRecyclerview
        InitializedRecycler.HorizontalLayoutManager(
            this.requireContext(),
            R.dimen.fab_margin_2,
            lstRecyclerview.datalist
        )

        val movieId = this.arguments?.getString(ConstVariable.ID) ?: ""
        val language = SharedPreferences().getTraktLanguage(requireContext())
        viewModel.parseDetails(movieId, language)

        val lblOverview = binding.include.lblOverview
        lblOverview.btnOverview.setOnClickListener {
            lblOverview.tvOverview.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            binding.include.root.visibility = View.GONE
            viewModel.parseDetails(movieId, language, true)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()
    }

    private fun observeLiveData() {
        viewModel.liveData.observe(viewLifecycleOwner) { details ->
            if (details != null) {
                binding.include.root.visibility = View.VISIBLE
                loadToolbox(details)
            }
        }

        viewModel.errMsg.observe(viewLifecycleOwner) { isError ->
            if (isError) {
                view?.let {
                    Snackbar.make(it, getString(R.string.SomethingWentWrong), Snackbar.LENGTH_LONG).show()
                }
                binding.include.root.visibility = View.GONE
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.pgLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                binding.include.root.visibility = View.GONE
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun loadToolbox(details: TraktMovieDetails) {
        val movieDetailTitle = binding.include.movieDetailTitle
        val movieOtherInfo = binding.include.traktOtherInfo
        val lblGenresLangCountries = binding.include.traktOtherInfo.lblGenresLangCountries
        val lstRecyclerview = binding.include.lstRecyclerview
        val lblOverview = binding.include.lblOverview

        movieDetailTitle.tvTitle.text = details.title
        movieDetailTitle.tvUpPosterDesc.text = details.rated
            ?.takeIf { it.isNotBlank() }
            ?.let { "${details.formattedYear} ($it)" }
            ?: details.formattedYear
        movieDetailTitle.tvDownPosterDesc.text = details.formattedRuntime
        movieDetailTitle.tvRating.text = details.formattedRating
        movieDetailTitle.tvVote.text = details.formattedVotes
        movieOtherInfo.tvReleaseDate.text = details.releaseDate
        lblOverview.tvOverview.text = details.plot

        val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
        glide.SetImageView(details.posterUrl, context, movieDetailTitle.ivPoster, 5)

        val countries: String = details.countries
            .joinToString(separator = "|")
            .ifBlank { getString(R.string.Unknown) }
        lblGenresLangCountries.tvCountires.text = countries

        val lang: String = details.languages
            .joinToString(separator = "|")
            .ifBlank { getString(R.string.Unknown) }
        lblGenresLangCountries.tvLanguages.text = lang

        val genres: String = details.genres
            .joinToString(separator = "|")
            .ifBlank { getString(R.string.Unknown) }
        lblGenresLangCountries.tvGenres.text = genres

        binding.include.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> SpecialFragmentMethods.replaceFragment(
                        childFragmentManager,
                        R.id.mainfragment,
                        TraktDetailsTabFragment.newInstanceDirectors(tab.position, details.directors)
                    )

                    1 -> SpecialFragmentMethods.replaceFragment(
                        childFragmentManager,
                        R.id.mainfragment,
                        TraktDetailsTabFragment.newInstanceWriters(tab.position, details.writers)
                    )

                    2 -> SpecialFragmentMethods.replaceFragment(
                        childFragmentManager,
                        R.id.mainfragment,
                        TraktDetailsTabFragment.newInstanceSimilar(tab.position, details.similarMovies)
                    )
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {
            }
        })

        val handler = Handler(requireActivity().mainLooper)
        val run = Runnable {
            viewModel.setCast(
                details.actors,
                lstRecyclerview.datalist,
                context,
                requireActivity()
            )

            SpecialFragmentMethods.replaceFragment(
                childFragmentManager,
                R.id.mainfragment,
                TraktDetailsTabFragment.newInstanceDirectors(0, details.directors)
            )
        }

        handler.postDelayed(run, 1500)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
