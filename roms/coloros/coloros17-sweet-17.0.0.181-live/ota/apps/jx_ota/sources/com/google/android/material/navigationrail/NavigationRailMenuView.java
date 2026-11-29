package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import d6.a;

/* JADX INFO: loaded from: classes.dex */
public class NavigationRailMenuView extends NavigationBarMenuView {
    public int K;
    public final FrameLayout.LayoutParams L;

    public NavigationRailMenuView(Context context) {
        super(context);
        this.K = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.L = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    public final NavigationBarItemView d(Context context) {
        return new a(context);
    }

    public final int f(int i9, int i10, int i11) {
        int iMax = i10 / Math.max(1, i11);
        int size = this.K;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i9);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }

    public final int g(View view, int i9, int i10, int i11) {
        int measuredHeight;
        f(i9, i10, i11);
        int iF = view == null ? f(i9, i10, i11) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt != view) {
                if (childAt.getVisibility() != 8) {
                    childAt.measure(i9, iF);
                    measuredHeight = childAt.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                i12 += measuredHeight;
            }
        }
        return i12;
    }

    public int getItemMinimumHeight() {
        return this.K;
    }

    public int getMenuGravity() {
        return this.L.gravity;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int i13 = i11 - i9;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i14;
                childAt.layout(0, i14, i13, measuredHeight);
                i14 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int iG;
        int measuredHeight;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = getMenu().getVisibleItems().size();
        if (size2 <= 1 || !NavigationBarMenuView.e(getLabelVisibilityMode(), size2)) {
            iG = g(null, i9, size, size2);
        } else {
            View childAt = getChildAt(getSelectedItemPosition());
            if (childAt != null) {
                int iF = f(i9, size, size2);
                if (childAt.getVisibility() != 8) {
                    childAt.measure(i9, iF);
                    measuredHeight = childAt.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                size -= measuredHeight;
                size2--;
            } else {
                measuredHeight = 0;
            }
            iG = g(childAt, i9, size, size2) + measuredHeight;
        }
        setMeasuredDimension(View.resolveSizeAndState(View.MeasureSpec.getSize(i9), i9, 0), View.resolveSizeAndState(iG, i10, 0));
    }

    public void setItemMinimumHeight(int i9) {
        if (this.K != i9) {
            this.K = i9;
            requestLayout();
        }
    }

    public void setMenuGravity(int i9) {
        FrameLayout.LayoutParams layoutParams = this.L;
        if (layoutParams.gravity != i9) {
            layoutParams.gravity = i9;
            setLayoutParams(layoutParams);
        }
    }
}
