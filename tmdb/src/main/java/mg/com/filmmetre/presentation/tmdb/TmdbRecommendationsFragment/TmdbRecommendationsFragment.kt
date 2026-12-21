package mg.com.filmmetre.presentation.tmdb.TmdbRecommendationsFragment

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
import mg.com.filmmetre.tmdb.databinding.TmdbRecommendationsFragmentBinding
import mg.com.filmmetre.domain.model.TmdbImageUrl
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.presentation.tmdb.Activity.TmdbDetailsLeftActivity
import mg.com.filmmetre.presentation.tmdb.Activity.TmdbDetailsRightActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences

class TmdbRecommendationsFragment : Fragment() {

    companion object {
        fun newInstance(movieId:Int) : TmdbRecommendationsFragment{
            val bundle = Bundle()
            bundle.putInt(ConstVariable.ID,movieId)
            val args = TmdbRecommendationsFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TmdbRecommendationsViewModel

    private var _binding: TmdbRecommendationsFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
//        return inflater.inflate(R.layout.tmdb_recommendations_fragment, container, false)

        _binding = TmdbRecommendationsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbRecommendationsViewModel::class.java)

        val movieId:Int = this.arguments?.getInt(ConstVariable.ID) ?: 0

        val mDataList: RecyclerView = binding.include.datalist // requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin,mDataList)

        viewModel.parseRecommendations(movieId, SharedPreferences().getTmdbLanguage(requireContext()))
        loadList(mDataList)

        val include = binding.include.root

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parseRecommendations(movieId,SharedPreferences().getTmdbLanguage(requireContext()))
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
        val recommendations = viewModel.liveData.value
        val posterList = mutableListOf<PosterList>()
        if (recommendations!=null)
        {
            for (item in recommendations) {
                val link = TmdbImageUrl.build(item.posterPath)
                posterList.add(PosterList(item.id.toString(), item.title, link,item.voteAverage.toString(),item.originalTitle))
            }

            mDataList.adapter = PosterListAdapter(posterList)

            mDataList.addOnItemTouchListener(
                RecyclerItemClickListener(
                    context,
                    mDataList,
                    object : RecyclerItemClickListener.OnItemClickListener {
                        override fun onItemClick(view: View, position: Int) {

                            val bundle = Bundle();
                            bundle.putString(ConstVariable.ID, posterList[position].id)
                            var intent: Intent? = null;
                            if (requireActivity().javaClass == TmdbDetailsLeftActivity::class.java)
                                intent = Intent(requireActivity(), TmdbDetailsRightActivity::class.java)
                            else
                                intent = Intent(requireActivity(), TmdbDetailsLeftActivity::class.java)
                            intent.putExtras(bundle)
                            requireActivity().startActivity(intent)

                            // Ads disabled: SharedMethods.showInterstitialAd(requireActivity())
                        }

                        override fun onLongItemClick(view: View, position: Int) {}
                    })
            )
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}
