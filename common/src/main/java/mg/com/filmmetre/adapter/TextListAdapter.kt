package mg.com.filmmetre.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.common.R
import mg.com.filmmetre.model.main.TextList

class TextListAdapter(private val textList: MutableList<TextList>) :
    RecyclerView.Adapter<TextListAdapter.TextListViewHolder>() {


    class TextListViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val shortText: TextView = view.rootView.findViewById(R.id.tvShortText)
        private val longText: TextView = view.rootView.findViewById(R.id.tvLongText)

        fun bindItems(item: TextList) {
            shortText.text = item.shortText
            longText.text = item.longText
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TextListViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.lbl_poster, parent, false)
        return TextListViewHolder(view)
    }

    override fun onBindViewHolder(holder: TextListViewHolder, position: Int) {
        holder.bindItems(textList[position])
    }

    override fun getItemCount(): Int {
        return textList.size
    }
}