package mg.com.filmmetre.presentation.trakt.TraktFragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.trakt.R
import mg.com.filmmetre.adapter.TextListAdapter
import mg.com.filmmetre.adapter.functions.InitializedRecycler
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener
import mg.com.filmmetre.adapter.functions.RecyclerItemClickListener.OnItemClickListener
import mg.com.filmmetre.presentation.trakt.Activity.TraktPosterActivity
import mg.com.filmmetre.util.functions.ConstVariable


class TraktFragment : Fragment() {


    companion object {
        fun newInstance() = TraktFragment()
    }

    private lateinit var viewModel: TraktFragmentViewModel
    private var textListAdapter:TextListAdapter = TextListAdapter(mutableListOf())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.trakt_fragment, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(TraktFragmentViewModel::class.java)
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
                        val intent: Intent = Intent(activity, TraktPosterActivity::class.java)
                        intent.putExtras(bundle)
                        activity?.startActivity(intent)
                    }
                    override fun onLongItemClick(view: View, position: Int) {}
                })
        )
    }



}





