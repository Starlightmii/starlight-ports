package com.coui.appcompat.viewpager;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.COUIRecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class h extends COUIRecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIViewPager2 f4123a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(COUIViewPager2 cOUIViewPager2, Context context) {
        super(context);
        this.f4123a = cOUIViewPager2;
        super.setDispatchEventWhileOverScrolling(true);
        setDispatchEventWhileScrollingThreshold(500);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i7, int i10) {
        COUIViewPager2 cOUIViewPager2 = this.f4123a;
        if (cOUIViewPager2.f4106x.f4119c) {
            cOUIViewPager2.f4107y = i7;
            cOUIViewPager2.f4108z = i10;
        }
        return super.fling(i7, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f4123a.f4090g.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        COUIViewPager2 cOUIViewPager2 = this.f4123a;
        accessibilityEvent.setFromIndex(cOUIViewPager2.f4087c);
        accessibilityEvent.setToIndex(cOUIViewPager2.f4087c);
        accessibilityEvent.setSource((COUIViewPager2) cOUIViewPager2.f4090g.f1415e);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f4123a.f4101s && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f4123a.f4101s && super.onTouchEvent(motionEvent);
    }
}
