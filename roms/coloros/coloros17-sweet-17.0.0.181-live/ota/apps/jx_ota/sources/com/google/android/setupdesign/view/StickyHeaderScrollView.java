package com.google.android.setupdesign.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class StickyHeaderScrollView extends BottomScrollView {
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f5997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5998f;

    public StickyHeaderScrollView(Context context) {
        super(context);
        this.f5998f = 0;
    }

    public final void a() {
        View view = this.d;
        if (view != null) {
            View view2 = this.f5997e;
            View view3 = view2 != null ? view2 : view;
            int top = view2 != null ? view.getTop() : 0;
            if ((view3.getTop() - getScrollY()) + top < this.f5998f || !view3.isShown()) {
                view3.setTranslationY(getScrollY() - top);
            } else {
                view3.setTranslationY(0.0f);
            }
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (!getFitsSystemWindows()) {
            return windowInsets;
        }
        this.f5998f = windowInsets.getSystemWindowInsetTop();
        return windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
    }

    @Override // com.google.android.setupdesign.view.BottomScrollView, android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.d == null) {
            this.d = findViewWithTag("sticky");
            this.f5997e = findViewWithTag("stickyContainer");
        }
        a();
    }

    @Override // com.google.android.setupdesign.view.BottomScrollView, android.view.View
    public final void onScrollChanged(int i9, int i10, int i11, int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
        a();
    }

    public StickyHeaderScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5998f = 0;
    }

    public StickyHeaderScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5998f = 0;
    }
}
