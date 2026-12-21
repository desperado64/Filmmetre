package mg.com.filmmetre.presentation.tmdb.Activity.details

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.lifecycle.Observer
import com.google.android.material.snackbar.Snackbar
//import kotlinx.android.synthetic.main.imdb_details_fragment.*
//import kotlinx.android.synthetic.main.imdb_movie_details.*
//import kotlinx.android.synthetic.main.lbl_genres_lang_countries.*
//import kotlinx.android.synthetic.main.lbl_overview.*
//import kotlinx.android.synthetic.main.lst_recyclerview.*
//import kotlinx.android.synthetic.main.movie_detail_title.*
//import kotlinx.android.synthetic.main.tmdb_other_info.*
//import kotlinx.android.synthetic.main.tmdb_poster_fragment.pgLoading
//import kotlinx.android.synthetic.main.tmdb_poster_fragment.swipeRefreshLayout
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.adapter.PosterLiteAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.tmdb.databinding.TmdbDetailsFragmentBinding
import mg.com.filmmetre.domain.model.TmdbImageUrl
import mg.com.filmmetre.domain.model.TmdbMovieDetails
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.StringFormat
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners
import mg.com.filmmetre.util.joda.DateTimeFunc
import java.text.NumberFormat
import java.util.*


class TmdbDetailsFragment : Fragment() {

    companion object {
        fun newInstance(movieId: Int) : TmdbDetailsFragment
        {
            val bundle = Bundle()
            bundle.putInt(ConstVariable.ID,movieId)
            val args = TmdbDetailsFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TmdbDetailsViewModel
    private var _binding: TmdbDetailsFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        return inflater.inflate(R.layout.tmdb_details_fragment, container, false)
        _binding = TmdbDetailsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbDetailsViewModel::class.java)

        InitializedRecycler.HorizontalLayoutManager(this.requireContext(),R.dimen.fab_margin_2,binding.include.lstRecyclerview.datalist)

        val movieId:Int = this.arguments?.getInt(ConstVariable.ID) ?: 0
        viewModel.parseDetails(movieId, SharedPreferences().getTmdbLanguage(requireContext()))

        val include = binding.include.root
        val lblOverview = binding.include.lblOverview

        lblOverview.btnOverview.setOnClickListener(View.OnClickListener {
            lblOverview.tvOverview.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            );
        })

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parseDetails(
                movieId,
                SharedPreferences().getTmdbLanguage(requireContext()),
                true
            )
            binding.swipeRefreshLayout.isRefreshing = false
        }



        observeLiveData()

    }

    private fun observeLiveData() {
        val include = binding.include.root

        viewModel.liveData.observe(viewLifecycleOwner, Observer { it->it?.let {
            include.visibility = View.VISIBLE
            loadToolbox();
        }

        })

        viewModel.errMsg.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                view?.let { it1 -> Snackbar.make(it1,getString(R.string.SomethingWentWrong),
                    Snackbar.LENGTH_LONG).show() }
                include.visibility = View.GONE
            }
        } })

        viewModel.isLoading.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                include.visibility = View.GONE
                binding.pgLoading.visibility = View.GONE
            }else{
                binding.pgLoading.visibility = View.GONE
            }
        } })
    }

    private fun loadToolbox() {
        val details: TmdbMovieDetails? = viewModel.liveData.value
        val companiesList = mutableListOf<PosterList>()
        val money = NumberFormat.getCurrencyInstance(Locale.US)
        val numberFormat = NumberFormat.getNumberInstance(Locale.US)

        val movieDetailTitle = binding.include.movieDetailTitle
        val lblOverview = binding.include.lblOverview
        val tmdbOtherInfo = binding.include.tmdbOtherInfo
        val lblGenresLangCountries = tmdbOtherInfo.lblGenresLangCountries
        val datalist =  binding.include.lstRecyclerview.datalist

        details?.let {
            movieDetailTitle.tvTitle.text = it.title

            movieDetailTitle.tvUpPosterDesc.text =
                (it.releaseDate?.takeIf { date -> date.isNotBlank() }
                    ?.let { date -> DateTimeFunc.convertTrDate(date) } ?: "")
                    .plus("(" + (it.originalLanguage?.uppercase() ?: "Unknown") + ")")
            movieDetailTitle.tvDownPosterDesc.text = it.runtime?.toString().orEmpty() + " "+ getString(R.string.Minute).lowercase()
            movieDetailTitle.tvRating.text = StringFormat.formatRating(it.voteAverage)
            movieDetailTitle.tvVote.text = numberFormat.format(it.voteCount)

            val ivPoster = movieDetailTitle.ivPoster
            val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
            glide.SetImageView(TmdbImageUrl.build(it.posterPath),this.requireContext(),ivPoster,5)

            tmdbOtherInfo.tvBudget.text = money.format(it.budget)
            tmdbOtherInfo.tvRevenue.text =  money.format(it.revenue)
            tmdbOtherInfo.tvPopularity.text = numberFormat.format(it.popularity)

            lblOverview.tvOverview.text = it.overview

            val countries: String = it.productionCountries.joinToString(separator = "|"){ country -> country.name ?: "" }
            lblGenresLangCountries.tvCountires.text = countries

            val lang: String = it.spokenLanguages.joinToString(separator = "|"){ language -> language.name ?: "" }
            lblGenresLangCountries.tvLanguages.text = lang

            val genres: String = it.genres.joinToString(separator = "|"){ genre -> genre.name ?: "" }
            lblGenresLangCountries.tvGenres.text = genres

            for (item in it.productionCompanies)
            {
                companiesList.add(
                    PosterList(
                        item.id.toString(),
                        item.name,
                        item.logoUrl,
                        "0",
                        item.originCountry
                    )
                )
            }

           datalist.adapter = PosterLiteAdapter(companiesList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }



}
