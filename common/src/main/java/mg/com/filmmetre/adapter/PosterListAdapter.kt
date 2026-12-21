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

class PosterListAdapter(val posterList : MutableList<PosterList>) : RecyclerView.Adapter<PosterListAdapter.CarViewHolder>() {

    class CarViewHolder(view:View):RecyclerView.ViewHolder(view) {
        val tvLongText:TextView = view.findViewById(R.id.tvLongText)
        val ivPoster:ImageView = view.findViewById(R.id.ivPoster)
        val tvRating:TextView = view.findViewById(R.id.tvRatingText)
        val tvShortText:TextView = view.findViewById(R.id.tvShortText)

        fun bind(item:PosterList)
        {
            tvLongText.text = item.longText
            tvRating.text = item.rating
            tvShortText.text = item.shortText;


            val glide:DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
            glide.SetImageView(item.link,itemView.context,ivPoster,360)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view:View = LayoutInflater.from(parent.context).inflate(R.layout.poster,parent,false);
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {

        holder.bind(posterList[position])
    }

    override fun getItemCount(): Int {
        return posterList.size;
    }


}