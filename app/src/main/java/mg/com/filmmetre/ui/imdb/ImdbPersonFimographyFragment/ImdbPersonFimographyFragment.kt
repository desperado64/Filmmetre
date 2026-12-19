package mg.com.filmmetre.ui.imdb.ImdbPersonFimographyFragment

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
//import kotlinx.android.synthetic.main.imdb_person_fimography_fragment.*
//import kotlinx.android.synthetic.main.lst_recyclerview.*
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.SingListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.databinding.ImdbPersonFimographyFragmentBinding
import mg.com.filmmetre.model.imdb.names.Filmography
import mg.com.filmmetre.model.main.SingleList
import mg.com.filmmetre.ui.imdb.Activity.ImdbDetailsLeftActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.functions.SharedMethods

class ImdbPersonFimographyFragment : Fragment() {

    companion object {
        var mFilmography:List<Filmography> = arrayListOf()

        fun newInstance (filmography:List<Filmography>) : ImdbPersonFimographyFragment
        {
            mFilmography = filmography;
            return ImdbPersonFimographyFragment()
        }


    }

    private lateinit var viewModel: ImdbPersonFimographyViewModel
    private var _binding: ImdbPersonFimographyFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //return inflater.inflate(R.layout.imdb_person_fimography_fragment, container, false)
        _binding = ImdbPersonFimographyFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(ImdbPersonFimographyViewModel::class.java)

        val mDataList: RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin_2,mDataList)

        viewModel.parseFilmography(mFilmography)

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.include.root.visibility = View.GONE
            viewModel.parseFilmography(mFilmography)
            binding.swipeRefreshLayout.isRefreshing = false
        }

        observeLiveData()
    }

    private fun observeLiveData() {
        viewModel.liveData.observe(viewLifecycleOwner, Observer { it->it?.let {
            binding.include.root.visibility = View.VISIBLE
            loadList();
        }

        })

        viewModel.errMsg.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                view?.let { it1 -> Snackbar.make(it1,getString(R.string.SomethingWentWrong),
                    Snackbar.LENGTH_LONG).show() }
                binding.include.root.visibility = View.GONE
            }
        } })

        viewModel.isLoading.observe(viewLifecycleOwner, Observer { it->it?.let {
            if (it)
            {
                binding.include.root.visibility = View.GONE
                binding.pgLoading.visibility = View.GONE
            }else{
                binding.pgLoading.visibility = View.GONE
            }
        } })
    }

    private fun loadList() {
        val singleList = mutableListOf<SingleList>()
        val filmography = viewModel.liveData.value
        if (filmography != null) {
            for (item in filmography)
                singleList.add(SingleList(item.imdbid,item.title))

        }

        binding.include.datalist.adapter = SingListAdapter(singleList)
        binding.include.datalist.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                binding.include.datalist,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {

                        val bundle = Bundle();
                        bundle.putString(ConstVariable.ID, singleList[position].id)
                        val intent: Intent = Intent(requireActivity(), ImdbDetailsLeftActivity::class.java)
                        intent.putExtras(bundle)
                        requireActivity().startActivity(intent)

                        SharedMethods.showInterstitialAd(requireActivity())
                    }

                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null;
    }

}