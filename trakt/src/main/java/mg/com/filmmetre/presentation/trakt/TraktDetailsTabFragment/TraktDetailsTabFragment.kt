package mg.com.filmmetre.presentation.trakt.TraktDetailsTabFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.domain.model.TraktPersonRef
import mg.com.filmmetre.util.functions.ConstVariable

class TraktDetailsTabFragment : Fragment() {

    companion object {

        var directors: List<TraktPersonRef> = arrayListOf()
        var writers: List<TraktPersonRef> = arrayListOf()
        var similarmovies: List<TraktPersonRef> = arrayListOf()

        fun newInstanceDirectors(position: Int, directors: List<TraktPersonRef>?): TraktDetailsTabFragment {
            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION, position)
            if (directors != null) {
                Companion.directors = directors
            }
            val args = TraktDetailsTabFragment()
            args.arguments = bundle
            return args
        }

        fun newInstanceWriters(position: Int, writers: List<TraktPersonRef>?): TraktDetailsTabFragment {
            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION, position)
            if (writers != null) {
                Companion.writers = writers
            }
            val args = TraktDetailsTabFragment()
            args.arguments = bundle
            return args
        }

        fun newInstanceSimilar(position: Int, movie: List<TraktPersonRef>?): TraktDetailsTabFragment {
            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION, position)
            if (movie != null) {
                similarmovies = movie
            }
            val args = TraktDetailsTabFragment()
            args.arguments = bundle
            return args
        }
    }

    private lateinit var viewModel: TraktDetailsTabViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.lst_recyclerview, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        viewModel = ViewModelProvider(this).get(TraktDetailsTabViewModel::class.java)

        val mDataList: RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(
            this.requireContext(),
            150,
            R.dimen.fab_margin_2,
            mDataList
        )

        val position = arguments?.getInt(ConstVariable.POSITION) ?: 0

        when (position) {
            0 -> viewModel.getDirector(mDataList, directors, requireActivity())
            1 -> viewModel.getWriter(mDataList, writers, requireActivity())
            2 -> viewModel.getSimilarMovies(mDataList, similarmovies, requireActivity())
        }
    }
}
