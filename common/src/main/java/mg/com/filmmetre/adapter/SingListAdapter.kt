package mg.com.filmmetre.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.common.R
import mg.com.filmmetre.model.main.SingleList

class SingListAdapter(val singList : MutableList<SingleList>) : RecyclerView.Adapter<SingListAdapter.SingListViewHolder>() {

    class SingListViewHolder(view:View) : RecyclerView.ViewHolder(view)
    {
        private val tvText: TextView = view.findViewById(R.id.tvText)
        private val tvLogo: TextView = view.findViewById(R.id.ivlogo)

        fun Bind(item:SingleList){
            tvText.text = item.text;
            tvLogo.text = item.text?.let { MakeShorting(it) }
        }

        private fun MakeShorting(text: String): CharSequence {
            try {
                val arrayStr = text.split(" ")
                if (arrayStr.size>1)
                    return arrayStr[0].get(0).toString() + arrayStr[arrayStr.size-1].get(0).toString()
                else
                    return arrayStr[0].get(0).toString()
            }catch(e:Exception) {
                return ""
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SingListViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.lbl_single_text, parent, false)
        return SingListViewHolder(view)
    }

    override fun onBindViewHolder(holder: SingListViewHolder, position: Int) {
        holder.Bind(singList[position])
    }

    override fun getItemCount(): Int {
        return singList.size
    }


}