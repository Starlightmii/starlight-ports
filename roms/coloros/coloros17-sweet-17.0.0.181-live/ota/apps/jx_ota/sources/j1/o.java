package j1;

import android.view.VelocityTracker;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VelocityTracker f10334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10335b;
    public float c;
    public int d;

    public final void a() {
        VelocityTracker velocityTracker = this.f10334a;
        if (velocityTracker == null || this.d == -1) {
            return;
        }
        velocityTracker.computeCurrentVelocity(1, Float.MAX_VALUE);
        float f3 = v.f10351b;
        if (f3 <= 0.0f) {
            f3 = 0.3f;
        }
        this.f10335b = this.f10334a.getXVelocity(this.d) * f3;
        this.c = this.f10334a.getYVelocity(this.d) * f3;
    }

    public final void b() {
        VelocityTracker velocityTracker = this.f10334a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10334a = null;
        }
        this.f10335b = 0.0f;
        this.c = 0.0f;
        this.d = -1;
    }
}
