package com.coui.appcompat.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.COUIAppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public class AppBarBlurOverlayBehavior extends v.b {
    private final int mExtraHeightPx;

    public AppBarBlurOverlayBehavior(Context context) {
        this.mExtraHeightPx = resolveExtraHeight(context);
    }

    private static int resolveExtraHeight(Context context) {
        return Math.round(TypedValue.applyDimension(1, 8.0f, context.getResources().getDisplayMetrics()));
    }

    private boolean updateOverlayBounds(View view, View view2) {
        int top = view2.getTop();
        int bottom = view2.getBottom() + this.mExtraHeightPx;
        if (view.getLeft() == view2.getLeft() && view.getRight() == view2.getRight() && view.getTop() == top && view.getBottom() == bottom) {
            return false;
        }
        view.layout(view2.getLeft(), top, view2.getRight(), bottom);
        return true;
    }

    @Override // v.b
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        return view instanceof COUIAppBarLayout;
    }

    @Override // v.b
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, View view) {
        return updateOverlayBounds(appBarBlurOverlayView, view);
    }

    @Override // v.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, AppBarBlurOverlayView appBarBlurOverlayView, int i7) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = coordinatorLayout.getChildAt(i10);
            if (childAt instanceof COUIAppBarLayout) {
                updateOverlayBounds(appBarBlurOverlayView, childAt);
                return true;
            }
        }
        return false;
    }

    public AppBarBlurOverlayBehavior(Context context, AttributeSet attributeSet) {
        this.mExtraHeightPx = resolveExtraHeight(context);
    }
}
