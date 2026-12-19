package mg.com.filmmetre.ui.tmdb.Activity.person

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.lifecycle.Observer
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
//import kotlinx.android.synthetic.main.imdb_movie_details.*
//import kotlinx.android.synthetic.main.lbl_overview.*
//import kotlinx.android.synthetic.main.movie_detail_title.*
//import kotlinx.android.synthetic.main.tmdb_person_fragment.*
//import kotlinx.android.synthetic.main.tmdb_person_info.*
import mg.com.filmmetre.R
import mg.com.filmmetre.databinding.TmdbPersonFragmentBinding
import mg.com.filmmetre.model.tmdb.people.Details
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.ui.tmdb.TmdbPeopleCreditsFragment.TmdbPeopleCreditsFragment
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.functions.SpecialFragmentMethods
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners
import mg.com.filmmetre.util.joda.DateTimeFunc
import java.text.NumberFormat
import java.util.*


class TmdbPersonFragment : Fragment() {

    companion object {
        fun newInstance(personId: Int) : TmdbPersonFragment{
            val bundle = Bundle();
            bundle.putInt(ConstVariable.ID,personId)
            val args = TmdbPersonFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TmdbPersonViewModel

    private var _binding: TmdbPersonFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        return inflater.inflate(R.layout.tmdb_person_fragment, container, false)
        _binding = TmdbPersonFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbPersonViewModel::class.java)

        val lblOverview = binding.include.lblOverview
        val include = binding.include.root

        val personId = arguments?.getInt(ConstVariable.ID) ?: 0
        viewModel.parsePerson(personId, SharedPreferences().getTmdbLanguage(requireContext()))

        lblOverview.btnOverview.setOnClickListener(View.OnClickListener {
            lblOverview.tvOverview.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            );
        })

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parsePerson(personId,SharedPreferences().getTmdbLanguage(requireContext()))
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
        val details: Details? = viewModel.liveData.value
        val numberFormat = NumberFormat.getNumberInstance(Locale.US)
        val personId = arguments?.getInt(ConstVariable.ID) ?: 0

        val movieDetailTitle = binding.include.movieDetailTitle
        val tmdbPersonInfo = binding.include.tmdbPersonInfo
        val lblOverview = binding.include.lblOverview

        details.let {
            movieDetailTitle.tvTitle.text = it!!.name

            movieDetailTitle.tvUpPosterDesc.text =  DateTimeFunc.convertTrDate(it.birthday) ?: getString(R.string.Unknown)
            movieDetailTitle.tvDownPosterDesc.text = DateTimeFunc.convertTrDate(it.deathday) ?: "-"
            movieDetailTitle.tvRating.text = getGender(it.gender).substring(0,1)
            movieDetailTitle.tvVoteTitle.text = getString(R.string.Popularity)
            movieDetailTitle.tvVote.text = numberFormat.format(it.popularity)

            val ivPoster = movieDetailTitle.ivPoster
            val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
            glide.SetImageView(TmdbLinked.GetImages(it.profile_path),this.requireContext(),ivPoster,5)

            lblOverview.tvOverview.text = it.biography
            tmdbPersonInfo.tvDepartment.text = it.known_for_department
            tmdbPersonInfo.tvPlaceOfBirth.text = it.place_of_birth

            val alsoKnownAs: String = it.also_known_as.joinToString(separator = "|"){ it }
            tmdbPersonInfo.tvAlsoKnownAs.text = alsoKnownAs

            binding.include.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener{
                override fun onTabSelected(tab: TabLayout.Tab?) {
                   when(tab?.position){
                       0->SpecialFragmentMethods.replaceFragment(childFragmentManager,R.id.mainfragment,TmdbPeopleCreditsFragment.newInstance(personId,ConstVariable.CAST))
                       1->SpecialFragmentMethods.replaceFragment(childFragmentManager,R.id.mainfragment,TmdbPeopleCreditsFragment.newInstance(personId,ConstVariable.CREW))
                   }
                }

                override fun onTabUnselected(tab: TabLayout.Tab?) {

                }

                override fun onTabReselected(tab: TabLayout.Tab?) {

                }

            })

            SpecialFragmentMethods.replaceFragment(childFragmentManager,R.id.mainfragment,TmdbPeopleCreditsFragment.newInstance(personId,ConstVariable.CAST))

        }

    }

    private fun getGender(genderId:Int) : String
    {
        when(genderId)
        {
            1-> return getString(R.string.Female)
            2-> return getString(R.string.Male)
            else -> return getString(R.string.Unknown)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}