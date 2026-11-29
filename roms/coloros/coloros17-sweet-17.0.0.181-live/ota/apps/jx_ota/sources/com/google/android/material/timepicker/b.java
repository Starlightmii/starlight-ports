package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f5909a;

    public b(ClockFaceView clockFaceView) {
        this.f5909a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f5909a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.d.f5897b) - clockFaceView.f5889p;
        if (height != clockFaceView.f5913b) {
            clockFaceView.f5913b = height;
            clockFaceView.e();
            int i9 = clockFaceView.f5913b;
            ClockHandView clockHandView = clockFaceView.d;
            clockHandView.f5903j = i9;
            clockHandView.invalidate();
        }
        return true;
    }
}
