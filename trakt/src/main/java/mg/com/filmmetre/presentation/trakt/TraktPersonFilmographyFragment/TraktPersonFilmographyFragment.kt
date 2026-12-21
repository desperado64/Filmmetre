package mg.com.filmmetre.presentation.trakt.TraktPersonFilmographyFragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.adapter.SingListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.domain.model.TraktFilmographyItem
import mg.com.filmmetre.trakt.databinding.TraktPersonFilmographyFragmentBinding
import mg.com.filmmetre.model.main.SingleList
import mg.com.filmmetre.presentation.trakt.Activity.TraktDetailsLeftActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods

class TraktPersonFilmographyFragment : Fragment() {

    companion object {
        var mFilmography: List<TraktFilmographyItem> = arrayListOf()

        fun newInstance(filmography: List<TraktFilmographyItem>): TraktPersonFilmographyFragment {
            mFilmography = filmography
            return TraktPersonFilmographyFragment()
        }
    }

    private lateinit var viewModel: TraktPersonFilmographyViewModel
    private var _binding: TraktPersonFilmographyFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = TraktPersonFilmographyFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TraktPersonFilmographyViewModel::class.java)

        val mDataList: RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(
            this.requireContext(),
            150,
            R.dimen.fab_margin_2,
            mDataList
        )

        viewModel.parseFilmography(mFilmography)

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.include.root.visibility = View.GONE
            viewModel.parseFilmography(mFilmography)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()
    }

    private fun observeLiveData() {
        viewModel.liveData.observe(viewLifecycleOwner) { filmography ->
            if (filmography != null) {
                binding.include.root.visibility = View.VISIBLE
                loadList(filmography)
            }
        }

        viewModel.errMsg.observe(viewLifecycleOwner) { isError ->
            if (isError) {
                view?.let {
                    Snackbar.make(it, getString(R.string.SomethingWentWrong), Snackbar.LENGTH_LONG).show()
                }
                binding.include.root.visibility = View.GONE
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.pgLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                binding.include.root.visibility = View.GONE
            }
        }
    }

    private fun loadList(filmography: List<TraktFilmographyItem>) {
        val singleList = mutableListOf<SingleList>()
        for (item in filmography) {
            singleList.add(SingleList(item.id, item.title))
        }

        binding.include.datalist.adapter = SingListAdapter(singleList)
        binding.include.datalist.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                binding.include.datalist,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {
                        val bundle = Bundle()
                        bundle.putString(ConstVariable.ID, singleList[position].id)
                        val intent = Intent(requireActivity(), TraktDetailsLeftActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity().startActivity(intent)

                        // Ads disabled: SharedMethods.showInterstitialAd(requireActivity())
                    }

                    override fun onLongItemClick(view: View, position: Int) {
                    }
                })
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
