package mg.com.filmmetre.presentation.tmdb.TmdbSearchFragment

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
//import kotlinx.android.synthetic.main.tmdb_search_fragment.pgLoading
//import kotlinx.android.synthetic.main.tmdb_search_fragment.swipeRefreshLayout
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.tmdb.databinding.TmdbSearchFragmentBinding
import mg.com.filmmetre.presentation.tmdb.Activity.TmdbDetailsLeftActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences

class TmdbSearchFragment : Fragment() {

    companion object {
        fun newInstance(title: String) : TmdbSearchFragment{
            val fragment = TmdbSearchFragment()
            val bundle = Bundle()
            bundle.putString(ConstVariable.TITLE,title)
            fragment.arguments = bundle
            return fragment
        }
    }

    private lateinit var viewModel: TmdbSearchViewModel

    private var _binding: TmdbSearchFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
//        return inflater.inflate(R.layout.tmdb_search_fragment, container, false)

        _binding = TmdbSearchFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbSearchViewModel::class.java)

        val title:String = this.arguments?.getString(ConstVariable.TITLE) ?: ""
        viewModel.Search(title, SharedPreferences().getTmdbLanguage(requireContext()))

        val mDataList: RecyclerView = binding.lstRecyclerview.datalist // requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin,mDataList)

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {

                        val bundle = Bundle();
                        bundle.putString(ConstVariable.ID, viewModel.liveData.value!![position].id)
                        val intent: Intent = Intent(requireActivity(), TmdbDetailsLeftActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity().startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity())
                    }

                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )


        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            mDataList.visibility = View.GONE
            viewModel.Search(title,SharedPreferences().getTmdbLanguage(requireContext()))
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData(mDataList)
    }

    private fun observeLiveData(mDataList: RecyclerView) {
        viewModel.liveData.observe(viewLifecycleOwner, Observer { it->it?.let {
            mDataList.visibility = View.VISIBLE
            loadList(mDataList)
        }

        })

        viewModel.errMsg.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                view?.let { it1 -> Snackbar.make(it1,getString(R.string.SomethingWentWrong),
                    Snackbar.LENGTH_LONG).show() }
                mDataList.visibility = View.GONE
            }
        } })

        viewModel.isLoading.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                mDataList.visibility = View.GONE
                binding.pgLoading.visibility = View.GONE
            }else{
                binding.pgLoading.visibility = View.GONE
            }
        } })
    }

    private fun loadList(mDataList: RecyclerView) {

        mDataList.adapter = viewModel.liveData.value?.let { PosterListAdapter(it) }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}
