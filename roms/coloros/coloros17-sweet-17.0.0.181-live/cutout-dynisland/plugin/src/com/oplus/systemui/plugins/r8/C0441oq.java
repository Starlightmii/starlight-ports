package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0441oq extends RecyclerView {
    public final /* synthetic */ ViewPager2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0441oq(ViewPager2 viewPager2, Context context) {
        super(context);
        this.b = viewPager2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.b.u.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.b;
        accessibilityEvent.setFromIndex(viewPager2.e);
        accessibilityEvent.setToIndex(viewPager2.e);
        accessibilityEvent.setSource(viewPager2.u.d);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.b.s && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.b.s && super.onTouchEvent(motionEvent);
    }
}
