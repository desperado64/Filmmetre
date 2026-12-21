package mg.com.filmmetre.adapter

import android.util.SparseBooleanArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.adapter.model.CollapseText
import mg.com.filmmetre.common.R

class CollapseTextAdapter(private val collapseTexts: List<CollapseText>) :
    RecyclerView.Adapter<CollapseTextAdapter.CollapseTextViewHolder>() {

    private val expandedPositions = SparseBooleanArray().apply {
        collapseTexts.forEachIndexed { index, item ->
            if (item.initiallyExpanded) put(index, true)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CollapseTextViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.collapse_item, parent, false)
        return CollapseTextViewHolder(view)
    }

    override fun onBindViewHolder(holder: CollapseTextViewHolder, position: Int) {
        val item = collapseTexts[position]
        val expanded = expandedPositions.get(position, false)
        holder.bind(item, expanded)

        holder.itemView.setOnClickListener {
            val newState = !expandedPositions.get(position, false)
            expandedPositions.put(position, newState)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = collapseTexts.size

    class CollapseTextViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        private val ibCollapse: ImageButton = itemView.findViewById(R.id.ibCollapse)

        fun bind(item: CollapseText, expanded: Boolean) {
            tvTitle.text = item.title
            tvDescription.text = item.description
            tvDescription.visibility = if (expanded) View.VISIBLE else View.GONE
            ibCollapse.setImageResource(
                if (expanded) R.drawable.ic_baseline_keyboard_arrow_up_24
                else R.drawable.ic_baseline_keyboard_arrow_down_24
            )
        }
    }
}
