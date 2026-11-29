package t;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9256a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9257b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9258c;
    public final /* synthetic */ MotionLayout d;

    public q(MotionLayout motionLayout) {
        this.d = motionLayout;
    }

    @Override // t.o
    public final float a() {
        return this.d.d;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        float f10 = this.f9256a;
        MotionLayout motionLayout = this.d;
        if (f10 > 0.0f) {
            float f11 = this.f9258c;
            if (f10 / f11 < f2) {
                f2 = f10 / f11;
            }
            motionLayout.d = f10 - (f11 * f2);
            return ((f10 * f2) - (((f11 * f2) * f2) / 2.0f)) + this.f9257b;
        }
        float f12 = this.f9258c;
        if ((-f10) / f12 < f2) {
            f2 = (-f10) / f12;
        }
        motionLayout.d = (f12 * f2) + f10;
        return (((f12 * f2) * f2) / 2.0f) + (f10 * f2) + this.f9257b;
    }
}
