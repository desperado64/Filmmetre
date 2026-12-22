package mg.com.filmmetre.adapter

import android.opengl.Visibility
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import mg.com.filmmetre.common.R
import mg.com.filmmetre.model.main.ReviewsList
import mg.com.filmmetre.util.glide.DownloadImageSetRoundedCorners

class ReviewsListAdapter(val reviewsList:MutableList<ReviewsList>) : RecyclerView.Adapter<ReviewsListAdapter.ReviewsLisViewHolder>() {

    class ReviewsLisViewHolder(view:View):RecyclerView.ViewHolder(view)
    {
        val ivlogo:ImageView = view.findViewById(R.id.ivlogo)
        val tvlogo:TextView = view.findViewById(R.id.tvlogo)
        val tvRating:TextView = view.findViewById(R.id.tvRating)
        val tvTitle:TextView = view.findViewById(R.id.tvTitle)
        val tvText:TextView = view.findViewById(R.id.tvText)
        val tvFooter:TextView = view.findViewById(R.id.tvFooter)

        fun bind(item:ReviewsList)
        {
            tvlogo.visibility = View.GONE

            tvRating.text = item.rating
            tvTitle.text = item.author
            tvText.text = item.content
            tvFooter.text = item.updatedAt

            val glide: DownloadImageSetRoundedCorners = DownloadImageSetRoundedCorners()
            glide.SetImageView(item.avatar,itemView.context,ivlogo,360)
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewsLisViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.lbl_reviews, parent, false)
        return ReviewsLisViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewsLisViewHolder, position: Int) {
        holder.bind(reviewsList[position])
    }

    override fun getItemCount(): Int {
        return reviewsList.size
    }
}