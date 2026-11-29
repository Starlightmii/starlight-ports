package u7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.oplus.wrapper.os.Trace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ValueAnimator implements Choreographer.FrameCallback {
    public final String d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.oplus.anim.a f9676m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet f9666a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f9667b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArraySet f9668c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9669e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9670f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9671g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9672h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9673i = 0.0f;
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9674k = -2.14748365E9f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9675l = 2.14748365E9f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9677n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9678o = false;

    public a() {
        this.d = "";
        this.d = f.d();
    }

    public final float a() {
        com.oplus.anim.a aVar = this.f9676m;
        if (aVar == null) {
            return 0.0f;
        }
        float f2 = this.f9673i;
        float f10 = aVar.f5140k;
        return (f2 - f10) / (aVar.f5141l - f10);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f9667b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f9668c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f9666a.add(animatorUpdateListener);
    }

    public final float b() {
        com.oplus.anim.a aVar = this.f9676m;
        if (aVar == null) {
            return 0.0f;
        }
        float f2 = this.f9675l;
        return f2 == 2.14748365E9f ? aVar.f5141l : f2;
    }

    public final float c() {
        com.oplus.anim.a aVar = this.f9676m;
        if (aVar == null) {
            return 0.0f;
        }
        float f2 = this.f9674k;
        return f2 == -2.14748365E9f ? aVar.f5140k : f2;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        e();
        Iterator it = this.f9667b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        g(d());
        i(true);
    }

    public final boolean d() {
        return this.f9669e < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z10 = false;
        if (this.f9677n) {
            i(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        com.oplus.anim.a aVar = this.f9676m;
        if (aVar == null || !this.f9677n) {
            return;
        }
        long j3 = this.f9671g;
        float fAbs = (j3 != 0 ? j - j3 : 0L) / ((1.0E9f / aVar.f5142m) / Math.abs(this.f9669e));
        float f2 = this.f9672h;
        if (d()) {
            fAbs = -fAbs;
        }
        float f10 = f2 + fAbs;
        float fC = c();
        float fB = b();
        PointF pointF = e.f9682a;
        if (f10 >= fC && f10 <= fB) {
            z10 = true;
        }
        float f11 = this.f9672h;
        float fB2 = e.b(f10, c(), b());
        this.f9672h = fB2;
        if (this.f9678o) {
            fB2 = (float) Math.floor(fB2);
        }
        this.f9673i = fB2;
        this.f9671g = j;
        if (!this.f9678o || this.f9672h != f11) {
            h();
        }
        if (!z10) {
            if (getRepeatCount() == -1 || this.j < getRepeatCount()) {
                f();
                Iterator it = this.f9667b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.j++;
                if (getRepeatMode() == 2) {
                    this.f9670f = !this.f9670f;
                    this.f9669e = -this.f9669e;
                } else {
                    float fB3 = d() ? b() : c();
                    this.f9672h = fB3;
                    this.f9673i = fB3;
                }
                this.f9671g = j;
            } else {
                float fC2 = this.f9669e < 0.0f ? c() : b();
                this.f9672h = fC2;
                this.f9673i = fC2;
                i(true);
                e();
                g(d());
            }
        }
        if (this.f9676m != null) {
            float f12 = this.f9673i;
            if (f12 < this.f9674k || f12 > this.f9675l) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f9674k), Float.valueOf(this.f9675l), Float.valueOf(this.f9673i)));
            }
        }
        pa.d.e();
    }

    public final void e() {
        if (this.d.isEmpty()) {
            return;
        }
        try {
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    public final void f() {
        String str = this.d;
        if (str.isEmpty()) {
            return;
        }
        try {
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "AnimatorStart " + str);
            Trace.traceEnd(j);
            Trace.asyncTraceBegin(j, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    public final void g(boolean z10) {
        Iterator it = this.f9667b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z10);
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fC;
        float fB;
        float fC2;
        if (this.f9676m == null) {
            return 0.0f;
        }
        if (d()) {
            fC = b() - this.f9673i;
            fB = b();
            fC2 = c();
        } else {
            fC = this.f9673i - c();
            fB = b();
            fC2 = c();
        }
        return fC / (fB - fC2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        com.oplus.anim.a aVar = this.f9676m;
        if (aVar == null) {
            return 0L;
        }
        return (long) aVar.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("EffectiveAnimator does not support getStartDelay.");
    }

    public final void h() {
        Iterator it = this.f9666a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void i(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f9677n = false;
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f9677n;
    }

    public final void j(float f2) {
        if (this.f9672h == f2) {
            return;
        }
        float fB = e.b(f2, c(), b());
        this.f9672h = fB;
        if (this.f9678o) {
            fB = (float) Math.floor(fB);
        }
        this.f9673i = fB;
        this.f9671g = 0L;
        h();
    }

    public final void k(float f2, float f10) {
        if (f2 > f10) {
            throw new IllegalArgumentException("minFrame (" + f2 + ") must be <= maxFrame (" + f10 + ")");
        }
        com.oplus.anim.a aVar = this.f9676m;
        float f11 = aVar == null ? -3.4028235E38f : aVar.f5140k;
        float f12 = aVar == null ? Float.MAX_VALUE : aVar.f5141l;
        float fB = e.b(f2, f11, f12);
        float fB2 = e.b(f10, f11, f12);
        if (fB == this.f9674k && fB2 == this.f9675l) {
            return;
        }
        this.f9674k = fB;
        this.f9675l = fB2;
        j((int) e.b(this.f9673i, fB, fB2));
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f9667b.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.f9666a.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f9667b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f9668c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f9666a.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j) {
        setDuration(j);
        throw null;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("EffectiveAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i7) {
        super.setRepeatMode(i7);
        if (i7 == 2 || !this.f9670f) {
            return;
        }
        this.f9670f = false;
        this.f9669e = -this.f9669e;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j) {
        throw new UnsupportedOperationException("EffectiveAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("EffectiveAnimator does not support setDuration.");
    }
}
