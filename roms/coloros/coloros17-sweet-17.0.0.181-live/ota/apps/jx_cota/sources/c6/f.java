package c6;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2701a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f2703c = null;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2704e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2702b = 150;

    public f(long j) {
        this.f2701a = j;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f2701a);
        animator.setDuration(this.f2702b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.d);
            valueAnimator.setRepeatMode(this.f2704e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f2703c;
        return timeInterpolator != null ? timeInterpolator : a.f2693b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f2701a == fVar.f2701a && this.f2702b == fVar.f2702b && this.d == fVar.d && this.f2704e == fVar.f2704e) {
            return b().getClass().equals(fVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f2701a;
        long j3 = this.f2702b;
        return ((((b().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31)) * 31) + this.d) * 31) + this.f2704e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(StringUtils.LF);
        sb.append(f.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f2701a);
        sb.append(" duration: ");
        sb.append(this.f2702b);
        sb.append(" interpolator: ");
        sb.append(b().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.d);
        sb.append(" repeatMode: ");
        return okio.a.l(sb, this.f2704e, "}\n");
    }
}
