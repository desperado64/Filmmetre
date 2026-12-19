package mg.com.filmmetre.ui.tmdb.Activity.poster

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
//import kotlinx.android.synthetic.main.tmdb_poster_fragment.*
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.databinding.TmdbPosterFragmentBinding
import mg.com.filmmetre.ui.tmdb.Activity.TmdbDetailsLeftActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences


class TmdbPosterFragment : Fragment() {


    companion object {
        fun newInstance(position: Int?):TmdbPosterFragment{
            val fragment = TmdbPosterFragment()
            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION,position!!)
            fragment.arguments = bundle
            return fragment
        }


    }

    private lateinit var viewModel: TmdbPosterViewModel

    private var _binding: TmdbPosterFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        return inflater.inflate(R.layout.tmdb_poster_fragment, container, false)
        _binding = TmdbPosterFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbPosterViewModel::class.java)

        val position:Int = this.arguments?.getInt(ConstVariable.POSITION) ?: 0

        val mDataList: RecyclerView = binding.lstRecyclerview.datalist //requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin,mDataList)

        loadList(position, mDataList)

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

                        SharedMethods.showInterstitialAd(requireActivity())
                    }

                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )


        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            mDataList.visibility = View.GONE
            loadList(position, mDataList)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData(mDataList)//observeLiveData(position,mDataList)

    }

    private fun observeLiveData(mDataList: RecyclerView) {
        viewModel.liveData.observe(viewLifecycleOwner, Observer { it->it?.let {
            mDataList.visibility = View.VISIBLE
            //loadList(position,mDataList)

            viewModel.liveData.value?.let { it1 -> viewModel.loadAdapter(it1,mDataList) }
        }

        })

        viewModel.errMsg.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                view?.let { it1 -> Snackbar.make(it1,getString(R.string.SomethingWentWrong),Snackbar.LENGTH_LONG).show() }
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

    private fun loadList(position: Int, mDataList: RecyclerView) {
        val lang = SharedPreferences().getTmdbLanguage(requireContext())
        when (position) {
            0 -> viewModel._NowPlaying(mDataList,lang)
            1 -> viewModel._UpComing(mDataList,lang)
            2 -> viewModel._Popular(mDataList,lang)
            3 -> viewModel._TopRating(mDataList,lang)
            else -> Toast.makeText(
                context,
                getString(R.string.SomethingWentWrong),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}