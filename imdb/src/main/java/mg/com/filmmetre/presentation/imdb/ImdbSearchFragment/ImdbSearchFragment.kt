package mg.com.filmmetre.presentation.imdb.ImdbSearchFragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import mg.com.filmmetre.adapter.PosterListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.imdb.R
import mg.com.filmmetre.imdb.databinding.ImdbSearchFragmentBinding
import mg.com.filmmetre.presentation.imdb.Activity.ImdbDetailsLeftActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedPreferences

class ImdbSearchFragment : Fragment() {

    companion object {
        fun newInstance(title: String): ImdbSearchFragment {
            val fragment = ImdbSearchFragment()
            val bundle = Bundle()
            bundle.putString(ConstVariable.TITLE, title)
            fragment.arguments = bundle
            return fragment
        }
    }

    private lateinit var viewModel: ImdbSearchViewModel

    private var _binding: ImdbSearchFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ImdbSearchFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(ImdbSearchViewModel::class.java)

        val title: String = this.arguments?.getString(ConstVariable.TITLE) ?: ""
        viewModel.search(title, SharedPreferences().getImdbLanguage(requireContext()))

        val mDataList: RecyclerView = binding.lstRecyclerview.datalist
        InitializedRecycler.AutoFitGridLayoutManager(
            this.requireContext(),
            150,
            R.dimen.fab_margin,
            mDataList
        )

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, viewModel.liveData.value!![position].id)
                        val intent = Intent(requireActivity(), ImdbDetailsLeftActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity().startActivity(intent)
                    }

                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.pgLoading.visibility = View.VISIBLE
            mDataList.visibility = View.GONE
            viewModel.search(title, SharedPreferences().getImdbLanguage(requireContext()))
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData(mDataList)
    }

    private fun observeLiveData(mDataList: RecyclerView) {
        viewModel.liveData.observe(viewLifecycleOwner) { list ->
            mDataList.visibility = View.VISIBLE
            mDataList.adapter = PosterListAdapter(list)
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
