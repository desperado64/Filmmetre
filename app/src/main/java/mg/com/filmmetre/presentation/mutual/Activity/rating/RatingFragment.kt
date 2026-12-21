package mg.com.filmmetre.presentation.mutual.Activity.rating

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
// Ads disabled: import com.google.android.gms.ads.AdView
import com.google.android.material.snackbar.Snackbar
//import kotlinx.android.synthetic.main.movie_detail_title_2.*
//import kotlinx.android.synthetic.main.rating_fragment.*
//import kotlinx.android.synthetic.main.rating_info.*
import mg.com.filmmetre.R
import mg.com.filmmetre.common.databinding.RatingFragmentBinding
import mg.com.filmmetre.domain.model.TmdbImageUrl
// Ads disabled: import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.StringFormat
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners
import mg.com.filmmetre.util.joda.DateTimeFunc
import java.text.NumberFormat
import java.util.*


class RatingFragment : Fragment() {

    companion object {
        fun newInstance(id: String, type: String) : RatingFragment{
            val bundle = Bundle()
            bundle.putString(ConstVariable.ID, id)
            bundle.putString(ConstVariable.TYPE, type)
            val fragment = RatingFragment()
            fragment.arguments = bundle
            return fragment
        }
    }

    private lateinit var viewModel: RatingViewModel
    // Ads disabled: private var mAdView: AdView? = null

    private var _binding: RatingFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private var requestedTmdbFindId: String? = null
    private var requestedImdbId: String? = null


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        return inflater.inflate(R.layout.rating_fragment, container, false)

        _binding = RatingFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("SetTextI18n")
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(RatingViewModel::class.java)

        val ratingInfo = binding.include.ratingInfo

        ratingInfo.lblImdbRating.text = getString(R.string.Trakt) + " " + getString(R.string.Rating)
        ratingInfo.lblImdbRated.text = getString(R.string.Trakt) + " " + getString(R.string.Rated)
        ratingInfo.lblImdbVotes.text = getString(R.string.Trakt) + " " + getString(R.string.Votes)

        ratingInfo.lblTmdbPopularity.text = getString(R.string.Tmdb) + " " + getString(R.string.Popularity)
        ratingInfo.lblTmdbVoteAverage.text = getString(R.string.Tmdb) + " " + getString(R.string.Rating)
        ratingInfo.lblTmdbVoteCount.text = getString(R.string.Tmdb) + " " + getString(R.string.Votes)

        // Ads disabled: mAdView = AdmobClass().newBanner(requireView(), requireActivity())

        loadRating();

