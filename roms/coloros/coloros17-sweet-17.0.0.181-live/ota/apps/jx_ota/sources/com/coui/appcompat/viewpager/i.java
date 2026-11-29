package com.coui.appcompat.viewpager;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.heytap.msp.okipc.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class i extends COUIRecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIViewPager2 f4851a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(COUIViewPager2 cOUIViewPager2, Context context) {
        super(context);
        this.f4851a = cOUIViewPager2;
        super.setDispatchEventWhileOverScrolling(true);
        setDispatchEventWhileScrollingThreshold(Constants.STATUS_INTER_ERROR);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i9, int i10) {
        COUIViewPager2 cOUIViewPager2 = this.f4851a;
        if (cOUIViewPager2.D.c) {
            cOUIViewPager2.E = i9;
            cOUIViewPager2.F = i10;
        }
        return super.fling(i9, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f4851a.f4823g.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        COUIViewPager2 cOUIViewPager2 = this.f4851a;
        accessibilityEvent.setFromIndex(cOUIViewPager2.c);
        accessibilityEvent.setToIndex(cOUIViewPager2.c);
        accessibilityEvent.setSource((COUIViewPager2) cOUIViewPager2.f4823g.f13183e);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f4851a.f4834y && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f4851a.f4834y && super.onTouchEvent(motionEvent);
    }
}
