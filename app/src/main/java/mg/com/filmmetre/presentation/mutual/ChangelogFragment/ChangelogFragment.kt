package mg.com.filmmetre.presentation.mutual.ChangelogFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import mg.com.filmmetre.R
import mg.com.filmmetre.adapter.CollapseTextAdapter

class ChangelogFragment : Fragment() {

    companion object {
        fun newInstance() = ChangelogFragment()
    }

    private lateinit var viewModel: ChangelogViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.recyclerview_fab, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(ChangelogViewModel::class.java)

        requireActivity().title = getString(R.string.changelog)

        val mDataList = view.findViewById<RecyclerView>(R.id.datalist)
        mDataList.layoutManager = LinearLayoutManager(requireContext())
        mDataList.adapter = CollapseTextAdapter(viewModel.getList(requireContext()))

        val fab = view.findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
