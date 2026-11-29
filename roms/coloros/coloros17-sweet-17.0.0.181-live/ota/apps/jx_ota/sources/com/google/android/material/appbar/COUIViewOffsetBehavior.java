package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class COUIViewOffsetBehavior<V extends View> extends p.b {
    private static final boolean DEBUG;
    private static final String TAG = "COUIViewOffsetBehavior";
    COUIViewOffsetHelper mViewOffsetHelper;
    private int tempTopBottomOffset = 0;
    private int tempLeftRightOffset = 0;

    static {
        DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
    }

    public COUIViewOffsetBehavior() {
    }

    private View findAppBarDependency(CoordinatorLayout coordinatorLayout, View view) {
        ArrayList arrayListO = coordinatorLayout.o(view);
        int size = arrayListO.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = (View) arrayListO.get(i9);
            if ((view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout)) {
                return view2;
            }
        }
        return null;
    }

    public boolean animateTopAndBottomOffset(int i9, float f3, float f10, boolean z10) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.animateTopAndBottomOffset(i9, f3, f10, z10);
        }
        this.tempTopBottomOffset = i9;
        return false;
    }

    public void cancelAnimateOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.cancelAnimateOffset();
        }
    }

    public int getAnimateTopAndBottomOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getAnimateTopAndBottomOffset();
        }
        return 0;
    }

    public int getLeftAndRightOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getLeftAndRightOffset();
        }
        return 0;
    }

    public int getTempLeftRightOffset() {
        return this.tempLeftRightOffset;
    }

    public int getTempTopBottomOffset() {
        return this.tempTopBottomOffset;
    }

    public int getTopAndBottomOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getTopAndBottomOffset();
        }
        return 0;
    }

    public boolean isAnimatingOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isAnimatingOffset();
    }

    public boolean isHorizontalOffsetEnabled() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isHorizontalOffsetEnabled();
    }

    public boolean isVerticalOffsetEnabled() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isVerticalOffsetEnabled();
    }

    public void layoutChild(CoordinatorLayout coordinatorLayout, V v5, int i9) {
        coordinatorLayout.w(v5, i9);
    }

    public boolean layoutRequestTopAndBottomOffset(int i9) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.layoutRequestTopAndBottomOffset(i9);
        }
        this.tempTopBottomOffset = i9;
        return false;
    }

    @Override // p.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v5, int i9) {
        boolean z10 = DEBUG;
        if (z10) {
            e2.a.a(TAG, "COUIViewOffsetBehavior.onLayoutChild child Bottom = " + v5.getBottom() + " SimpleName = " + v5.getClass().getSimpleName());
        }
        layoutChild(coordinatorLayout, v5, i9);
        if (this.mViewOffsetHelper == null) {
            this.mViewOffsetHelper = new COUIViewOffsetHelper(v5);
        }
        this.mViewOffsetHelper.onViewLayout();
        if (this.mViewOffsetHelper.isAnimatingOffset()) {
            COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
            cOUIViewOffsetHelper.applyOffsets(cOUIViewOffsetHelper.getAnimateTopAndBottomOffset());
        } else {
            this.mViewOffsetHelper.applyOffsets();
        }
        int i10 = this.tempTopBottomOffset;
        if (i10 != 0) {
            this.mViewOffsetHelper.setTopAndBottomOffset(i10);
            this.tempTopBottomOffset = 0;
        }
        int i11 = this.tempLeftRightOffset;
        if (i11 != 0) {
            this.mViewOffsetHelper.setLeftAndRightOffset(i11);
            this.tempLeftRightOffset = 0;
        }
        if (!z10) {
            return true;
        }
        e2.a.a(TAG, "after COUIViewOffsetBehavior.onLayoutChild child Bottom = " + v5.getBottom() + " SimpleName = " + v5.getClass().getSimpleName());
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z10) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setHorizontalOffsetEnabled(z10);
        }
    }

    public boolean setLeftAndRightOffset(int i9) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.setLeftAndRightOffset(i9);
        }
        this.tempLeftRightOffset = i9;
        return false;
    }

    public void setOnAnimateUpdateListener(COUIViewOffsetHelper.OnAnimateUpdateListener onAnimateUpdateListener) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setOnAnimateUpdateListener(onAnimateUpdateListener);
        }
    }

    public void setTempLeftRightOffset(int i9) {
        this.tempLeftRightOffset = i9;
    }

    public void setTempTopBottomOffset(int i9) {
        this.tempTopBottomOffset = i9;
    }

    public boolean setTopAndBottomOffset(int i9) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.setTopAndBottomOffset(i9);
        }
        this.tempTopBottomOffset = i9;
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z10) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setVerticalOffsetEnabled(z10);
        }
    }

    public COUIViewOffsetBehavior(Context context, AttributeSet attributeSet) {
    }
}
