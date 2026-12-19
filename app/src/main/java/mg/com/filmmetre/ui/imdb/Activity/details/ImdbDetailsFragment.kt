package mg.com.filmmetre.ui.imdb.Activity.details

import android.annotation.SuppressLint
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import android.os.Handler
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.lifecycle.Observer
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
//import kotlinx.android.synthetic.main.imdb_details_fragment.*
//import kotlinx.android.synthetic.main.imdb_movie_details.*
//import kotlinx.android.synthetic.main.imdb_other_info.*
//import kotlinx.android.synthetic.main.lbl_genres_lang_countries.*
//import kotlinx.android.synthetic.main.lbl_overview.*
//import kotlinx.android.synthetic.main.lst_recyclerview.*
//import kotlinx.android.synthetic.main.movie_detail_title.*
//import kotlinx.android.synthetic.main.tmdb_poster_fragment.pgLoading
//import kotlinx.android.synthetic.main.tmdb_poster_fragment.swipeRefreshLayout
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.databinding.ImdbDetailsFragmentBinding
import mg.com.filmmetre.model.imdb.movies.Details
import mg.com.filmmetre.ui.imdb.ImdbDetailsTabFragment.ImdbDetailsTabFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners
//import java.util.*


class ImdbDetailsFragment : Fragment() {

    companion object {
        fun newInstance(movieId:String) : ImdbDetailsFragment{
            val fragment = ImdbDetailsFragment()
            val bundle = Bundle()
            bundle.putString(ConstVariable.ID,movieId)
            fragment.arguments = bundle
            return fragment
        }
    }

    private lateinit var viewModel: ImdbDetailsViewModel

    private var _binding: ImdbDetailsFragmentBinding? = null
    // This property is only valid between onCreateView and
// onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
       // return inflater.inflate(R.layout.imdb_details_fragment, container, false)
        _binding = ImdbDetailsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }



    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(ImdbDetailsViewModel::class.java)

        val lstRecylerview = binding.include.lstRecyclerview
        InitializedRecycler.HorizontalLayoutManager(this.requireContext(),R.dimen.fab_margin_2,lstRecylerview.datalist)

        val movieId = this.arguments?.getString(ConstVariable.ID) ?: "0"
        viewModel.parseDetails(movieId,SharedPreferences().getImdbLanguage(requireContext()))
       // loadToolbox();

        val lblOverview = binding.include.lblOverview
        lblOverview.btnOverview.setOnClickListener(View.OnClickListener {
            lblOverview.tvOverview.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            );
        })



        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            binding.include.root.visibility = View.GONE
            viewModel.parseDetails(movieId,SharedPreferences().getImdbLanguage(requireContext()))
           // loadToolbox();
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()

    }

    private fun observeLiveData() {
        viewModel.liveData.observe(viewLifecycleOwner, Observer { it->it?.let {
            binding.include.root.visibility = View.VISIBLE
            loadToolbox();
        }

        })

        viewModel.errMsg.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                view?.let { it1 -> Snackbar.make(it1,getString(R.string.SomethingWentWrong),
                    Snackbar.LENGTH_LONG).show() }
                binding.include.root.visibility = View.GONE
            }
        } })

        viewModel.isLoading.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                binding.include.root.visibility = View.GONE
                binding.pgLoading.visibility = View.GONE
            }else{
                binding.pgLoading.visibility = View.GONE
            }
        } })
    }

    @SuppressLint("SetTextI18n")
    private fun loadToolbox() {
        val details: Details? = viewModel.liveData.value
        details?.let {
            it.data?.movies?.get(0)?.let {

                val movieDetailTitle = binding.include.movieDetailTitle
                val movieOtherInfo = binding.include.imdbOtherInfo
                val lblGenresLangCountries = binding.include.imdbOtherInfo.lblGenresLangCountries
                val lstRecylerview = binding.include.lstRecyclerview
                val lblOverview = binding.include.lblOverview


                movieDetailTitle.tvTitle.text = it.title
                movieDetailTitle.tvUpPosterDesc.text = it.year + " (" + it.rated + ")"
                movieDetailTitle.tvDownPosterDesc.text = it.runtime //+ " " + getString(R.string.Minute).toLowerCase(Locale.ROOT)
                movieDetailTitle.tvRating.text = it.rating
                movieDetailTitle.tvVote.text = it.votes
                movieOtherInfo.tvReleaseDate.text = it.releaseDate
                movieOtherInfo.tvMetascore.text = it.metascore
                lblOverview.tvOverview.text = it.plot

                val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
                glide.SetImageView(it.urlPoster,context,movieDetailTitle.ivPoster,5)

                val countries: String = it.countries?.joinToString(separator = "|"){ it } ?: getString(R.string.Unknown)
                lblGenresLangCountries.tvCountires.text = countries

                val lang: String = it.languages?.joinToString(separator = "|"){ it } ?: getString(R.string.Unknown)
                lblGenresLangCountries.tvLanguages.text = lang

                val genres: String = it.genres?.joinToString(separator = "|"){ it } ?: getString(R.string.Unknown)
                lblGenresLangCountries.tvGenres.text = genres

                binding.include.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener{
                    override fun onTabSelected(tab: TabLayout.Tab?) {
                        when(tab?.position)
                        {
                            0->SpecialFragmentMethods.replaceFragment(childFragmentManager, R.id.mainfragment, ImdbDetailsTabFragment.newInstance(tab.position,it.directors))

                            1->SpecialFragmentMethods.replaceFragment(childFragmentManager, R.id.mainfragment, ImdbDetailsTabFragment.newInstance(tab.position,it.writers))

                            2->SpecialFragmentMethods.replaceFragment(childFragmentManager, R.id.mainfragment, ImdbDetailsTabFragment.newInstance(tab.position,it.similarMovies))
                        }
                    }

                    override fun onTabUnselected(tab: TabLayout.Tab?) {

                    }

                    override fun onTabReselected(tab: TabLayout.Tab?) {

                    }

                })


                val handler = Handler(requireActivity().mainLooper)
                val run = Runnable {

                    //Oyuncu Listesini doldur.
                    viewModel.setCast(it.actors,lstRecylerview.datalist,context,requireActivity())

                    SpecialFragmentMethods.replaceFragment(childFragmentManager, R.id.mainfragment, ImdbDetailsTabFragment.newInstance(0,it.directors))

                }

                handler.postDelayed(run,1500)



            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}