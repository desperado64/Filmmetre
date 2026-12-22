package mg.com.filmmetre.presentation.tmdb.TmdbFragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.tmdb.R
import mg.com.filmmetre.adapter.TextListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener

import mg.com.filmmetre.presentation.tmdb.Activity.TmdbPosterActivity
import mg.com.filmmetre.util.functions.ConstVariable



class TmdbFragment : Fragment() {

    companion object {
        fun newInstance() = TmdbFragment()
    }

    private lateinit var viewModel: TmdbViewModel
    private var textListAdapter: TextListAdapter = TextListAdapter(mutableListOf())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.tmdb_fragment, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TmdbViewModel::class.java)
        // TODO: Use the ViewModel

        val mDataList:RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin,mDataList)

        textListAdapter = TextListAdapter(viewModel.createList(this.requireContext()));
        mDataList.adapter = textListAdapter;

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : RecyclerItemClickListener.OnItemClickListener {
                    override fun onItemClick(view: View, position: Int) {
                            val bundle = Bundle();
                            bundle.putInt(ConstVariable.POSITION,position)
                            val intent: Intent = Intent(activity,TmdbPosterActivity::class.java)
                            intent.putExtras(bundle)
                            activity?.startActivity(intent)
                    }
                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )
    }

}
