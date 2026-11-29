package l8;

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

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.oplus.anim.a f11403s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet f11393a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f11394b = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11395e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11396f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11397g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11398h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11399i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11400j = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11401p = -2.14748365E9f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f11402r = 2.14748365E9f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f11404t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11405u = false;

    public a() {
        this.d = "";
        this.d = f.d();
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f11394b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f11393a.add(animatorUpdateListener);
    }

    public final float b() {
        com.oplus.anim.a aVar = this.f11403s;
        if (aVar == null) {
            return 0.0f;
        }
        float f3 = this.f11399i;
        float f10 = aVar.f7245k;
        return (f3 - f10) / (aVar.f7246l - f10);
    }

    public final float c() {
        com.oplus.anim.a aVar = this.f11403s;
        if (aVar == null) {
            return 0.0f;
        }
        float f3 = this.f11402r;
        return f3 == 2.14748365E9f ? aVar.f7246l : f3;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        f();
        Iterator it = this.f11394b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        h(e());
        j(true);
    }

    public final float d() {
        com.oplus.anim.a aVar = this.f11403s;
        if (aVar == null) {
            return 0.0f;
        }
        float f3 = this.f11401p;
        return f3 == -2.14748365E9f ? aVar.f7245k : f3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        boolean z10 = false;
        if (this.f11404t) {
            j(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        com.oplus.anim.a aVar = this.f11403s;
        if (aVar == null || !this.f11404t) {
            return;
        }
        long j3 = this.f11397g;
        float fAbs = (j3 != 0 ? j2 - j3 : 0L) / ((1.0E9f / aVar.f7247m) / Math.abs(this.f11395e));
        float f3 = this.f11398h;
        if (e()) {
            fAbs = -fAbs;
        }
        float f10 = f3 + fAbs;
        float fD = d();
        float fC = c();
        PointF pointF = e.f11409a;
        if (f10 >= fD && f10 <= fC) {
            z10 = true;
        }
        float f11 = this.f11398h;
        float fB = e.b(f10, d(), c());
        this.f11398h = fB;
        if (this.f11405u) {
            fB = (float) Math.floor(fB);
        }
        this.f11399i = fB;
        this.f11397g = j2;
        if (!this.f11405u || this.f11398h != f11) {
            i();
        }
        if (!z10) {
            if (getRepeatCount() == -1 || this.f11400j < getRepeatCount()) {
                g();
                Iterator it = this.f11394b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f11400j++;
                if (getRepeatMode() == 2) {
                    this.f11396f = !this.f11396f;
                    this.f11395e = -this.f11395e;
                } else {
                    float fC2 = e() ? c() : d();
                    this.f11398h = fC2;
                    this.f11399i = fC2;
                }
                this.f11397g = j2;
            } else {
                float fD2 = this.f11395e < 0.0f ? d() : c();
                this.f11398h = fD2;
                this.f11399i = fD2;
                j(true);
                f();
                h(e());
            }
        }
        if (this.f11403s != null) {
            float f12 = this.f11399i;
            if (f12 < this.f11401p || f12 > this.f11402r) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f11401p), Float.valueOf(this.f11402r), Float.valueOf(this.f11399i)));
            }
        }
        re.c.x();
    }

    public final boolean e() {
        return this.f11395e < 0.0f;
    }

    public final void f() {
        if (this.d.isEmpty()) {
            return;
        }
        try {
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    public final void g() {
        String str = this.d;
        if (str.isEmpty()) {
            return;
        }
        try {
            long j2 = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j2, "AnimatorStart " + str);
            Trace.traceEnd(j2);
            Trace.asyncTraceBegin(j2, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fD;
        float fC;
        float fD2;
        if (this.f11403s == null) {
            return 0.0f;
        }
        if (e()) {
            fD = c() - this.f11399i;
            fC = c();
            fD2 = d();
        } else {
            fD = this.f11399i - d();
            fC = c();
            fD2 = d();
        }
        return fD / (fC - fD2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(b());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        com.oplus.anim.a aVar = this.f11403s;
        if (aVar == null) {
            return 0L;
        }
        return (long) aVar.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("EffectiveAnimator does not support getStartDelay.");
    }

    public final void h(boolean z10) {
        Iterator it = this.f11394b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z10);
        }
    }

    public final void i() {
        Iterator it = this.f11393a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f11404t;
    }

    public final void j(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f11404t = false;
        }
    }

    public final void l(float f3) {
        if (this.f11398h == f3) {
            return;
        }
        float fB = e.b(f3, d(), c());
        this.f11398h = fB;
        if (this.f11405u) {
            fB = (float) Math.floor(fB);
        }
        this.f11399i = fB;
        this.f11397g = 0L;
        i();
    }

    public final void n(float f3, float f10) {
        if (f3 > f10) {
            throw new IllegalArgumentException("minFrame (" + f3 + ") must be <= maxFrame (" + f10 + ")");
        }
        com.oplus.anim.a aVar = this.f11403s;
        float f11 = aVar == null ? -3.4028235E38f : aVar.f7245k;
        float f12 = aVar == null ? Float.MAX_VALUE : aVar.f7246l;
        float fB = e.b(f3, f11, f12);
        float fB2 = e.b(f10, f11, f12);
        if (fB == this.f11401p && fB2 == this.f11402r) {
            return;
        }
        this.f11401p = fB;
        this.f11402r = fB2;
        l((int) e.b(this.f11399i, fB, fB2));
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f11394b.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.f11393a.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f11394b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f11393a.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j2) {
        setDuration(j2);
        throw null;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("EffectiveAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i9) {
        super.setRepeatMode(i9);
        if (i9 == 2 || !this.f11396f) {
            return;
        }
        this.f11396f = false;
        this.f11395e = -this.f11395e;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j2) {
        throw new UnsupportedOperationException("EffectiveAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j2) {
        throw new UnsupportedOperationException("EffectiveAnimator does not support setDuration.");
    }
}
