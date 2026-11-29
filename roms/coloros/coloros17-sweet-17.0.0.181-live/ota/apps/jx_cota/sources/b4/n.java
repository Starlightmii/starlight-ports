package b4;

import android.util.Log;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class n extends i implements y3.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f2580s = Log.isLoggable("COUIRubberAnimatorUnit", 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y3.h f2581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public y3.h f2582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c4.h f2585r;

    @Override // b4.f
    public String b() {
        return "COUIRubberAnimatorUnit";
    }

    @Override // b4.f
    public final void c(o oVar) {
        oVar.c(this.f2583p, 1);
        oVar.c(this.f2584q, 2);
    }

    @Override // b4.f
    public void cancel() {
        u(this.f2581n);
        u(this.f2582o);
        this.f2581n.c();
        this.f2582o.c();
        this.f2565l = false;
    }

    @Override // b4.i, b4.f
    public final void e(boolean z10) {
        super.e(z10);
        if (z10) {
            w(0.0f, 0.0f);
            return;
        }
        u(this.f2581n);
        u(this.f2582o);
        this.f2583p = 0.0f;
        this.f2584q = 0.0f;
        this.f2581n.n();
        this.f2582o.n();
        this.f2565l = false;
    }

    @Override // b4.i
    public final float i() {
        float fI = this.f2585r.i();
        if (fI == 0.0f) {
            return 0.0f;
        }
        float fX = x(this.f2583p);
        if (f2580s) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveX = " + fX);
        }
        return fX / fI;
    }

    @Override // b4.i
    public final float j() {
        float fI = this.f2585r.i();
        if (fI == 0.0f) {
            return 0.0f;
        }
        float fX = x(this.f2584q);
        if (f2580s) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveY = " + fX);
        }
        return fX / fI;
    }

    @Override // b4.i
    public final void k(int i7, int i10) {
        w wVar = this.f2557b;
        if (wVar != null) {
            this.f2556a = wVar.d;
        }
        if (wVar != null) {
            this.f2585r = wVar.d();
        }
    }

    @Override // b4.i
    public final void n(MotionEvent motionEvent) {
        p(motionEvent, 0.0f, 0.0f);
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        if (!this.f2581n.f10770h && !this.f2582o.f10770h) {
            if (f2580s) {
                Log.d("COUIRubberAnimatorUnit", "onAnimationEnd: " + f2 + " velocity = " + f10 + " value = " + f2);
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
            w(f2, f10);
        }
        if (f2580s) {
            Log.d("COUIRubberAnimatorUnit", "handleTouchUp: velocityX=" + f2 + " velocityY=" + f10);
        }
        this.f2563i = 0.0f;
        this.j = 0.0f;
        this.d = -1;
    }

    @Override // b4.i
    public final void q(float f2, float f10, float f11, float f12) {
        if (this.f2585r == null) {
            return;
        }
        this.f2565l = true;
        y3.c cVar = this.f2558c;
        if (cVar != null) {
            y3.h hVar = this.f2581n;
            if (!hVar.f10770h) {
                cVar.f(hVar);
            }
            y3.h hVar2 = this.f2582o;
            if (!hVar2.f10770h) {
                this.f2558c.f(hVar2);
            }
        }
        float fI = this.f2585r.i();
        float f13 = f2 * fI;
        float f14 = f10 * fI;
        float fG = this.f2585r.g();
        float fC = this.f2585r.c();
        this.f2581n.f10778y.b(fG);
        this.f2581n.f10778y.a(fC);
        this.f2582o.f10778y.b(fG);
        this.f2582o.f10778y.a(fC);
        float fV = v(f13);
        float fV2 = v(f14);
        this.f2581n.k(fV);
        this.f2582o.k(fV2);
        if (f2580s) {
            Log.d("COUIRubberAnimatorUnit", "handleTouchMove: strength=" + fI + " adjustedDx=" + f13 + " adjustedDy=" + f14);
        }
    }

    @Override // b4.i
    public final void r() {
        c4.h hVarD = this.f2557b.d();
        this.f2585r = hVarD;
        float fG = hVarD.g();
        float fC = this.f2585r.c();
        final int i7 = 0;
        y3.h hVarL = i.l(this, fG, fC, new h(this) { // from class: b4.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f2577b;

            {
                this.f2577b = this;
            }

            @Override // b4.h
            public final void d(Object obj, float f2) {
                switch (i7) {
                    case 0:
                        n nVar = this.f2577b;
                        nVar.f2583p = f2;
                        y3.h hVar = nVar.f2581n;
                        y3.c cVar = nVar.f2558c;
                        if (cVar != null) {
                            cVar.d(hVar);
                        }
                        break;
                    default:
                        n nVar2 = this.f2577b;
                        nVar2.f2584q = f2;
                        y3.h hVar2 = nVar2.f2582o;
                        y3.c cVar2 = nVar2.f2558c;
                        if (cVar2 != null) {
                            cVar2.d(hVar2);
                        }
                        break;
                }
            }
        }, new b(3));
        this.f2581n = hVarL;
        hVarL.h(0.1f);
        final int i10 = 0;
        this.f2581n.a(new y3.e(this) { // from class: b4.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f2579b;

            {
                this.f2579b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i10) {
                    case 0:
                        this.f2579b.u(gVar);
                        break;
                    default:
                        this.f2579b.u(gVar);
                        break;
                }
            }
        });
        final int i11 = 1;
        y3.h hVarL2 = i.l(this, fG, fC, new h(this) { // from class: b4.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f2577b;

            {
                this.f2577b = this;
            }

            @Override // b4.h
            public final void d(Object obj, float f2) {
                switch (i11) {
                    case 0:
                        n nVar = this.f2577b;
                        nVar.f2583p = f2;
                        y3.h hVar = nVar.f2581n;
                        y3.c cVar = nVar.f2558c;
                        if (cVar != null) {
                            cVar.d(hVar);
                        }
                        break;
                    default:
                        n nVar2 = this.f2577b;
                        nVar2.f2584q = f2;
                        y3.h hVar2 = nVar2.f2582o;
                        y3.c cVar2 = nVar2.f2558c;
                        if (cVar2 != null) {
                            cVar2.d(hVar2);
                        }
                        break;
                }
            }
        }, new b(4));
        this.f2582o = hVarL2;
        hVarL2.h(0.1f);
        final int i12 = 1;
        this.f2582o.a(new y3.e(this) { // from class: b4.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f2579b;

            {
                this.f2579b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i12) {
                    case 0:
                        this.f2579b.u(gVar);
                        break;
                    default:
                        this.f2579b.u(gVar);
                        break;
                }
            }
        });
    }

    @Override // b4.i
    public final void s() {
        e(false);
    }

    public final float v(float f2) {
        c4.h hVar = this.f2585r;
        if (hVar == null) {
            return f2;
        }
        float fJ = hVar.j();
        if (f2580s) {
            Log.d("COUIRubberAnimatorUnit", "applyRubberBand: RubberBandMaxDistance=" + this.f2585r.j());
        }
        if (fJ <= 0.0f) {
            return 0.0f;
        }
        return Math.signum(f2) * (1.0f - (1.0f / (((this.f2585r.h() * Math.abs(f2)) / fJ) + 1.0f))) * fJ;
    }

    public final void w(float f2, float f10) {
        if (this.f2585r == null || this.f2556a == null) {
            return;
        }
        y3.c cVar = this.f2558c;
        if (cVar != null) {
            y3.h hVar = this.f2581n;
            if (!hVar.f10770h) {
                cVar.f(hVar);
            }
            y3.h hVar2 = this.f2582o;
            if (!hVar2.f10770h) {
                this.f2558c.f(hVar2);
            }
        }
        this.f2581n.j(this.f2583p);
        this.f2582o.j(this.f2584q);
        float f11 = this.f2585r.f();
        float fE = this.f2585r.e();
        this.f2556a.getClass();
        float fA = this.f2585r.a();
        this.f2581n.f10778y.b(fA);
        this.f2581n.f10778y.a(i.h(f2, fE, f11));
        this.f2582o.f10778y.b(fA);
        this.f2582o.f10778y.a(i.h(f10, fE, f11));
        this.f2581n.a(this);
        this.f2582o.a(this);
        this.f2581n.k(0.0f);
        this.f2582o.k(0.0f);
    }

    public final float x(float f2) {
        c4.h hVar = this.f2585r;
        if (hVar != null) {
            float fJ = hVar.j();
            if (fJ > 0.0f) {
                float fAbs = Math.abs(f2);
                if (fAbs >= fJ) {
                    return fJ;
                }
                float fH = this.f2585r.h();
                float f10 = fJ - fAbs;
                if (fH > 0.0f && f10 > 0.0f) {
                    float f11 = (fJ * fAbs) / (fH * f10);
                    if (f2580s) {
                        Log.d("COUIRubberAnimatorUnit", "inverseRubberBand: translate = " + f2 + " absOffset = " + f11);
                    }
                    return Math.signum(f2) * f11;
                }
            }
        }
        return f2;
    }
}
