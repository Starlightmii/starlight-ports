package n5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11838a;
    public TimeInterpolator c = null;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11840e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11839b = 150;

    public f(long j2) {
        this.f11838a = j2;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f11838a);
        animator.setDuration(this.f11839b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.d);
            valueAnimator.setRepeatMode(this.f11840e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.c;
        return timeInterpolator != null ? timeInterpolator : a.f11831b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f11838a == fVar.f11838a && this.f11839b == fVar.f11839b && this.d == fVar.d && this.f11840e == fVar.f11840e) {
            return b().getClass().equals(fVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f11838a;
        long j3 = this.f11839b;
        return ((((b().getClass().hashCode() + (((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31)) * 31) + this.d) * 31) + this.f11840e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(f.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f11838a);
        sb2.append(" duration: ");
        sb2.append(this.f11839b);
        sb2.append(" interpolator: ");
        sb2.append(b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.d);
        sb2.append(" repeatMode: ");
        return dc.a.h(sb2, this.f11840e, "}\n");
    }
}
