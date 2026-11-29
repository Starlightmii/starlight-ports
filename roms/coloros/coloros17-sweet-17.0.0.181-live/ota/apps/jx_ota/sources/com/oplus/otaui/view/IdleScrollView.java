package com.oplus.otaui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes2.dex */
public class IdleScrollView extends ScrollView {
    public IdleScrollView(Context context) {
        super(context, null);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public IdleScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public IdleScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }
}
