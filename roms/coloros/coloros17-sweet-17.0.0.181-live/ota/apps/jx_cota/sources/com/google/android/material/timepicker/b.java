package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f4925a;

    public b(ClockFaceView clockFaceView) {
        this.f4925a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f4925a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.d.f4912b) - clockFaceView.f4904k;
        if (height != clockFaceView.f4929b) {
            clockFaceView.f4929b = height;
            clockFaceView.f();
            int i7 = clockFaceView.f4929b;
            ClockHandView clockHandView = clockFaceView.d;
            clockHandView.j = i7;
            clockHandView.invalidate();
        }
        return true;
    }
}
