package mg.com.filmmetre.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.common.R
import mg.com.filmmetre.model.main.PosterList
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners

class PosterLiteSingleAdapter (private val posterList : MutableList<PosterList>) : RecyclerView.Adapter<PosterLiteSingleAdapter.CardViewHolder>() {

    class CardViewHolder(view: View): RecyclerView.ViewHolder(view) {
        private val tvLongText: TextView = view.findViewById(R.id.tvText)
        private val ivPoster: ImageView = view.findViewById(R.id.ivlogo)


        fun bind(item: PosterList)
        {
            tvLongText.text = item.longText

            val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
            glide.SetImageView(item.link,itemView.context,ivPoster,360)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.poster_lite_single,parent,false);
        return CardViewHolder(view)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {

        holder.bind(posterList[position])
    }

    override fun getItemCount(): Int {
        return posterList.size;
    }


}