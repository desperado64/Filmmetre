package mg.com.filmmetre.ui.tmdb.TmdbReviewsFragmnent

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
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.ReviewsListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.databinding.TmdbReviewsFragmentBinding
import mg.com.filmmetre.model.main.ReviewsList
import mg.com.filmmetre.modul.tmdb.TmdbLinked
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences
import mg.com.filmmetre.util.joda.DateTimeFunc

class TmdbReviewsFragment : Fragment() {

    companion object {
        fun newInstance(movieId:Int) : TmdbReviewsFragment{
            val bundle = Bundle()
            bundle.putInt(ConstVariable.ID,movieId)
            val args = TmdbReviewsFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TmdbReviewsViewModel

    private var _binding: TmdbReviewsFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
//        return inflater.inflate(R.layout.tmdb_reviews_fragment, container, false)

        _binding = TmdbReviewsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbReviewsViewModel::class.java)

        val movieId:Int = this.arguments?.getInt(ConstVariable.ID) ?: 0

        val mDataList: RecyclerView = binding.include.datalist // requireView().findViewById(R.id.datalist)
        InitializedRecycler.VerticalLayoutManager(this.requireContext(),R.dimen.fab_margin,mDataList)

        viewModel.parseReviews(movieId, SharedPreferences().getTmdbLanguage(requireContext()))
        loadList(mDataList)

        val include = binding.include.root

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            include.visibility = View.GONE
            viewModel.parseReviews(movieId,SharedPreferences().getTmdbLanguage(requireContext()))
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
        val reviews = viewModel.liveData.value
        val reviewsList = mutableListOf<ReviewsList>()
        if (reviews!=null)
        {
            for (item in reviews.results!!) {
                val path = item.author_details?.avatar_path
                val link = TmdbLinked.GetImages(path)
                val rating = item.author_details?.rating.toString() ?: ""
                val date = DateTimeFunc.convertTrDate(item.updated_at)
                reviewsList.add(ReviewsList(item.id,item.author,link,rating,item.content,item.created_at,date))
            }

            mDataList.adapter = ReviewsListAdapter(reviewsList)
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}