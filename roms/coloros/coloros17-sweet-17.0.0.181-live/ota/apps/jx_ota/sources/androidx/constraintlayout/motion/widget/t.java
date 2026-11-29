package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes.dex */
public final class t extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1093a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1094b = 0.0f;
    public float c;
    public final /* synthetic */ MotionLayout d;

    public t(MotionLayout motionLayout) {
        this.d = motionLayout;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.d.c;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        float f10 = this.f1093a;
        MotionLayout motionLayout = this.d;
        if (f10 > 0.0f) {
            float f11 = this.c;
            if (f10 / f11 < f3) {
                f3 = f10 / f11;
            }
            motionLayout.c = f10 - (f11 * f3);
            return ((f10 * f3) - (((f11 * f3) * f3) / 2.0f)) + this.f1094b;
        }
        float f12 = this.c;
        if ((-f10) / f12 < f3) {
            f3 = (-f10) / f12;
        }
        motionLayout.c = (f12 * f3) + f10;
        return (((f12 * f3) * f3) / 2.0f) + (f10 * f3) + this.f1094b;
    }
}
