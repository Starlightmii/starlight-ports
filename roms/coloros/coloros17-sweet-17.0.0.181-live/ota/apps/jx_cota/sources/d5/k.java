package d5;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes.dex */
public class k extends OverScroller implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static float f5477l = 12.19f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f5478m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static float f5479n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f5481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f5482c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5487i;
    public final g j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a6.a f5488k;

    static {
        f5478m = w4.a.f10032b || Log.isLoggable("SpringOverScroller", 3);
    }

    public k(Context context) {
        super(context, null);
        this.d = 2;
        this.f5483e = true;
        this.f5486h = 1.0f;
        this.f5488k = new a6.a(1, this);
        this.f5480a = new j();
        this.f5481b = new j();
        this.f5482c = new h();
        f5479n = 0.016f;
        this.j = new g(false);
    }

    @Override // d5.c
    public final void a(int i7) {
    }

    @Override // android.widget.OverScroller, d5.c
    public final void abortAnimation() {
        if (f5478m) {
            Log.d("SpringOverScroller", "abortAnimation", new Throwable());
        }
        this.d = 2;
        this.f5480a.k();
        this.f5481b.k();
        this.f5487i = true;
        this.j.b(false);
    }

    @Override // d5.c
    public final float b() {
        return (float) this.f5480a.d.f106b;
    }

    @Override // d5.c
    public final int c() {
        return (int) Math.round(this.f5480a.d.f105a);
    }

    @Override // android.widget.OverScroller, d5.c
    public final boolean computeScrollOffset() {
        if (h()) {
            this.f5487i = this.f5480a.A && this.f5481b.A;
            return false;
        }
        int i7 = this.d;
        if (i7 != 0) {
            if (i7 == 1 && !this.f5480a.n() && !this.f5481b.n()) {
                abortAnimation();
            }
            return true;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        j jVar = this.f5480a;
        long j = jCurrentAnimationTimeMillis - jVar.f5464n;
        int i10 = jVar.f5462l;
        if (j < i10) {
            float interpolation = this.f5482c.getInterpolation(j / i10);
            this.f5480a.o(interpolation);
            this.f5481b.o(interpolation);
            return true;
        }
        jVar.o(1.0f);
        this.f5481b.o(1.0f);
        abortAnimation();
        return true;
    }

    @Override // d5.c
    public final int d() {
        return (int) this.f5481b.j;
    }

    @Override // d5.c
    public final void e(Interpolator interpolator) {
        if (interpolator == null) {
            this.f5482c = new h();
        } else {
            this.f5482c = interpolator;
        }
    }

    @Override // d5.c
    public final void f(float f2) {
        this.f5480a.d.f106b = f2;
    }

    @Override // android.widget.OverScroller, d5.c
    public final void fling(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        l(i7, i10, i11, i12);
    }

    @Override // d5.c
    public final float g() {
        return (float) this.f5481b.d.f106b;
    }

    @Override // android.widget.OverScroller
    public final float getCurrVelocity() {
        double d = this.f5480a.d.f106b;
        double d2 = this.f5481b.d.f106b;
        return (int) Math.sqrt((d2 * d2) + (d * d));
    }

    @Override // d5.c
    public final boolean h() {
        boolean zI = this.f5480a.i();
        boolean zI2 = this.f5481b.i();
        if (f5478m) {
            StringBuilder sb = new StringBuilder("scrollX is rest: ");
            sb.append(this.f5480a.i());
            sb.append("  scrollY is rest: ");
            sb.append(this.f5481b.i());
            sb.append("  mMode = ");
            a0.c.y(sb, this.d, "SpringOverScroller");
        }
        return zI && zI2 && this.d != 0;
    }

    @Override // d5.c
    public final int i() {
        return (int) this.f5480a.j;
    }

    @Override // d5.c
    public final int j() {
        return (int) Math.round(this.f5481b.d.f105a);
    }

    @Override // d5.c
    public final void k(float f2) {
        this.f5481b.d.f106b = f2;
    }

    public final void l(int i7, int i10, int i11, int i12) {
        if (f5478m) {
            StringBuilder sbR = a0.c.r("fling startX = ", i7, i10, " startY = ", " velocityX = ");
            sbR.append(i11);
            sbR.append(" velocityY = ");
            sbR.append(i12);
            Log.d("SpringOverScroller", sbR.toString(), new Throwable());
        }
        this.d = 1;
        this.f5480a.f(i7, m(i11));
        this.f5481b.f(i10, m(i12));
        this.j.b(true);
    }

    public final int m(int i7) {
        if (this.f5483e) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i10 = this.f5484f;
            if (i10 > 0) {
                if (jCurrentTimeMillis - this.f5485g > 500 || i7 < 8000) {
                    this.f5485g = 0L;
                    this.f5484f = 0;
                    this.f5486h = 1.0f;
                    return i7;
                }
                this.f5485g = jCurrentTimeMillis;
                int i11 = i10 + 1;
                this.f5484f = i11;
                if (i11 > 4) {
                    float f2 = this.f5486h * 1.4f;
                    this.f5486h = f2;
                    return Math.max(-70000, Math.min((int) (i7 * f2), 70000));
                }
            } else if (i10 == 0) {
                this.f5484f = i10 + 1;
                this.f5485g = jCurrentTimeMillis;
            }
        }
        return i7;
    }

    public final void n(float f2) {
        this.f5480a.f5469s = f2;
        this.f5481b.f5469s = f2;
    }

    @Override // android.widget.OverScroller, d5.c
    public final void notifyHorizontalEdgeReached(int i7, int i10, int i11) {
        j jVar = this.f5480a;
        a6.c cVar = jVar.d;
        cVar.f105a = i7;
        a6.c cVar2 = jVar.f5456e;
        cVar2.f105a = 0.0d;
        cVar2.f106b = 0.0d;
        a6.c cVar3 = jVar.f5457f;
        cVar3.f105a = i10;
        cVar3.f106b = cVar.f106b;
        springBack(i7, 0, 0, i10, 0, 0);
    }

    @Override // android.widget.OverScroller, d5.c
    public final void notifyVerticalEdgeReached(int i7, int i10, int i11) {
        j jVar = this.f5481b;
        a6.c cVar = jVar.d;
        cVar.f105a = i7;
        a6.c cVar2 = jVar.f5456e;
        cVar2.f105a = 0.0d;
        cVar2.f106b = 0.0d;
        a6.c cVar3 = jVar.f5457f;
        cVar3.f105a = i10;
        cVar3.f106b = cVar.f106b;
        springBack(0, i7, 0, 0, 0, i10);
    }

    public final void o() {
        if (f5478m) {
            Log.d("SpringOverScroller", "removeChoreographerCallback: remove Callback");
        }
        Choreographer choreographer = Choreographer.getInstance();
        a6.a aVar = this.f5488k;
        choreographer.removeFrameCallback(aVar);
        if (f5478m) {
            Log.d("SpringOverScroller", "postChoreographerCallback: post Callback");
        }
        Choreographer.getInstance().postFrameCallback(aVar);
        this.f5487i = false;
        this.f5480a.A = false;
        this.f5481b.A = false;
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i7, int i10, int i11, int i12, int i13, int i14) {
        if (f5478m) {
            StringBuilder sbR = a0.c.r("springBack startX = ", i7, i10, " startY = ", " minX = ");
            okio.a.t(sbR, i11, " minY = ", i13, " maxY = ");
            sbR.append(i14);
            Log.d("SpringOverScroller", sbR.toString(), new Throwable());
        }
        boolean zM = this.f5480a.m(i7, i11, i12, false);
        boolean zM2 = this.f5481b.m(i10, i13, i14, false);
        if (zM || zM2) {
            this.d = 1;
        }
        return zM || zM2;
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i7, int i10, int i11, int i12) {
        startScroll(i7, i10, i11, i12, 250);
    }

    @Override // android.widget.OverScroller
    public final void fling(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        l(i7, i10, i11, i12);
    }

    @Override // android.widget.OverScroller, d5.c
    public final void startScroll(int i7, int i10, int i11, int i12, int i13) {
        if (f5478m) {
            StringBuilder sbR = a0.c.r("startScroll startX = ", i7, i10, " startY = ", " dx = ");
            okio.a.t(sbR, i11, " dy = ", i12, " duration = ");
            sbR.append(i13);
            Log.d("SpringOverScroller", sbR.toString(), new Throwable());
        }
        this.d = 0;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        j jVar = this.f5480a;
        jVar.f5461k = i7;
        int i14 = i7 + i11;
        jVar.f5463m = i14;
        jVar.j = i14;
        jVar.f5462l = i13;
        jVar.f5464n = jCurrentAnimationTimeMillis;
        a6.c cVar = jVar.f5454b;
        if (cVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        jVar.f5453a = cVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        jVar.f5472v = jElapsedRealtime;
        jVar.f5473w = jElapsedRealtime;
        j jVar2 = this.f5481b;
        jVar2.f5461k = i10;
        int i15 = i10 + i12;
        jVar2.f5463m = i15;
        jVar2.j = i15;
        jVar2.f5462l = i13;
        jVar2.f5464n = jCurrentAnimationTimeMillis;
        a6.c cVar2 = jVar2.f5454b;
        if (cVar2 == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        jVar2.f5453a = cVar2;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        jVar2.f5472v = jElapsedRealtime2;
        jVar2.f5473w = jElapsedRealtime2;
        this.j.b(true);
    }
}
