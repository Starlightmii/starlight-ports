package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class Jf extends ValueAnimator implements Choreographer.FrameCallback {
    public C0346lf m;
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public float e = 1.0f;
    public boolean f = false;
    public long g = 0;
    public float h = 0.0f;
    public float i = 0.0f;
    public int j = 0;
    public float k = -2.14748365E9f;
    public float l = 2.14748365E9f;
    public boolean n = false;
    public boolean o = false;

    public final float a() {
        C0346lf c0346lf = this.m;
        if (c0346lf == null) {
            return 0.0f;
        }
        float f = this.i;
        float f2 = c0346lf.l;
        return (f - f2) / (c0346lf.m - f2);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.c.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.d.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.b.add(animatorUpdateListener);
    }

    public final float b() {
        C0346lf c0346lf = this.m;
        if (c0346lf == null) {
            return 0.0f;
        }
        float f = this.l;
        return f == 2.14748365E9f ? c0346lf.m : f;
    }

    public final float c() {
        C0346lf c0346lf = this.m;
        if (c0346lf == null) {
            return 0.0f;
        }
        float f = this.k;
        return f == -2.14748365E9f ? c0346lf.l : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        e(d());
        g(true);
    }

    public final boolean d() {
        return this.e < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.n) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        C0346lf c0346lf = this.m;
        if (c0346lf == null || !this.n) {
            return;
        }
        long j2 = this.g;
        float fAbs = (j2 != 0 ? j - j2 : 0L) / ((1.0E9f / c0346lf.n) / Math.abs(this.e));
        float f = this.h;
        if (d()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        float fC = c();
        float fB = b();
        PointF pointF = Fg.a;
        if (f2 >= fC && f2 <= fB) {
            z = true;
        }
        float f3 = this.h;
        float fB2 = Fg.b(f2, c(), b());
        this.h = fB2;
        if (this.o) {
            fB2 = (float) Math.floor(fB2);
        }
        this.i = fB2;
        this.g = j;
        if (!this.o || this.h != f3) {
            f();
        }
        if (!z) {
            if (getRepeatCount() == -1 || this.j < getRepeatCount()) {
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.j++;
                if (getRepeatMode() == 2) {
                    this.f = !this.f;
                    this.e = -this.e;
                } else {
                    float fB3 = d() ? b() : c();
                    this.h = fB3;
                    this.i = fB3;
                }
                this.g = j;
            } else {
                float fC2 = this.e < 0.0f ? c() : b();
                this.h = fC2;
                this.i = fC2;
                g(true);
                e(d());
            }
        }
        if (this.m == null) {
            return;
        }
        float f4 = this.i;
        if (f4 < this.k || f4 > this.l) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.k), Float.valueOf(this.l), Float.valueOf(this.i)));
        }
    }

    public final void e(boolean z) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z);
        }
    }

    public final void f() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void g(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.n = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fC;
        float fB;
        float fC2;
        if (this.m == null) {
            return 0.0f;
        }
        if (d()) {
            fC = b() - this.i;
            fB = b();
            fC2 = c();
        } else {
            fC = this.i - c();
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
        C0346lf c0346lf = this.m;
        if (c0346lf == null) {
            return 0L;
        }
        return (long) c0346lf.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void h(float f) {
        if (this.h == f) {
            return;
        }
        float fB = Fg.b(f, c(), b());
        this.h = fB;
        if (this.o) {
            fB = (float) Math.floor(fB);
        }
        this.i = fB;
        this.g = 0L;
        f();
    }

    public final void i(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f2 + ")");
        }
        C0346lf c0346lf = this.m;
        float f3 = c0346lf == null ? -3.4028235E38f : c0346lf.l;
        float f4 = c0346lf == null ? Float.MAX_VALUE : c0346lf.m;
        float fB = Fg.b(f, f3, f4);
        float fB2 = Fg.b(f2, f3, f4);
        if (fB == this.k && fB2 == this.l) {
            return;
        }
        this.k = fB;
        this.l = fB2;
        h((int) Fg.b(this.i, fB, fB2));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.n;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.c.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.b.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.c.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.d.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.b.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j) {
        setDuration(j);
        throw null;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.f) {
            return;
        }
        this.f = false;
        this.e = -this.e;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
