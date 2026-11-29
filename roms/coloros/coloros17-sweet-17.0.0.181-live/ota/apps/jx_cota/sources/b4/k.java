package b4;

import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class k extends i implements y3.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final boolean f2568t = Log.isLoggable("COUIPressAnimatorUnit", 3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final PathInterpolator f2569u = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y3.h f2570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f2571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c4.g f2575s;

    @Override // b4.f
    public final String b() {
        return "COUIPressAnimatorUnit";
    }

    @Override // b4.f
    public final void c(o oVar) {
        oVar.c(this.f2572p, 4);
        oVar.c(this.f2572p, 5);
        if (f2568t) {
            Log.d("COUIPressAnimatorUnit", "contribute mScale: " + this.f2572p);
        }
    }

    @Override // b4.f
    public void cancel() {
        u(this.f2570n);
        this.f2570n.c();
        this.f2565l = false;
    }

    @Override // b4.i, b4.f
    public final void e(boolean z10) {
        super.e(z10);
        if (z10) {
            v();
            return;
        }
        u(this.f2570n);
        this.f2572p = 1.0f;
        this.f2570n.n();
        this.f2565l = false;
    }

    @Override // b4.i
    public final float i() {
        return 0.0f;
    }

    @Override // b4.i
    public final float j() {
        return 0.0f;
    }

    @Override // b4.i
    public final void k(int i7, int i10) {
        w wVar = this.f2557b;
        if (wVar != null) {
            this.f2556a = wVar.d;
        }
        if (wVar != null) {
            this.f2575s = wVar.c();
        }
    }

    @Override // b4.i
    public final void n(MotionEvent motionEvent) {
        p(motionEvent, 0.0f, 0.0f);
    }

    @Override // b4.i
    public final void o(MotionEvent motionEvent) {
        super.o(motionEvent);
        this.f2565l = true;
        y3.h hVar = this.f2570n;
        if (!hVar.f10770h) {
            t(hVar);
        }
        this.f2570n.f10778y.b(y(0));
        this.f2570n.f10778y.a(w(0));
        this.f2570n.k(x());
        if (f2568t) {
            Log.d("COUIPressAnimatorUnit", "handleTouchDown mPressScaleAmountData: " + x());
        }
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        if (!this.f2570n.f10770h) {
            if (f2568t) {
                Log.d("COUIPressAnimatorUnit", "onAnimationEnd: " + f2 + " velocity = " + f10);
            }
            this.f2565l = false;
            y3.c cVar = this.f2564k;
            if (cVar != null) {
                cVar.g(this, z10, f2, f10);
            }
        }
        gVar.f(this);
    }

    @Override // b4.i
    public final void p(MotionEvent motionEvent, float f2, float f10) {
        if (this.f2565l) {
            v();
        }
        if (f2568t) {
            Log.d("COUIPressAnimatorUnit", "handleTouchUp: " + this.f2570n.f10770h);
        }
        this.f2563i = 0.0f;
        this.j = 0.0f;
        this.d = -1;
    }

    @Override // b4.i
    public void q(float f2, float f10, float f11, float f12) {
    }

    @Override // b4.i
    public final void r() {
        this.f2575s = this.f2557b.c();
        y3.h hVarL = i.l(this, y(0), w(0), new a9.a(1, this), new b(2));
        this.f2570n = hVarL;
        hVarL.h(0.001f);
        this.f2570n.a(new j(0, this));
    }

    @Override // b4.i
    public final void s() {
        e(false);
    }

    public final void v() {
        y3.h hVar = this.f2570n;
        if (!hVar.f10770h) {
            t(hVar);
        }
        this.f2570n.f10778y.b(y(1));
        this.f2570n.f10778y.a(w(1));
        this.f2570n.a(this);
        this.f2570n.k(1.0f);
    }

    public final float w(int i7) {
        c4.g gVar = this.f2575s;
        if (gVar == null) {
            return 0.35f;
        }
        return (i7 == 1 || i7 == 3) ? this.f2575s.d() : gVar.a();
    }

    public final float x() {
        float f2 = this.f2561g * this.f2562h;
        if (f2 <= 0.0f) {
            return 1.0f;
        }
        float f10 = this.f2573q;
        if (f2 <= f10) {
            return 0.8f;
        }
        float f11 = this.f2574r;
        if (f2 >= f11) {
            return 0.94f;
        }
        float f12 = f11 - f10;
        return ((f12 > 0.0f ? f2569u.getInterpolation((f2 - f10) / f12) : 1.0f) * 0.13999999f) + 0.8f;
    }

    public final float y(int i7) {
        c4.g gVar = this.f2575s;
        if (gVar == null) {
            return 0.2f;
        }
        return (i7 == 1 || i7 == 3) ? this.f2575s.b() : gVar.c();
    }
}
