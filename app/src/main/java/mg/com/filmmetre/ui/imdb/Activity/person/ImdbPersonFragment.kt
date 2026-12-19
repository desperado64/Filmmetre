package mg.com.filmmetre.ui.imdb.Activity.person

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
//import kotlinx.android.synthetic.main.imdb_person_details.*
//import kotlinx.android.synthetic.main.imdb_person_fragment.include
//import kotlinx.android.synthetic.main.imdb_person_fragment.pgLoading
//import kotlinx.android.synthetic.main.imdb_person_fragment.swipeRefreshLayout
//import kotlinx.android.synthetic.main.imdb_person_info.*
//import kotlinx.android.synthetic.main.lbl_overview.*
//import kotlinx.android.synthetic.main.movie_detail_title_2.ivPoster
//import kotlinx.android.synthetic.main.movie_detail_title_2.tvDownPosterDesc
//import kotlinx.android.synthetic.main.movie_detail_title_2.tvTitle
//import kotlinx.android.synthetic.main.movie_detail_title_2.tvUpPosterDesc
import mg.com.filmmetre.R
import mg.com.filmmetre.databinding.ImdbPersonFragmentBinding
import mg.com.filmmetre.model.imdb.names.Name
import mg.com.filmmetre.model.imdb.names.Person
import mg.com.filmmetre.ui.imdb.ImdbPersonFimographyFragment.ImdbPersonFimographyFragment
import mg.com.filmmetre.util.functions.*
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners


class ImdbPersonFragment : Fragment() {

    companion object {
        fun newInstance(personId:String) : ImdbPersonFragment{
            val bundle = Bundle()
            bundle.putString(ConstVariable.ID,personId)
            val args = ImdbPersonFragment()
            args.arguments = bundle
            return args;
        }
    }

    private lateinit var viewModel: ImdbPersonViewModel

    private var _binding: ImdbPersonFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        return inflater.inflate(R.layout.imdb_person_fragment, container, false)

        _binding = ImdbPersonFragmentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(ImdbPersonViewModel::class.java)

        val personId = arguments?.getString(ConstVariable.ID) ?: "0"

        viewModel.parsePerson(personId,SharedPreferences().getImdbLanguage(requireContext()))

        val lblOverview = binding.include.lblOverview
        val include = binding.include.root;

        lblOverview.btnOverview.setOnClickListener(View.OnClickListener {
            lblOverview.tvOverview.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            );
        })

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parsePerson(personId,SharedPreferences().getImdbLanguage(requireContext()))
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()
    }

    private fun observeLiveData() {
        val include = binding.include.root;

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
        val movieDetailTitle2 = binding.include.movieDetailTitle2
        val imdbPersonInfo = binding.include.imdbPersonInfo
        val lblOverview = binding.include.lblOverview
        val tabLayout = binding.include.tabLayout;

        val person: Person? = viewModel.liveData.value
        person?.let {
            val item = it.data?.names?.get(0)
            movieDetailTitle2.tvTitle.text = item?.name;

            movieDetailTitle2.tvUpPosterDesc.text =  item?.dateOfBirth?.let { it1 -> StringFormat.convertPointDate(it1) } ?: getString(R.string.Unknown)
            movieDetailTitle2.tvDownPosterDesc.text = item?.dateOfDead?.let { it1 -> StringFormat.convertPointDate(it1) } ?: "-"

            val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
            glide.SetImageView(item?.urlPhoto,this.requireContext(),movieDetailTitle2.ivPoster,5)

            lblOverview.tvOverview.text = item?.bio
            imdbPersonInfo.tvHeight.text = item?.height
            imdbPersonInfo.tvDepartment.text = item?.actorActress
            imdbPersonInfo.tvUniqueName.text = item?.uniqueName

            imdbPersonInfo.tvPlaceOfBirth.text = item?.placeOfBirth
            imdbPersonInfo.tvPlaceOfDead.text = item?.dateOfDead

            if (item?.alternateNames!=null) {
                val alsoKnownAs: String = item.alternateNames?.joinToString(separator = "|"){ it } ?: ""
                imdbPersonInfo.tvAlsoKnownAs.text = alsoKnownAs
            }

            if (item?.nicknames!=null) {
                val nickname: String = item.nicknames?.joinToString(separator = "|"){ it } ?: ""
                imdbPersonInfo.tvNickNames.text = nickname
            }

            if (item?.filmographies !=null) {
                for ((index,value) in item.filmographies!!.withIndex())
                {
                    value.section?.let { it1 -> TabLayoutFunc.addTablayout(tabLayout,index, it1) }
                }

                selectFilmography(item,0)

                tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener
                {
                    override fun onTabSelected(tab: TabLayout.Tab?) {
                        if (tab != null) {
                            selectFilmography(item,tab.position)
                        }
                    }

                    override fun onTabUnselected(tab: TabLayout.Tab?) {

                    }

                    override fun onTabReselected(tab: TabLayout.Tab?) {

                    }

                })

            }


        }
    }

    private fun selectFilmography(item: Name,positin:Int) {
        val filmography = item.filmographies!![positin].filmography
        filmography?.let {
            SpecialFragmentMethods.replaceFragment(
                childFragmentManager,
                R.id.mainfragment,
                ImdbPersonFimographyFragment.newInstance(it)
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
    

}