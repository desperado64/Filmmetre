package mg.com.filmmetre.presentation.mutual.LicenceFragment

import android.content.Intent
import android.net.Uri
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

class LicenceFragment : Fragment() {

    companion object {
        fun newInstance() = LicenceFragment()
    }

    private lateinit var viewModel: LicenceViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.licence_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(LicenceViewModel::class.java)

        requireActivity().title = getString(R.string.licence_information)

        val mDataList = view.findViewById<RecyclerView>(R.id.datalist)
        mDataList.layoutManager = LinearLayoutManager(requireContext())
        mDataList.adapter = CollapseTextAdapter(viewModel.getList(requireContext()))

        val openTmdb = View.OnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.tmdb_website))))
        }
        view.findViewById<View>(R.id.tmdbAttribution).setOnClickListener(openTmdb)
        view.findViewById<View>(R.id.tvTmdbLink).setOnClickListener(openTmdb)

        val fab = view.findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
