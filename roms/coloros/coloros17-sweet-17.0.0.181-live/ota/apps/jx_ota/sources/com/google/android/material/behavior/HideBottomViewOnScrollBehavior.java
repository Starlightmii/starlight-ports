package com.google.android.material.behavior;

import a2.y;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import n5.a;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5311a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5312b = 2;
    public int c = 0;
    public ViewPropertyAnimator d;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // p.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
        this.f5311a = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // p.b
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        if (i10 > 0) {
            if (this.f5312b == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f5312b = 1;
            this.d = view.animate().translationY(this.f5311a + this.c).setInterpolator(a.c).setDuration(175L).setListener(new y(this, 9));
            return;
        }
        if (i10 >= 0 || this.f5312b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.d;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f5312b = 2;
        this.d = view.animate().translationY(0).setInterpolator(a.d).setDuration(225L).setListener(new y(this, 9));
    }

    @Override // p.b
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i9, int i10) {
        return i9 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
