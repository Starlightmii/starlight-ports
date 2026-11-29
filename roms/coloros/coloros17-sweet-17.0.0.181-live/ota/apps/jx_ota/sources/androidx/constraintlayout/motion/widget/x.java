package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1114a = Float.NaN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1115b = Float.NaN;
    public int c = -1;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f1116e;

    public x(MotionLayout motionLayout) {
        this.f1116e = motionLayout;
    }

    public final void a() {
        int i9 = this.c;
        MotionLayout motionLayout = this.f1116e;
        if (i9 != -1 || this.d != -1) {
            if (i9 == -1) {
                motionLayout.y(this.d);
            } else {
                int i10 = this.d;
                if (i10 == -1) {
                    motionLayout.setState(i9, -1, -1);
                } else {
                    motionLayout.w(i9, i10);
                }
            }
            motionLayout.setState(MotionLayout.TransitionState.SETUP);
        }
        if (Float.isNaN(this.f1115b)) {
            if (Float.isNaN(this.f1114a)) {
                return;
            }
            motionLayout.setProgress(this.f1114a);
        } else {
            motionLayout.v(this.f1114a, this.f1115b);
            this.f1114a = Float.NaN;
            this.f1115b = Float.NaN;
            this.c = -1;
            this.d = -1;
        }
    }
}
