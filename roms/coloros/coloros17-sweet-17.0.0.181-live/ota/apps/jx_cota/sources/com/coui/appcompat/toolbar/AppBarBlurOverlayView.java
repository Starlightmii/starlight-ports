package com.coui.appcompat.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class AppBarBlurOverlayView extends View {
    static final float EXTRA_HEIGHT_DP = 8.0f;

    public AppBarBlurOverlayView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public AppBarBlurOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppBarBlurOverlayView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        setClickable(false);
        setFocusable(false);
        setFocusableInTouchMode(false);
        setImportantForAccessibility(2);
    }
}
