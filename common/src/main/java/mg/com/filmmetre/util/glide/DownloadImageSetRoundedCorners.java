package mg.com.filmmetre.util.glide;

import android.content.Context;
import android.widget.ImageView;

import androidx.swiperefreshlayout.widget.CircularProgressDrawable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;

import mg.com.filmmetre.common.R;

public class DownloadImageSetRoundedCorners {

    @SuppressWarnings("unchecked")
    public void SetImageView(String url, Context context, ImageView imageView,int roundingRadius)
    {
        RequestOptions requestOptions = new RequestOptions();
        requestOptions = requestOptions.transform(new CenterCrop(), new RoundedCorners(roundingRadius))
                                       .placeholder(new MyCircularProgressDrawable(context))
                                       .error(R.mipmap.ic_launcher_round)
                                       .diskCacheStrategy(DiskCacheStrategy.ALL);
        Glide.with(context).load(url).apply(requestOptions).into(imageView);
    }

    private static class MyCircularProgressDrawable extends CircularProgressDrawable {


        public MyCircularProgressDrawable(Context context) {
            super(context);
            this.setStrokeWidth(8f);
            this.setCenterRadius(40f);
            this.start();
        }
    }
}
