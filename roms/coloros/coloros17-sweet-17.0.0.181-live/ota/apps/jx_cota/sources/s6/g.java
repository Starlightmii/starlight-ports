package s6;

import android.animation.ObjectAnimator;
import androidx.appcompat.widget.f3;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class g extends l.k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f8988l = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f8989m = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f8990n = {TarArchiveEntry.MILLIS_PER_SECOND, 2350, 3700, 5050};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f3 f8991o = new f3(Float.class, "animationFraction", 12);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f3 f8992p = new f3(Float.class, "completeEndFraction", 13);
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f8993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v0.a f8994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f8995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8997i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f8998k;

    public g(h hVar) {
        super(1);
        this.f8996h = 0;
        this.f8998k = null;
        this.f8995g = hVar;
        this.f8994f = new v0.a(1);
    }

    @Override // l.k
    public final void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // l.k
    public final void l() {
        this.f8996h = 0;
        ((int[]) this.f6866c)[0] = pa.e.c(this.f8995g.f8980c[0], ((m) this.f6864a).j);
        this.j = 0.0f;
    }

    @Override // l.k
    public final void m(c cVar) {
        this.f8998k = cVar;
    }

    @Override // l.k
    public final void n() {
        ObjectAnimator objectAnimator = this.f8993e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (((m) this.f6864a).isVisible()) {
            this.f8993e.start();
        } else {
            a();
        }
    }

    @Override // l.k
    public final void p() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8991o, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new f(this, 0));
        }
        if (this.f8993e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f8992p, 0.0f, 1.0f);
            this.f8993e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f8993e.setInterpolator(this.f8994f);
            this.f8993e.addListener(new f(this, 1));
        }
        this.f8996h = 0;
        ((int[]) this.f6866c)[0] = pa.e.c(this.f8995g.f8980c[0], ((m) this.f6864a).j);
        this.j = 0.0f;
        this.d.start();
    }

    @Override // l.k
    public final void r() {
        this.f8998k = null;
    }
}
