package mg.com.filmmetre.adapter.functions

import android.content.Context
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.common.R

object InitializedRecycler {

    fun AutoFitGridLayoutManager(context: Context,columnWidth:Int,dimens:Int,recyclerView: RecyclerView)
    {
        recyclerView.setHasFixedSize(true)

        recyclerView.layoutManager = AutoFitGridLayoutManager(context, columnWidth)

        // Grid item spacing
        val itemDecoration =
            GridItemDecoration(context, dimens) // R.dimen.grid_item_spacing is 2dp
        recyclerView.addItemDecoration(itemDecoration)
    }

    fun HorizontalLayoutManager(context: Context,dimens: Int,recyclerView: RecyclerView)
    {
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false);

        // Grid item spacing
        val itemDecoration =
            GridItemDecoration(context, dimens) // R.dimen.grid_item_spacing is 2dp
        recyclerView.addItemDecoration(itemDecoration)
    }

    fun VerticalLayoutManager(context: Context,dimens: Int,recyclerView: RecyclerView)
    {
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);

        // Grid item spacing
        val itemDecoration =
            GridItemDecoration(context, dimens) // R.dimen.grid_item_spacing is 2dp
        recyclerView.addItemDecoration(itemDecoration)
    }
}