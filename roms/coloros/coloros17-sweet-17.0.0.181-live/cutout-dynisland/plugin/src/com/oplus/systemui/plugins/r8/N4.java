package com.oplus.systemui.plugins.r8;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface N4 {
    View getCOUIScrollableView();

    int superComputeVerticalScrollExtent();

    int superComputeVerticalScrollOffset();

    int superComputeVerticalScrollRange();

    void superOnTouchEvent(MotionEvent motionEvent);
}
