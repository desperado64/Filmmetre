package mg.com.filmmetre.presentation.tmdb.TmdbMovieCreditsFragment

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
//import kotlinx.android.synthetic.main.lst_recyclerview.*
//import kotlinx.android.synthetic.main.tmdb_similar_fragment.*
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.tmdb.databinding.TmdbMovieCreditsFragmentBinding
import mg.com.filmmetre.domain.model.TmdbCastMember
import mg.com.filmmetre.domain.model.TmdbCrewMember
import mg.com.filmmetre.domain.model.TmdbImageUrl
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.tmdb.Activity.TmdbPersonActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences

class TmdbMovieCreditsFragment : Fragment() {

    companion object {
        fun newInstance(movieId:Int,type:String) : TmdbMovieCreditsFragment {
            val bundle = Bundle()
            bundle.putInt(ConstVariable.ID,movieId)
            bundle.putString(ConstVariable.TYPE,type)
            val args = TmdbMovieCreditsFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TmdbMovieCreditsViewModel

    private var _binding: TmdbMovieCreditsFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
//        return inflater.inflate(R.layout.tmdb_movie_credits_fragment, container, false)

        _binding = TmdbMovieCreditsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbMovieCreditsViewModel::class.java)

        val movieId:Int = this.arguments?.getInt(ConstVariable.ID) ?: 0

        val mDataList: RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin,mDataList)

        viewModel.parseCredits(movieId, SharedPreferences().getTmdbLanguage(requireContext()))
        loadList(mDataList)

        val include = binding.include.root

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parseCredits(movieId,SharedPreferences().getTmdbLanguage(requireContext()))
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()
    }

    private fun observeLiveData() {
        val include = binding.include.root

        viewModel.liveData.observe(viewLifecycleOwner, Observer { it->it?.let {
            include.visibility = View.VISIBLE
            loadList(binding.include.datalist);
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

    private fun loadList(mDataList: RecyclerView) {
        val type:String = this.arguments?.getString(ConstVariable.TYPE) ?: ""
        val credits = viewModel.liveData.value
        if (type.equals(ConstVariable.CAST))
            loadCast(mDataList,credits?.cast)

        if (type.equals(ConstVariable.CREW))
            loadCrew(mDataList,credits?.crew)
    }

    private fun loadCast(mDataList: RecyclerView, cast: List<TmdbCastMember>?) {
        val posterList = mutableListOf<PosterList>()

        if (cast!=null)
        {
            for (item in cast) {
                val link = TmdbImageUrl.build(item.profilePath)
                posterList.add(PosterList(item.id.toString(), item.character, link,item.knownForDepartment,item.name))
            }

            itemClick(mDataList,posterList)
        }
    }

    private fun itemClick(mDataList: RecyclerView, posterList: MutableList<PosterList>) {
        mDataList.adapter = PosterListAdapter(posterList)
        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {

                        val bundle = Bundle();
                        bundle.putString(ConstVariable.ID, posterList[position].id)
                        val intent: Intent = Intent(requireActivity(),TmdbPersonActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity().startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity())
                    }

                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )
    }

    private fun loadCrew(mDataList: RecyclerView, crew: List<TmdbCrewMember>?) {
        val posterList = mutableListOf<PosterList>()

        if (crew!=null)
        {
            for (item in crew) {
                val link = TmdbImageUrl.build(item.profilePath)
                posterList.add(PosterList(item.id.toString(), item.name, link,item.job,item.department))
            }

            itemClick(mDataList,posterList)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}
