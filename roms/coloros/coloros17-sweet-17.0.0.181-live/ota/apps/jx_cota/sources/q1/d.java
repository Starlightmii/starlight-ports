package q1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.airbnb.lottie.j;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ValueAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f8405l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet f8396a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f8397b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArraySet f8398c = new CopyOnWriteArraySet();
    public float d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8399e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8400f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8401g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8402h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8403i = 0;
    public float j = -2.14748365E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8404k = 2.14748365E9f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8406m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8407n = false;

    public final float a() {
        j jVar = this.f8405l;
        if (jVar == null) {
            return 0.0f;
        }
        float f2 = this.f8402h;
        float f10 = jVar.f2823l;
        return (f2 - f10) / (jVar.f2824m - f10);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f8397b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f8398c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f8396a.add(animatorUpdateListener);
    }

    public final float b() {
        j jVar = this.f8405l;
        if (jVar == null) {
            return 0.0f;
        }
        float f2 = this.f8404k;
        return f2 == 2.14748365E9f ? jVar.f2824m : f2;
    }

    public final float c() {
        j jVar = this.f8405l;
        if (jVar == null) {
            return 0.0f;
        }
        float f2 = this.j;
        return f2 == -2.14748365E9f ? jVar.f2823l : f2;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f8397b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        e(d());
        g(true);
    }

    public final boolean d() {
        return this.d < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z10 = false;
        if (this.f8406m) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        j jVar = this.f8405l;
        if (jVar == null || !this.f8406m) {
            return;
        }
        long j3 = this.f8400f;
        float fAbs = (j3 != 0 ? j - j3 : 0L) / ((1.0E9f / jVar.f2825n) / Math.abs(this.d));
        float f2 = this.f8401g;
        if (d()) {
            fAbs = -fAbs;
        }
        float f10 = f2 + fAbs;
        float fC = c();
        float fB = b();
        PointF pointF = f.f8409a;
        if (f10 >= fC && f10 <= fB) {
            z10 = true;
        }
        float f11 = this.f8401g;
        float fB2 = f.b(f10, c(), b());
        this.f8401g = fB2;
        if (this.f8407n) {
            fB2 = (float) Math.floor(fB2);
        }
        this.f8402h = fB2;
        this.f8400f = j;
        if (!this.f8407n || this.f8401g != f11) {
            f();
        }
        if (!z10) {
            if (getRepeatCount() == -1 || this.f8403i < getRepeatCount()) {
                Iterator it = this.f8397b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f8403i++;
                if (getRepeatMode() == 2) {
                    this.f8399e = !this.f8399e;
                    this.d = -this.d;
                } else {
                    float fB3 = d() ? b() : c();
                    this.f8401g = fB3;
                    this.f8402h = fB3;
                }
                this.f8400f = j;
            } else {
                float fC2 = this.d < 0.0f ? c() : b();
                this.f8401g = fC2;
                this.f8402h = fC2;
                g(true);
                e(d());
            }
        }
        if (this.f8405l == null) {
            return;
        }
        float f12 = this.f8402h;
        if (f12 < this.j || f12 > this.f8404k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.j), Float.valueOf(this.f8404k), Float.valueOf(this.f8402h)));
        }
    }

    public final void e(boolean z10) {
        Iterator it = this.f8397b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z10);
        }
    }

    public final void f() {
        Iterator it = this.f8396a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void g(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f8406m = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fC;
        float fB;
        float fC2;
        if (this.f8405l == null) {
            return 0.0f;
        }
        if (d()) {
            fC = b() - this.f8402h;
            fB = b();
            fC2 = c();
        } else {
            fC = this.f8402h - c();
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
        j jVar = this.f8405l;
        if (jVar == null) {
            return 0L;
        }
        return (long) jVar.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void h(float f2) {
        if (this.f8401g == f2) {
            return;
        }
        float fB = f.b(f2, c(), b());
        this.f8401g = fB;
        if (this.f8407n) {
            fB = (float) Math.floor(fB);
        }
        this.f8402h = fB;
        this.f8400f = 0L;
        f();
    }

    public final void i(float f2, float f10) {
        if (f2 > f10) {
            throw new IllegalArgumentException("minFrame (" + f2 + ") must be <= maxFrame (" + f10 + ")");
        }
        j jVar = this.f8405l;
        float f11 = jVar == null ? -3.4028235E38f : jVar.f2823l;
        float f12 = jVar == null ? Float.MAX_VALUE : jVar.f2824m;
        float fB = f.b(f2, f11, f12);
        float fB2 = f.b(f10, f11, f12);
        if (fB == this.j && fB2 == this.f8404k) {
            return;
        }
        this.j = fB;
        this.f8404k = fB2;
        h((int) f.b(this.f8402h, fB, fB2));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f8406m;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f8397b.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.f8396a.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f8397b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f8398c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f8396a.remove(animatorUpdateListener);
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
    public final void setRepeatMode(int i7) {
        super.setRepeatMode(i7);
        if (i7 == 2 || !this.f8399e) {
            return;
        }
        this.f8399e = false;
        this.d = -this.d;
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
