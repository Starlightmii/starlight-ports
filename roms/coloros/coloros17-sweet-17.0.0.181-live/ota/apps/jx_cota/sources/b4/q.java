package b4;

import android.view.VelocityTracker;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VelocityTracker f2600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2602c;
    public int d;

    public final void a() {
        VelocityTracker velocityTracker = this.f2600a;
        if (velocityTracker == null || this.d == -1) {
            return;
        }
        velocityTracker.computeCurrentVelocity(1, Float.MAX_VALUE);
        this.f2601b = this.f2600a.getXVelocity(this.d) * 0.3f;
        this.f2602c = this.f2600a.getYVelocity(this.d) * 0.3f;
    }

    public final void b() {
        VelocityTracker velocityTracker = this.f2600a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2600a = null;
        }
        this.f2601b = 0.0f;
        this.f2602c = 0.0f;
        this.d = -1;
    }
}
