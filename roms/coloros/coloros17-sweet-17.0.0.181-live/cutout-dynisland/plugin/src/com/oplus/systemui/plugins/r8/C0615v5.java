package com.oplus.systemui.plugins.r8;

import android.view.VelocityTracker;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0615v5 {
    public VelocityTracker a;
    public float b;
    public float c;
    public int d;

    public final void a() {
        VelocityTracker velocityTracker = this.a;
        if (velocityTracker == null || this.d == -1) {
            return;
        }
        velocityTracker.computeCurrentVelocity(1, Float.MAX_VALUE);
        float f = Wn.b;
        if (f <= 0.0f) {
            f = 0.3f;
        }
        this.b = this.a.getXVelocity(this.d) * f;
        this.c = this.a.getYVelocity(this.d) * f;
    }

    public final void b() {
        VelocityTracker velocityTracker = this.a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.a = null;
        }
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = -1;
    }
}
