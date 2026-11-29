package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
class COUIViewOffsetBehavior<V extends View> extends v.b {
    private COUIViewOffsetHelper viewOffsetHelper;
    private int tempTopBottomOffset = 0;
    private int tempLeftRightOffset = 0;

    public COUIViewOffsetBehavior() {
    }

    public int getLeftAndRightOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getLeftAndRightOffset();
        }
        return 0;
    }

    public int getTopAndBottomOffset() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.getTopAndBottomOffset();
        }
        return 0;
    }

    public boolean isHorizontalOffsetEnabled() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isHorizontalOffsetEnabled();
    }

    public boolean isVerticalOffsetEnabled() {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        return cOUIViewOffsetHelper != null && cOUIViewOffsetHelper.isVerticalOffsetEnabled();
    }

    public void layoutChild(CoordinatorLayout coordinatorLayout, V v10, int i7) {
        coordinatorLayout.w(v10, i7);
    }

    @Override // v.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i7) {
        layoutChild(coordinatorLayout, v10, i7);
        if (this.viewOffsetHelper == null) {
            this.viewOffsetHelper = new COUIViewOffsetHelper(v10);
        }
        this.viewOffsetHelper.onViewLayout();
        this.viewOffsetHelper.applyOffsets();
        int i10 = this.tempTopBottomOffset;
        if (i10 != 0) {
            this.viewOffsetHelper.setTopAndBottomOffset(i10);
            this.tempTopBottomOffset = 0;
        }
        int i11 = this.tempLeftRightOffset;
        if (i11 == 0) {
            return true;
        }
        this.viewOffsetHelper.setLeftAndRightOffset(i11);
        this.tempLeftRightOffset = 0;
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z10) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setHorizontalOffsetEnabled(z10);
        }
    }

    public boolean setLeftAndRightOffset(int i7) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.setLeftAndRightOffset(i7);
        }
        this.tempLeftRightOffset = i7;
        return false;
    }

    public boolean setTopAndBottomOffset(int i7) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            return cOUIViewOffsetHelper.setTopAndBottomOffset(i7);
        }
        this.tempTopBottomOffset = i7;
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z10) {
        COUIViewOffsetHelper cOUIViewOffsetHelper = this.viewOffsetHelper;
        if (cOUIViewOffsetHelper != null) {
            cOUIViewOffsetHelper.setVerticalOffsetEnabled(z10);
        }
    }

    public COUIViewOffsetBehavior(Context context, AttributeSet attributeSet) {
    }
}
