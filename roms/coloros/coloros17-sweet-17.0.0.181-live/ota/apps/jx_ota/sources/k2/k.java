package k2;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes.dex */
public class k extends OverScroller implements d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static float f10682l = 12.19f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f10683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static float f10684n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f10686b;
    public Interpolator c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u8.a f10692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.a f10693k;

    static {
        f10683m = e2.a.f8630b || Log.isLoggable("SpringOverScroller", 3);
    }

    public k(Context context) {
        super(context, null);
        this.d = 2;
        this.f10687e = true;
        this.f10690h = 1.0f;
        this.f10693k = new androidx.dynamicanimation.animation.a(this, 2);
        this.f10685a = new j();
        this.f10686b = new j();
        this.c = new g();
        f10684n = 0.016f;
        this.f10692j = new u8.a(false);
    }

    @Override // k2.d
    public final float a() {
        return (float) this.f10685a.d.f10656b;
    }

    @Override // android.widget.OverScroller, k2.d
    public final void abortAnimation() {
        if (f10683m) {
            Log.d("SpringOverScroller", "abortAnimation", new Throwable());
        }
        this.d = 2;
        this.f10685a.k();
        this.f10686b.k();
        this.f10691i = true;
        this.f10692j.e(false);
    }

    @Override // k2.d
    public final int b() {
        return (int) Math.round(this.f10685a.d.f10655a);
    }

    @Override // k2.d
    public final int c() {
        return (int) this.f10686b.f10666j;
    }

    @Override // android.widget.OverScroller, k2.d
    public final boolean computeScrollOffset() {
        if (g()) {
            this.f10691i = this.f10685a.A && this.f10686b.A;
            return false;
        }
        int i9 = this.d;
        if (i9 == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            j jVar = this.f10685a;
            long j2 = jCurrentAnimationTimeMillis - jVar.f10670n;
            int i10 = jVar.f10668l;
            if (j2 < i10) {
                float interpolation = this.c.getInterpolation(j2 / i10);
                this.f10685a.o(interpolation);
                this.f10686b.o(interpolation);
            } else {
                jVar.o(1.0f);
                this.f10686b.o(1.0f);
                abortAnimation();
            }
        } else if (i9 == 1 && !this.f10685a.n() && !this.f10686b.n()) {
            abortAnimation();
        }
        return true;
    }

    @Override // k2.d
    public final void d(Interpolator interpolator) {
        if (interpolator == null) {
            this.c = new g();
        } else {
            this.c = interpolator;
        }
    }

    @Override // k2.d
    public final void e(float f3) {
        this.f10685a.d.f10656b = f3;
    }

    @Override // k2.d
    public final float f() {
        return (float) this.f10686b.d.f10656b;
    }

    @Override // android.widget.OverScroller, k2.d
    public final void fling(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        k(i9, i10, i11, i12);
    }

    @Override // k2.d
    public final boolean g() {
        boolean zI = this.f10685a.i();
        boolean zI2 = this.f10686b.i();
        if (f10683m) {
            Log.d("SpringOverScroller", "scrollX is rest: " + this.f10685a.i() + "  scrollY is rest: " + this.f10686b.i() + "  mMode = " + this.d);
        }
        return zI && zI2 && this.d != 0;
    }

    @Override // android.widget.OverScroller
    public final float getCurrVelocity() {
        double d = this.f10685a.d.f10656b;
        double d10 = this.f10686b.d.f10656b;
        return (int) Math.sqrt((d10 * d10) + (d * d));
    }

    @Override // k2.d
    public final int h() {
        return (int) this.f10685a.f10666j;
    }

    @Override // k2.d
    public final int i() {
        return (int) Math.round(this.f10686b.d.f10655a);
    }

    public final boolean isScrollingInDirection(float f3, float f10) {
        j jVar = this.f10685a;
        int i9 = (int) (jVar.f10666j - jVar.f10665i);
        j jVar2 = this.f10686b;
        return !isFinished() && Math.signum(f3) == Math.signum((float) i9) && Math.signum(f10) == Math.signum((float) ((int) (jVar2.f10666j - jVar2.f10665i)));
    }

    @Override // k2.d
    public final void j(float f3) {
        this.f10686b.d.f10656b = f3;
    }

    public final void k(int i9, int i10, int i11, int i12) {
        if (f10683m) {
            StringBuilder sbT = androidx.view.e.t("fling startX = ", i9, " startY = ", i10, " velocityX = ");
            sbT.append(i11);
            sbT.append(" velocityY = ");
            sbT.append(i12);
            Log.d("SpringOverScroller", sbT.toString(), new Throwable());
        }
        this.d = 1;
        this.f10685a.f(i9, l(i11));
        this.f10686b.f(i10, l(i12));
        this.f10692j.e(true);
    }

    public final int l(int i9) {
        if (!this.f10687e) {
            return i9;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = this.f10688f;
        if (i10 <= 0) {
            if (i10 != 0) {
                return i9;
            }
            this.f10688f = i10 + 1;
            this.f10689g = jCurrentTimeMillis;
            return i9;
        }
        if (jCurrentTimeMillis - this.f10689g > 500 || i9 < 8000) {
            this.f10689g = 0L;
            this.f10688f = 0;
            this.f10690h = 1.0f;
            return i9;
        }
        this.f10689g = jCurrentTimeMillis;
        int i11 = i10 + 1;
        this.f10688f = i11;
        if (i11 <= 4) {
            return i9;
        }
        float f3 = this.f10690h * 1.4f;
        this.f10690h = f3;
        return Math.max(-70000, Math.min((int) (i9 * f3), 70000));
    }

    public final void m(float f3) {
        this.f10685a.f10675s = f3;
        this.f10686b.f10675s = f3;
    }

    public final void n() {
        if (f10683m) {
            Log.d("SpringOverScroller", "removeChoreographerCallback: remove Callback");
        }
        Choreographer choreographer = Choreographer.getInstance();
        androidx.dynamicanimation.animation.a aVar = this.f10693k;
        choreographer.removeFrameCallback(aVar);
        if (f10683m) {
            Log.d("SpringOverScroller", "postChoreographerCallback: post Callback");
        }
        Choreographer.getInstance().postFrameCallback(aVar);
        this.f10691i = false;
        this.f10685a.A = false;
        this.f10686b.A = false;
    }

    @Override // android.widget.OverScroller, k2.d
    public final void notifyHorizontalEdgeReached(int i9, int i10, int i11) {
        j jVar = this.f10685a;
        h hVar = jVar.d;
        hVar.f10655a = i9;
        h hVar2 = jVar.f10661e;
        hVar2.f10655a = 0.0d;
        hVar2.f10656b = 0.0d;
        h hVar3 = jVar.f10662f;
        hVar3.f10655a = i10;
        hVar3.f10656b = hVar.f10656b;
        springBack(i9, 0, 0, i10, 0, 0);
    }

    @Override // android.widget.OverScroller, k2.d
    public final void notifyVerticalEdgeReached(int i9, int i10, int i11) {
        j jVar = this.f10686b;
        h hVar = jVar.d;
        hVar.f10655a = i9;
        h hVar2 = jVar.f10661e;
        hVar2.f10655a = 0.0d;
        hVar2.f10656b = 0.0d;
        h hVar3 = jVar.f10662f;
        hVar3.f10655a = i10;
        hVar3.f10656b = hVar.f10656b;
        springBack(0, i9, 0, 0, 0, i10);
    }

    @Override // k2.d
    public final void setFinalX(int i9) {
    }

    public final void setFinalY(int i9) {
    }

    @Override // android.widget.OverScroller
    public final boolean springBack(int i9, int i10, int i11, int i12, int i13, int i14) {
        if (f10683m) {
            StringBuilder sbT = androidx.view.e.t("springBack startX = ", i9, " startY = ", i10, " minX = ");
            androidx.view.e.A(sbT, i11, " minY = ", i13, " maxY = ");
            sbT.append(i14);
            Log.d("SpringOverScroller", sbT.toString(), new Throwable());
        }
        boolean zM = this.f10685a.m(i9, i11, i12, false);
        boolean zM2 = this.f10686b.m(i10, i13, i14, false);
        if (zM || zM2) {
            this.d = 1;
        }
        return zM || zM2;
    }

    @Override // android.widget.OverScroller
    public final void startScroll(int i9, int i10, int i11, int i12) {
        startScroll(i9, i10, i11, i12, 250);
    }

    @Override // android.widget.OverScroller
    public final void fling(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        k(i9, i10, i11, i12);
    }

    @Override // android.widget.OverScroller, k2.d
    public final void startScroll(int i9, int i10, int i11, int i12, int i13) {
        if (f10683m) {
            StringBuilder sbT = androidx.view.e.t("startScroll startX = ", i9, " startY = ", i10, " dx = ");
            androidx.view.e.A(sbT, i11, " dy = ", i12, " duration = ");
            sbT.append(i13);
            Log.d("SpringOverScroller", sbT.toString(), new Throwable());
        }
        this.d = 0;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        j jVar = this.f10685a;
        jVar.f10667k = i9;
        int i14 = i9 + i11;
        jVar.f10669m = i14;
        jVar.f10666j = i14;
        jVar.f10668l = i13;
        jVar.f10670n = jCurrentAnimationTimeMillis;
        h hVar = jVar.f10660b;
        if (hVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        jVar.f10659a = hVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        jVar.f10678v = jElapsedRealtime;
        jVar.f10679w = jElapsedRealtime;
        j jVar2 = this.f10686b;
        jVar2.f10667k = i10;
        int i15 = i10 + i12;
        jVar2.f10669m = i15;
        jVar2.f10666j = i15;
        jVar2.f10668l = i13;
        jVar2.f10670n = jCurrentAnimationTimeMillis;
        h hVar2 = jVar2.f10660b;
        if (hVar2 == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        jVar2.f10659a = hVar2;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        jVar2.f10678v = jElapsedRealtime2;
        jVar2.f10679w = jElapsedRealtime2;
        this.f10692j.e(true);
    }
}
