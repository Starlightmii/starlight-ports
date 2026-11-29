package e5;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    View getCOUIScrollableView();

    int superComputeVerticalScrollExtent();

    int superComputeVerticalScrollOffset();

    int superComputeVerticalScrollRange();

    void superOnTouchEvent(MotionEvent motionEvent);
}
