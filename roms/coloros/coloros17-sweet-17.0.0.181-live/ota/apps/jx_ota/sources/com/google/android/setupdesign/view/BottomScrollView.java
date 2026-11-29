package com.google.android.setupdesign.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import z6.a;
import z6.b;

/* JADX INFO: loaded from: classes.dex */
public class BottomScrollView extends ScrollView {
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5971b;

    public BottomScrollView(Context context) {
        super(context);
        this.f5971b = new a(this, 0);
    }

    public b getBottomScrollListener() {
        return null;
    }

    public int getScrollThreshold() {
        return this.f5970a;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        View childAt = getChildAt(0);
        if (childAt != null) {
            this.f5970a = Math.max(0, ((childAt.getMeasuredHeight() - i12) + i10) - getPaddingBottom());
        }
        if (i12 - i10 > 0) {
            post(this.f5971b);
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i9, int i10, int i11, int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
    }

    public void setBottomScrollListener(b bVar) {
    }

    public BottomScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5971b = new a(this, 0);
    }

    public BottomScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5971b = new a(this, 0);
    }
}
