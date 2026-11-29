package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.e0;
import androidx.core.view.i;
import androidx.core.view.n1;
import androidx.core.view.t0;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
abstract class COUIHeaderScrollingViewBehavior extends COUIViewOffsetBehavior<View> {
    private static boolean DEBUG = false;
    private static final String TAG = "HeaderScrollingBehavior";
    private int overlayTop;
    final Rect tempRect1;
    final Rect tempRect2;
    private int verticalLayoutGap;

    static {
        DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
    }

    public COUIHeaderScrollingViewBehavior() {
        this.tempRect1 = new Rect();
        this.tempRect2 = new Rect();
        this.verticalLayoutGap = 0;
    }

    private static int resolveGravity(int i9) {
        if (i9 == 0) {
            return 8388659;
        }
        return i9;
    }

    public abstract View findFirstDependency(List<View> list);

    public final int getOverlapPixelsForOffset(View view) {
        if (this.overlayTop == 0) {
            return 0;
        }
        float overlapRatioForOffset = getOverlapRatioForOffset(view);
        int i9 = this.overlayTop;
        return o9.e.i((int) (overlapRatioForOffset * i9), 0, i9);
    }

    public float getOverlapRatioForOffset(View view) {
        return 1.0f;
    }

    public final int getOverlayTop() {
        return this.overlayTop;
    }

    public int getScrollRange(View view) {
        return view.getMeasuredHeight();
    }

    public final int getVerticalLayoutGap() {
        return this.verticalLayoutGap;
    }

    @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
    public void layoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
        View viewFindFirstDependency = findFirstDependency(coordinatorLayout.o(view));
        if (viewFindFirstDependency == null) {
            super.layoutChild(coordinatorLayout, view, i9);
            this.verticalLayoutGap = 0;
            return;
        }
        p.e eVar = (p.e) view.getLayoutParams();
        Rect rect = this.tempRect1;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, viewFindFirstDependency.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((viewFindFirstDependency.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        n1 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (e0.b(coordinatorLayout) && !e0.b(view)) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        Rect rect2 = this.tempRect2;
        i.b(resolveGravity(eVar.c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i9);
        int overlapPixelsForOffset = getOverlapPixelsForOffset(viewFindFirstDependency);
        view.layout(rect2.left, rect2.top - overlapPixelsForOffset, rect2.right, rect2.bottom - overlapPixelsForOffset);
        this.verticalLayoutGap = rect2.top - viewFindFirstDependency.getBottom();
        if (DEBUG) {
            StringBuilder sb2 = new StringBuilder("out.left = ");
            sb2.append(rect2.left);
            sb2.append(", out.top = ");
            sb2.append(rect2.top);
            sb2.append(", out.right = ");
            sb2.append(rect2.right);
            sb2.append(", out.bottom = ");
            androidx.view.e.A(sb2, rect2.bottom, ", overlap = ", overlapPixelsForOffset, ", verticalLayoutGap = ");
            sb2.append(this.verticalLayoutGap);
            e2.a.a(TAG, sb2.toString());
        }
    }

    @Override // p.b
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int i12) {
        View viewFindFirstDependency;
        n1 lastWindowInsets;
        int i13 = view.getLayoutParams().height;
        if ((i13 != -1 && i13 != -2) || (viewFindFirstDependency = findFirstDependency(coordinatorLayout.o(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i11);
        if (size > 0) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (e0.b(viewFindFirstDependency) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int scrollRange = size + getScrollRange(viewFindFirstDependency);
        int measuredHeight = viewFindFirstDependency.getMeasuredHeight();
        if (shouldHeaderOverlapScrollingChild()) {
            view.setTranslationY(-measuredHeight);
        } else {
            scrollRange -= measuredHeight;
        }
        coordinatorLayout.x(view, i9, i10, View.MeasureSpec.makeMeasureSpec(scrollRange, i13 == -1 ? 1073741824 : Integer.MIN_VALUE), i12);
        return true;
    }

    public final void setOverlayTop(int i9) {
        this.overlayTop = i9;
    }

    public boolean shouldHeaderOverlapScrollingChild() {
        return false;
    }

    public COUIHeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempRect1 = new Rect();
        this.tempRect2 = new Rect();
        this.verticalLayoutGap = 0;
    }
}
