package com.oplus.systemui.plugins.seedling.capsule.ui.view;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {
    public final ViewGroup a;
    public final CapsuleContainer b;
    public final d c;
    public final VelocityTracker d;
    public final float[] e;
    public final int f;
    public final Handler g;
    public final int h;
    public final float i;
    public long j;
    public boolean k;
    public boolean l;
    public int m;
    public MotionEvent n;
    public boolean o;
    public final x p;

    public b(ViewGroup rootViewGroup, ViewConfiguration viewConfiguration, CapsuleContainer callback, d dispatchHandler) {
        Intrinsics.checkNotNullParameter(rootViewGroup, "rootViewGroup");
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(dispatchHandler, "dispatchHandler");
        this.a = rootViewGroup;
        this.b = callback;
        this.c = dispatchHandler;
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        Intrinsics.checkNotNullExpressionValue(velocityTrackerObtain, "obtain(...)");
        this.d = velocityTrackerObtain;
        this.e = new float[2];
        this.f = viewConfiguration.getScaledTouchSlop();
        this.g = new Handler(Looper.getMainLooper());
        this.h = rootViewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.capsule_swipe_slop);
        this.i = rootViewGroup.getContext().getResources().getDisplayMetrics().density;
        this.j = System.currentTimeMillis();
        this.m = -1;
        this.p = new x(19, this);
    }
}
