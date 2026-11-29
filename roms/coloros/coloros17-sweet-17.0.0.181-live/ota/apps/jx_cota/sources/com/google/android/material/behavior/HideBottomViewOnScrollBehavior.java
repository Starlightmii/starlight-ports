package com.google.android.material.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.d;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import c6.a;
import v.b;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4229a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4230b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4231c = 0;
    public ViewPropertyAnimator d;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // v.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        this.f4229a = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // v.b
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
        if (i10 > 0) {
            if (this.f4230b == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f4230b = 1;
            this.d = view.animate().translationY(this.f4229a + this.f4231c).setInterpolator(a.f2694c).setDuration(175L).setListener(new d(6, this));
            return;
        }
        if (i10 >= 0 || this.f4230b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.d;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f4230b = 2;
        this.d = view.animate().translationY(0).setInterpolator(a.d).setDuration(225L).setListener(new d(6, this));
    }

    @Override // v.b
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i10) {
        return i7 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
