package mg.com.filmmetre.adapter.functions;

import android.content.Context;
import android.util.DisplayMetrics;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AutoFitGridLayoutManager extends GridLayoutManager {

    private int columnWidth;
    private boolean columnWidthChanged = true;
    private float colWithDp;

    public AutoFitGridLayoutManager(Context context, int columnWidth) {
        super(context, 1);

        setColumnWidth(calculateNoOfColumns(context,columnWidth));
    }

//    public AutoFitGridLayoutManager(Context context) {
//        super(context, 1);
//
//        setColumnWidth(calculateNoOfColumns(context));
//    }

    public void setColumnWidth(int newColumnWidth) {
        if (newColumnWidth > 0 && newColumnWidth != columnWidth) {
            columnWidth = newColumnWidth;
            columnWidthChanged = true;
        }
    }

    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (columnWidthChanged && columnWidth > 0) {
            int totalSpace;
            if (getOrientation() == RecyclerView.VERTICAL) {
                totalSpace = getWidth() - getPaddingRight() - getPaddingLeft();
            } else {
                totalSpace = getHeight() - getPaddingTop() - getPaddingBottom();
            }
//            int spanCount = Math.max(1, totalSpace / columnWidth);
//            spanCount = spanCount>colWithDp? (int) Math.round(spanCount / colWithDp) : spanCount;
            int spanCount = (int) (totalSpace/colWithDp);
            int count = Math.max(spanCount, columnWidth);
            setSpanCount(count);
            columnWidthChanged = false;
        }
        super.onLayoutChildren(recycler, state);
    }

    public int calculateNoOfColumns(Context context, int columnWidthDp){ // For example columnWidthdp=180
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float screenWidthDp = displayMetrics.widthPixels / displayMetrics.density;
       // float noOfColumns = screenWidthDp < 720 ? screenWidthDp : 720; // +0.5 for correct rounding to int.
       // float noOfColumns = (float) ((screenWidthDp / columnWidthDp) + 0.5);
        float noOfColumns = (float) ((screenWidthDp / columnWidthDp));
        colWithDp = columnWidthDp * displayMetrics.density;

        return (int)noOfColumns;
       // return Math.round(noOfColumns);
    }
}
