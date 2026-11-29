package t;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9279a = Float.NaN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9280b = Float.NaN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9281c = -1;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f9282e;

    public u(MotionLayout motionLayout) {
        this.f9282e = motionLayout;
    }

    public final void a() {
        int i7 = this.f9281c;
        MotionLayout motionLayout = this.f9282e;
        if (i7 != -1 || this.d != -1) {
            if (i7 == -1) {
                motionLayout.D(this.d);
            } else {
                int i10 = this.d;
                if (i10 == -1) {
                    motionLayout.setState(i7, -1, -1);
                } else {
                    motionLayout.A(i7, i10);
                }
            }
            motionLayout.setState(w.f9284b);
        }
        if (Float.isNaN(this.f9280b)) {
            if (Float.isNaN(this.f9279a)) {
                return;
            }
            motionLayout.setProgress(this.f9279a);
        } else {
            motionLayout.z(this.f9279a, this.f9280b);
            this.f9279a = Float.NaN;
            this.f9280b = Float.NaN;
            this.f9281c = -1;
            this.d = -1;
        }
    }
}
