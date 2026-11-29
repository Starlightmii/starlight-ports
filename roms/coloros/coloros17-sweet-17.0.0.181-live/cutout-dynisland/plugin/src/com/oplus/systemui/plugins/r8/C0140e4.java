package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.COUIGradualStopAdapter;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0140e4 {
    public static final boolean f;
    public COUIRecyclerView a;
    public Context b;
    public RecyclerView.LayoutManager c;
    public OrientationHelper d;
    public int e;

    static {
        f = AbstractC0586u4.a || Log.isLoggable("COUIGradualStopHelper", 3);
    }

    public final float a() {
        int childCount;
        RecyclerView.LayoutManager layoutManagerE = e();
        float f2 = 0.0f;
        if (layoutManagerE == null || (childCount = layoutManagerE.getChildCount()) == 0) {
            return 0.0f;
        }
        OrientationHelper orientationHelperF = f(layoutManagerE);
        float totalSpace = (orientationHelperF.getTotalSpace() / 2.0f) + orientationHelperF.getStartAfterPadding();
        for (int i = 0; i < childCount; i++) {
            View childAt = layoutManagerE.getChildAt(i);
            if (childAt != null) {
                int decoratedStart = orientationHelperF.getDecoratedStart(childAt);
                int decoratedEnd = orientationHelperF.getDecoratedEnd(childAt);
                if (totalSpace >= decoratedStart && totalSpace <= decoratedEnd) {
                    return d(childAt) - totalSpace;
                }
            }
        }
        float f3 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = layoutManagerE.getChildAt(i2);
            if (childAt2 != null) {
                float fD = d(childAt2) - totalSpace;
                float fAbs = Math.abs(fD);
                if (fAbs < f3) {
                    f2 = fD;
                    f3 = fAbs;
                }
            }
        }
        return f2;
    }

    public final int b(int i) {
        int itemCount;
        View childAt;
        if (e() == null) {
            return 0;
        }
        RecyclerView.Adapter adapter = this.a.getAdapter();
        int itemDecoratedMeasurement = adapter instanceof COUIGradualStopAdapter ? ((COUIGradualStopAdapter) adapter).getItemDecoratedMeasurement(i) : 0;
        if (itemDecoratedMeasurement > 0) {
            return itemDecoratedMeasurement;
        }
        RecyclerView.LayoutManager layoutManagerE = e();
        if (layoutManagerE != null && (itemCount = layoutManagerE.getItemCount()) > 0 && i >= 0 && i < itemCount) {
            View viewFindViewByPosition = layoutManagerE.findViewByPosition(i);
            OrientationHelper orientationHelperF = f(layoutManagerE);
            if (viewFindViewByPosition != null) {
                return orientationHelperF.getDecoratedMeasurement(viewFindViewByPosition);
            }
            if (layoutManagerE.getChildCount() > 0 && (childAt = layoutManagerE.getChildAt(0)) != null) {
                return orientationHelperF.getDecoratedMeasurement(childAt);
            }
        }
        return 0;
    }

    public final int c(int i) {
        View viewFindViewByPosition;
        int i2;
        int i3;
        if (e() == null) {
            return 0;
        }
        RecyclerView.Adapter adapter = this.a.getAdapter();
        int itemCenterOffset = adapter instanceof COUIGradualStopAdapter ? ((COUIGradualStopAdapter) adapter).getItemCenterOffset(i) : 0;
        if (itemCenterOffset != 0) {
            return itemCenterOffset;
        }
        RecyclerView.LayoutManager layoutManagerE = e();
        if (layoutManagerE == null || (viewFindViewByPosition = layoutManagerE.findViewByPosition(i)) == null || !(viewFindViewByPosition.getLayoutParams() instanceof RecyclerView.LayoutParams)) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams();
        if ((layoutManagerE instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManagerE).getOrientation() == 1) {
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i3 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        } else {
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }
        return i2 - i3;
    }

    public final float d(View view) {
        RecyclerView.LayoutManager layoutManagerE = e();
        if (layoutManagerE == null) {
            return 0.0f;
        }
        OrientationHelper orientationHelperF = f(layoutManagerE);
        return ((orientationHelperF.getDecoratedMeasurement(view) + c(layoutManagerE.getPosition(view))) / 2.0f) + orientationHelperF.getDecoratedStart(view);
    }

    public final RecyclerView.LayoutManager e() {
        RecyclerView.LayoutManager layoutManager = this.c;
        if (layoutManager == null || layoutManager != this.a.getLayoutManager()) {
            this.c = this.a.getLayoutManager();
        }
        return this.c;
    }

    public final OrientationHelper f(RecyclerView.LayoutManager layoutManager) {
        int orientation = layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).getOrientation() : -1;
        OrientationHelper orientationHelper = this.d;
        if (orientationHelper == null || this.e != orientation || orientationHelper.getLayoutManager() != layoutManager) {
            this.e = orientation;
            this.d = orientation == 1 ? OrientationHelper.createVerticalHelper(layoutManager) : OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.d;
    }

    public final boolean g(Context context) {
        COUIRecyclerView cOUIRecyclerView = this.a;
        if (cOUIRecyclerView == null) {
            return context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
        }
        WeakHashMap weakHashMap = Yp.a;
        return cOUIRecyclerView.getLayoutDirection() == 1;
    }
}