        val include = binding.include.root

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            loadRating();
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()

    }

    private fun loadRating() {
        requestedTmdbFindId = null
        requestedImdbId = null

        val id:String = arguments?.getString(ConstVariable.ID) ?: "0"
        val type:String = arguments?.getString(ConstVariable.TYPE) ?: ""

        when(type)
        {
            getString(R.string.Trakt), getString(R.string.Imdb) -> {
                viewModel.parseImdbDetails(
                    id,
                    SharedPreferences().getImdbLanguage(requireContext())
                )
            }
            getString(R.string.Tmdb) -> {
                viewModel.parseTmdbDetails(
                    id.toInt(), SharedPreferences().getTmdbLanguage(
                        requireContext()
                    )
                )

            }
            else-> Toast.makeText(
                requireContext(),
                getString(R.string.SomethingWentWrong),
                Toast.LENGTH_LONG
            ).show()
        }
    }


    private fun observeLiveData() {
        val include = binding.include.root

        viewModel.liveData.observe(viewLifecycleOwner, Observer { it ->
            it?.let {
                include.visibility = View.VISIBLE
                loadToolbox();
            }

        })

        viewModel.errMsg.observe(viewLifecycleOwner, Observer { it ->
            it?.let {
                if (it) {
                    view?.let { it1 ->
                        Snackbar.make(
                            it1, getString(R.string.SomethingWentWrong),
                            Snackbar.LENGTH_LONG
                        ).show()
                    }
                    include.visibility = View.GONE
                }
            }
        })

        viewModel.isLoading.observe(viewLifecycleOwner, Observer { it ->
            it?.let {
                binding.pgLoading.visibility = if (it) View.VISIBLE else View.GONE
                if (it) {
                    include.visibility = View.GONE
                }
            }
        })
    }

    private fun loadToolbox() {
        val type:String = arguments?.getString(ConstVariable.TYPE) ?: ""
        when(type)
        {
            getString(R.string.Trakt), getString(R.string.Imdb) -> LoadToalboxOnImdb()
            getString(R.string.Tmdb) -> LoadToalboxOnTmdb()
        }

    }

    private fun LoadToalboxOnTmdb() {

        val movieDetailTitle2 = binding.include.movieDetailTitle2
        val ratingInfo = binding.include.ratingInfo


        val ratingResult = viewModel.liveData.value
        val numberFormat = NumberFormat.getNumberInstance(Locale.US)
        ratingResult?.let {
            it.tmdbDetails?.let { details ->
                movieDetailTitle2.tvTitle.text = details.title

                movieDetailTitle2.tvUpPosterDesc.text =
                    (details.releaseDate?.takeIf { date -> date.isNotBlank() }
                        ?.let { date -> DateTimeFunc.convertTrDate(date) } ?: "")
                        .plus("(" + (details.originalLanguage?.uppercase() ?: "Unknown") + ")")
                movieDetailTitle2.tvDownPosterDesc.text = details.runtime?.toString().orEmpty() + " "+ getString(R.string.Minute).lowercase()

                ratingInfo.tvTmdbPopularity.text = numberFormat.format(details.popularity)
                ratingInfo.tvTmdbVoteAverage.text = StringFormat.formatRating(details.voteAverage)
                ratingInfo.tvTmdbVoteCount.text = numberFormat.format(details.voteCount)

                loadImage(TmdbImageUrl.build(details.posterPath))

                val imdbId = details.imdbId
                if (!imdbId.isNullOrBlank() && requestedImdbId != imdbId) {
                    requestedImdbId = imdbId
                    viewModel.parseImdbDetails(
                        imdbId,
                        SharedPreferences().getImdbLanguage(requireContext()),
                        secondary = true
                    )
                }
            }

            it.imdbDetails?.let { details ->
                ratingInfo.tvImdbRated.text = details.rated ?: ""
                ratingInfo.tvImdbRating.text = details.formattedRating
                ratingInfo.tvImdbVotes.text = details.formattedVotes
            }
        }


    }

    private fun LoadToalboxOnImdb() {
        val movieDetailTitle2 = binding.include.movieDetailTitle2
        val ratingInfo = binding.include.ratingInfo

        val ratingResult = viewModel.liveData.value
        val numberFormat = NumberFormat.getNumberInstance(Locale.US)
        ratingResult?.let {
            it.imdbDetails?.let { details ->
                movieDetailTitle2.tvTitle.text = details.title
                movieDetailTitle2.tvUpPosterDesc.text = details.formattedYear
                movieDetailTitle2.tvDownPosterDesc.text = details.formattedRuntime

                ratingInfo.tvImdbRated.text = details.rated ?: ""
                ratingInfo.tvImdbRating.text = details.formattedRating
                ratingInfo.tvImdbVotes.text = details.formattedVotes

                loadImage(details.posterUrl ?: "")

                details.imdbId?.takeIf { it.isNotBlank() }?.let { imdbId ->
                    if (requestedTmdbFindId != imdbId) {
                        requestedTmdbFindId = imdbId
                        viewModel.parseTmdbFindDetails(
                            imdbId,
                            SharedPreferences().getTmdbLanguage(requireContext())
                        )
                    }
                }
            }

            it.tmdbFind?.movieResults?.let { results ->
                if (results.isNotEmpty()) {
                    ratingInfo.tvTmdbPopularity.text = numberFormat.format(results.first().popularity)
                    ratingInfo.tvTmdbVoteAverage.text = StringFormat.formatRating(results.first().voteAverage)
                    ratingInfo.tvTmdbVoteCount.text = numberFormat.format(results.first().voteCount)
                }
            }
        }

    }

    private fun loadImage(link: String) {
        val ivPoster = binding.include.movieDetailTitle2.ivPoster
        val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
        glide.SetImageView(link, this.requireContext(), ivPoster, 5)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


    // [START add_lifecycle_methods]
    /** Called when leaving the activity  */
    override fun onPause() {
        super.onPause()
        // Ads disabled: mAdView?.pause()
    }

    /** Called when returning to the activity  */
    override fun onResume() {
        super.onResume()
        // Ads disabled: mAdView?.resume()
    }

    /** Called before the activity is destroyed  */
    override fun onDestroy() {
        super.onDestroy()
        // Ads disabled: mAdView?.destroy()
    }
    // [END add_lifecycle_methods]
}

