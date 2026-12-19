package mg.com.filmmetre.ui.mutual.Activity.rating

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.ads.AdView
import com.google.android.material.snackbar.Snackbar
//import kotlinx.android.synthetic.main.movie_detail_title_2.*
//import kotlinx.android.synthetic.main.rating_fragment.*
//import kotlinx.android.synthetic.main.rating_info.*
import mg.com.filmmetre.R
import mg.com.filmmetre.databinding.RatingFragmentBinding
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.firebase.AdmobClass
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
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
    private var mAdView: AdView? = null

    private var _binding: RatingFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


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

        ratingInfo.lblImdbRating.text = getString(R.string.Imdb) + " " + getString(R.string.Rating)
        ratingInfo.lblImdbMetascore.text = getString(R.string.Imdb) + " " + getString(R.string.Metascore)
        ratingInfo.lblImdbRated.text = getString(R.string.Imdb) + " " + getString(R.string.Rated)
        ratingInfo.lblImdbVotes.text = getString(R.string.Imdb) + " " + getString(R.string.Votes)

        ratingInfo.lblTmdbPopularity.text = getString(R.string.Tmdb) + " " + getString(R.string.Popularity)
        ratingInfo.lblTmdbVoteAverage.text = getString(R.string.Tmdb) + " " + getString(R.string.Rating)
        ratingInfo.lblTmdbVoteCount.text = getString(R.string.Tmdb) + " " + getString(R.string.Votes)

        mAdView = AdmobClass().newBanner(requireView(), requireActivity())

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

        val id:String = arguments?.getString(ConstVariable.ID) ?: "0"
        val type:String = arguments?.getString(ConstVariable.TYPE) ?: ""

        when(type)
        {
            getString(R.string.Imdb) -> {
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
                if (it) {
                    include.visibility = View.GONE
                    binding.pgLoading.visibility = View.GONE
                } else {
                    binding.pgLoading.visibility = View.GONE
                }
            }
        })
    }

    private fun loadToolbox() {
        val type:String = arguments?.getString(ConstVariable.TYPE) ?: ""
        when(type)
        {
            getString(R.string.Imdb) -> LoadToalboxOnImdb()
            getString(R.string.Tmdb) -> LoadToalboxOnTmdb()
        }

    }

    private fun LoadToalboxOnTmdb() {

        val movieDetailTitle2 = binding.include.movieDetailTitle2
        val ratingInfo = binding.include.ratingInfo


        val ratingResult = viewModel.liveData.value
        val numberFormat = NumberFormat.getNumberInstance(Locale.US)
        ratingResult?.let {
            it.tmdbDetails?.let {
                movieDetailTitle2.tvTitle.text = it.title

                movieDetailTitle2.tvUpPosterDesc.text = DateTimeFunc.convertTrDate(it.release_date) + "(" + (it.original_language?.uppercase()?: "Unknown") + ")"
                movieDetailTitle2.tvDownPosterDesc.text = it.runtime.toString() + " "+ getString(R.string.Minute).lowercase()

                ratingInfo.tvTmdbPopularity.text = numberFormat.format(it.popularity)
                ratingInfo.tvTmdbVoteAverage.text = it.vote_average.toString()
                ratingInfo.tvTmdbVoteCount.text = numberFormat.format(it.vote_count)

                loadImage(TmdbLinked.GetImages(it.poster_path))

                viewModel.parseImdbDetails(
                    it.imdb_id ?: "", SharedPreferences().getImdbLanguage(
                        requireContext()
                    )
                )
            }

            it.imdbDetails?.data?.movies?.let {

                if (it.isNotEmpty()) {
                    ratingInfo.tvImdbMetascore.text = it.get(0).metascore
                    ratingInfo.tvImdbRated.text = it.get(0).rated
                    ratingInfo.tvImdbRating.text = it.get(0).rating
                    ratingInfo.tvImdbVotes.text = it.get(0).votes
                }


            }
        }


    }

    private fun LoadToalboxOnImdb() {
        val movieDetailTitle2 = binding.include.movieDetailTitle2
        val ratingInfo = binding.include.ratingInfo

        val ratingResult = viewModel.liveData.value
        val numberFormat = NumberFormat.getNumberInstance(Locale.US)
        ratingResult?.let {
            it.imdbDetails?.data?.movies?.let {
                if (it.isNotEmpty()) {
                    movieDetailTitle2.tvTitle.text = it.get(0).title
                    movieDetailTitle2.tvUpPosterDesc.text = it.get(0).year
                    movieDetailTitle2.tvDownPosterDesc.text = it.get(0).runtime

                    ratingInfo.tvImdbMetascore.text = it.get(0).metascore
                    ratingInfo.tvImdbRated.text = it.get(0).rated
                    ratingInfo.tvImdbRating.text = it.get(0).rating
                    ratingInfo.tvImdbVotes.text = it.get(0).votes

                    loadImage(it.get(0).urlPoster ?: "")

                    viewModel.parseTmdbFindDetails(
                        it.get(0).idIMDB ?: "0", SharedPreferences().getTmdbLanguage(
                            requireContext()
                        )
                    )
                }
            }

            it.tmdbFind?.movie_results?.let {
                if (it.isNotEmpty()) {
                    ratingInfo.tvTmdbPopularity.text = numberFormat.format(it.get(0).popularity)
                    ratingInfo.tvTmdbVoteAverage.text = it.get(0).vote_average.toString()
                    ratingInfo.tvTmdbVoteCount.text = numberFormat.format(it.get(0).vote_count)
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
        mAdView?.pause()
    }

    /** Called when returning to the activity  */
    override fun onResume() {
        super.onResume()
        mAdView?.resume()
    }

    /** Called before the activity is destroyed  */
    override fun onDestroy() {
        super.onDestroy()
        mAdView?.destroy()
    }
    // [END add_lifecycle_methods]
}

