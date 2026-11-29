package o0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public abstract int clampViewPositionHorizontal(View view, int i7, int i10);

    public abstract int clampViewPositionVertical(View view, int i7, int i10);

    public int getOrderedChildIndex(int i7) {
        return i7;
    }

    public int getViewHorizontalDragRange(View view) {
        return 0;
    }

    public int getViewVerticalDragRange(View view) {
        return 0;
    }

    public void onEdgeDragStarted(int i7, int i10) {
    }

    public boolean onEdgeLock(int i7) {
        return false;
    }

    public void onEdgeTouched(int i7, int i10) {
    }

    public void onViewCaptured(View view, int i7) {
    }

    public abstract void onViewDragStateChanged(int i7);

    public abstract void onViewPositionChanged(View view, int i7, int i10, int i11, int i12);

    public abstract void onViewReleased(View view, float f2, float f10);

    public abstract boolean tryCaptureView(View view, int i7);
}
