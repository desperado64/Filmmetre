package mg.com.filmmetre.ui.imdb.ImdbFragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.internal.LinkedTreeMap
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.TextListAdapter
import mg.com.filmmetre.adapter.functions.AutoFitGridLayoutManager
import mg.com.filmmetre.adapter.functions.GridItemDecoration
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener.OnItemClickListener
import mg.com.filmmetre.model.imdb.movies.*
import mg.com.filmmetre.modul.imdb.ImdbLinked
import mg.com.filmmetre.ui.imdb.Activity.ImdbPosterActivity
import mg.com.filmmetre.ui.tmdb.Activity.TmdbPosterActivity
import mg.com.filmmetre.util.functions.ConstVariable
import mg.com.filmmetre.util.retrofit.IRImdbService
import mg.com.filmmetre.util.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class ImdbFragment : Fragment() {


    companion object {
        fun newInstance() = ImdbFragment()
    }

    private lateinit var viewModel: ImdbFragmentViewModel
    private var textListAdapter:TextListAdapter = TextListAdapter(mutableListOf())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.imdb_fragment, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(ImdbFragmentViewModel::class.java)
        // TODO: Use the ViewModel

        val mDataList:RecyclerView = requireView().findViewById(R.id.datalist)
        InitializedRecycler.AutoFitGridLayoutManager(this.requireContext(),150,R.dimen.fab_margin,mDataList)

        textListAdapter = TextListAdapter(viewModel.createList(this.requireContext()))
        mDataList.adapter = textListAdapter;

        mDataList.addOnItemTouchListener(
            RecyclerItemClickListener(
                context,
                mDataList,
                object : OnItemClickListener {
                    override fun onItemClick(view: View, position: Int)
                    {
                        val bundle = Bundle();
                        bundle.putInt(ConstVariable.POSITION,position)
                        val intent: Intent = Intent(activity, ImdbPosterActivity::class.java)
                        intent.putExtras(bundle)
                        activity?.startActivity(intent)
                    }
                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )
    }



}





