package e6;

import android.animation.ObjectAnimator;
import androidx.appcompat.widget.g3;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c7.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f8646l = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f8647m = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f8648n = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final g3 f8649o = new g3(Float.class, "animationFraction", 8);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final g3 f8650p = new g3(Float.class, "completeEndFraction", 9);
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f8651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g0.a f8652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f8653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f8657k;

    public g(h hVar) {
        super(1);
        this.f8654h = 0;
        this.f8657k = null;
        this.f8653g = hVar;
        this.f8652f = new g0.a();
    }

    @Override // c7.h
    public final void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // c7.h
    public final void n() {
        this.f8654h = 0;
        ((int[]) this.c)[0] = e9.a.g(this.f8653g.c[0], ((m) this.f2750a).f8677j);
        this.f8656j = 0.0f;
    }

    @Override // c7.h
    public final void r(c cVar) {
        this.f8657k = cVar;
    }

    @Override // c7.h
    public final void s() {
        ObjectAnimator objectAnimator = this.f8651e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (((m) this.f2750a).isVisible()) {
            this.f8651e.start();
        } else {
            a();
        }
    }

    @Override // c7.h
    public final void t() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8649o, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new f(this, 0));
        }
        if (this.f8651e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f8650p, 0.0f, 1.0f);
            this.f8651e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f8651e.setInterpolator(this.f8652f);
            this.f8651e.addListener(new f(this, 1));
        }
        this.f8654h = 0;
        ((int[]) this.c)[0] = e9.a.g(this.f8653g.c[0], ((m) this.f2750a).f8677j);
        this.f8656j = 0.0f;
        this.d.start();
    }

    @Override // c7.h
    public final void v() {
        this.f8657k = null;
    }
}
