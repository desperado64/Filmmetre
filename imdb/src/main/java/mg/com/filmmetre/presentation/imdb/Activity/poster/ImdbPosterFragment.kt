package mg.com.filmmetre.presentation.imdb.Activity.poster

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import mg.com.filmmetre.imdb.R
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.imdb.databinding.ImdbPosterFragmentBinding
import mg.com.filmmetre.presentation.imdb.Activity.ImdbDetailsLeftActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods
import mg.com.filmmetre.util.functions.SharedPreferences

class ImdbPosterFragment : Fragment() {

    companion object {
        fun newInstance(position: Int?): ImdbPosterFragment {
            val fragment = ImdbPosterFragment()
            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION, position ?: 0)
            fragment.arguments = bundle
            return fragment
        }
    }

    private lateinit var viewModel: ImdbPosterViewModel

    private var _binding: ImdbPosterFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ImdbPosterFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(ImdbPosterViewModel::class.java)

        val position: Int = this.arguments?.getInt(ConstVariable.POSITION) ?: 0
        val mDataList: RecyclerView = binding.lstRecyclerview.datalist

        InitializedRecycler.AutoFitGridLayoutManager(
            this.requireContext(),
            150,
            R.dimen.fab_margin,
            mDataList
        )

        if (position !in 0..2) {
            Toast.makeText(requireContext(), R.string.imdb_unavailable_message, Toast.LENGTH_LONG).show()
        } else {
            loadList(position, mDataList)
        }

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            mDataList.visibility = View.GONE
            loadList(position, mDataList)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData(mDataList)

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {
                        val list = viewModel.liveData.value ?: return
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, list[position].id ?: "")
                        val intent = Intent(requireActivity(), ImdbDetailsLeftActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity().startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity())
                    }

                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )
    }

    private fun observeLiveData(mDataList: RecyclerView) {
        viewModel.liveData.observe(viewLifecycleOwner) { list ->
            if (!list.isNullOrEmpty()) {
                mDataList.visibility = View.VISIBLE
                mDataList.adapter = PosterListAdapter(list)
            }
        }

        viewModel.errMsg.observe(viewLifecycleOwner) { isError ->
            if (isError) {
                view?.let {
                    Snackbar.make(it, getString(R.string.SomethingWentWrong), Snackbar.LENGTH_LONG).show()
                }
                mDataList.visibility = View.GONE
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.pgLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                mDataList.visibility = View.GONE
            }
        }
    }

    private fun loadList(position: Int, mDataList: RecyclerView) {
        if (position !in 0..2) {
            Toast.makeText(requireContext(), R.string.imdb_unavailable_message, Toast.LENGTH_LONG).show()
            return
        }
        mDataList.visibility = View.GONE
        val lang = SharedPreferences().getImdbLanguage(requireContext())
        viewModel.loadPosters(position, lang)
    }
}
