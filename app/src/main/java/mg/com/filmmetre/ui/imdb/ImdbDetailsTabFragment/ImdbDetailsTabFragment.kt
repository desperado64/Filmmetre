package mg.com.filmmetre.ui.imdb.ImdbDetailsTabFragment

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.model.imdb.movies.*
import mg.com.filmmetre.util.functions.ConstVariable

class ImdbDetailsTabFragment : Fragment() {

    companion object {

        var directors:List<Director> = arrayListOf()
        var writers:List<Writer> = arrayListOf()
        var similarmovies:List<SimilarMovies> = arrayListOf()

        @JvmName("newInstance1")
        fun newInstance(position:Int, director:List<Director>?): ImdbDetailsTabFragment{

            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION,position)
            if (director != null) {
                directors = director
            }
            val args = ImdbDetailsTabFragment()
            args.arguments = bundle
            return args
        }

        @JvmName("newInstance2")
        fun newInstance(position:Int, writer:List<Writer>?): ImdbDetailsTabFragment{

            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION,position)
            if (writer != null) {
                writers = writer
            }

            val args = ImdbDetailsTabFragment()
            args.arguments = bundle
            return args
        }

        @JvmName("newInstance3")
        fun newInstance(position:Int,movie:List<SimilarMovies>?): ImdbDetailsTabFragment{

            val bundle = Bundle()
            bundle.putInt(ConstVariable.POSITION,position)
            if (movie != null) {
                similarmovies = movie
            }
            val args = ImdbDetailsTabFragment()
            args.arguments = bundle
            return args
        }

    }

    private lateinit var viewModel: ImdbDetailsTabViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.lst_recyclerview, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        viewModel = ViewModelProvider(this).get(ImdbDetailsTabViewModel::class.java)

        val mDataList: RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin_2,mDataList)


        val position = arguments?.getInt(ConstVariable.POSITION) ?: 0

        when(position)
        {
            0 -> viewModel.getDirector(mDataList, directors,requireActivity())
            1 -> viewModel.getWriter(mDataList, writers,requireActivity())
            2 -> viewModel.getSimilarMovies(mDataList, similarmovies,requireActivity())
        }

    }



}