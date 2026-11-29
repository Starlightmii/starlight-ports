package b4;

import android.util.Log;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class e extends i implements y3.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final boolean f2547t = Log.isLoggable("COUIDeformAnimatorUnit", 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y3.h f2548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public y3.h f2549o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2550p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f2551q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2552r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c4.f f2553s;

    @Override // b4.f
    public final String b() {
        return "COUIDeformAnimatorUnit";
    }

    @Override // b4.f
    public final void c(o oVar) {
        oVar.c(this.f2551q, 4);
        oVar.c(this.f2552r, 5);
    }

    @Override // b4.f
    public void cancel() {
        u(this.f2548n);
        u(this.f2549o);
        this.f2548n.c();
        this.f2549o.c();
        this.f2565l = false;
    }

    @Override // b4.i, b4.f
    public final void e(boolean z10) {
        super.e(z10);
        if (z10) {
            v(0.0f, 0.0f);
            return;
        }
        u(this.f2548n);
        u(this.f2549o);
        this.f2551q = 1.0f;
        this.f2552r = 1.0f;
        this.f2548n.n();
        this.f2549o.n();
        this.f2565l = false;
    }

    @Override // b4.i
    public final float i() {
        float fB = this.f2553s.b();
        float f2 = this.f2551q;
        float f10 = this.f2552r;
        d dVar = new d(f2, f10, 0);
        boolean z10 = f2 >= f10;
        float fX = z10 ? x(dVar, fB, z10) : 0.0f;
        if (f2547t) {
            Log.d("COUIDeformAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveX = " + fX);
        }
        return fX;
    }

    @Override // b4.i
    public final float j() {
        float fB = this.f2553s.b();
        float f2 = this.f2551q;
        float f10 = this.f2552r;
        d dVar = new d(f2, f10, 0);
        boolean z10 = f2 >= f10;
        float fX = z10 ? 0.0f : x(dVar, fB, z10);
        if (f2547t) {
            Log.d("COUIDeformAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveY = " + fX);
        }
        return fX;
    }

    @Override // b4.i
    public final void k(int i7, int i10) {
        float fMax;
        w wVar = this.f2557b;
        if (wVar != null) {
            this.f2556a = wVar.d;
        }
        if (wVar != null) {
            this.f2553s = wVar.b();
        }
        c4.a aVar = this.f2556a;
        float f2 = 1.0f;
        if (aVar != null && this.f2553s != null) {
            float f10 = this.f2561g;
            float f11 = this.f2562h;
            aVar.getClass();
            this.f2556a.getClass();
            int i11 = (int) (f10 * f11);
            float fMax2 = Math.max(f10, f11);
            float fMin = Math.min(f10, f11);
            if (i11 <= 38416 || fMin == 0.0f) {
                fMax = 1.1f;
            } else {
                double dLog = (((double) 180000) / 1000000.0d) * Math.log(((double) i11) / ((double) 38416));
                fMax = Math.max((0.07000005f * ((float) (1.0f - Math.min(((((double) 40) / 1000.0d) * ((double) ((fMax2 / fMin) - 1.0f))) + dLog, 1.0d)))) + 1.03f, 1.03f);
            }
            f2 = fMax;
            if (f2547t) {
                StringBuilder sb = new StringBuilder("calculateMaxScale SimpleName: ");
                sb.append(this.f2553s.getClass().getSimpleName());
                sb.append(" K1: 180000 K2: 40 maxScale: ");
                this.f2556a.getClass();
                this.f2556a.getClass();
                sb.append(f2);
                sb.append(" origin_maxScale: 1.1");
                this.f2556a.getClass();
                Log.d("COUIDeformAnimatorUnit", sb.toString());
            }
        }
        this.f2550p = f2;
    }

    @Override // b4.i
    public final void n(MotionEvent motionEvent) {
        p(motionEvent, 0.0f, 0.0f);
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        if (!this.f2548n.f10770h && !this.f2549o.f10770h) {
            if (f2547t) {
                Log.d("COUIDeformAnimatorUnit", "onAnimationEnd: " + f2 + " velocity = " + f10);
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
            v(f2, f10);
        }
        this.f2563i = 0.0f;
        this.j = 0.0f;
        this.d = -1;
    }

    @Override // b4.i
    public void q(float f2, float f10, float f11, float f12) {
        d dVarW;
        this.f2565l = true;
        if (this.f2558c != null) {
            y3.h hVar = this.f2548n;
            if (!hVar.f10770h) {
                t(hVar);
            }
            y3.h hVar2 = this.f2549o;
            if (!hVar2.f10770h) {
                t(hVar2);
            }
        }
        c4.f fVar = this.f2553s;
        boolean z10 = f2547t;
        if (fVar == null) {
            dVarW = new d(1.0f, 1.0f, 0);
        } else {
            float fAbs = Math.abs(f2);
            float fAbs2 = Math.abs(f10);
            float fMax = Math.max(0.0f, fAbs);
            float fMax2 = Math.max(0.0f, fAbs2);
            float fB = this.f2553s.b();
            dVarW = w(fMax, fB, true);
            d dVarW2 = w(fMax2, fB, false);
            float f13 = dVarW.f2546c;
            float f14 = dVarW.f2545b;
            float f15 = dVarW2.f2546c;
            float f16 = dVarW2.f2545b;
            if (z10) {
                Log.d("COUIDeformAnimatorUnit", "calculateScaleFactors OriginMaxDragDistance = " + this.f2553s.b() + " maxDragDistance = " + fB + " effectiveDistanceX = " + fMax + " effectiveDistanceY = " + fMax2 + " scaleFactorsX.mSx = " + f14 + " scaleFactorsX.mSy = " + f13 + " scaleFactorsY.mSx = " + f16 + " scaleFactorsY.mSy = " + f15 + " absDx = " + fAbs + " absDy = " + fAbs2);
            }
            float f17 = fMax + fMax2;
            if ((fMax == 0.0f && fMax2 == 0.0f) || f17 == 0.0f) {
                dVarW = new d(1.0f, 1.0f, 0);
            } else if (fMax2 != 0.0f) {
                if (fMax == 0.0f) {
                    dVarW = dVarW2;
                } else {
                    float f18 = fMax / f17;
                    float f19 = fMax2 / f17;
                    float f20 = (f16 * f19) + (f14 * f18);
                    float f21 = (f15 * f19) + (f13 * f18);
                    if (z10) {
                        Log.d("COUIDeformAnimatorUnit", "calculateScaleFactors sx = " + f20 + " sy = " + f21);
                    }
                    dVarW = new d(f20, f21, 0);
                }
            }
        }
        float f22 = dVarW.f2545b;
        this.f2551q = f22;
        y3.h hVar3 = this.f2548n;
        y3.c cVar = this.f2558c;
        if (cVar != null) {
            cVar.d(hVar3);
        }
        float f23 = dVarW.f2546c;
        this.f2552r = f23;
        y3.h hVar4 = this.f2549o;
        y3.c cVar2 = this.f2558c;
        if (cVar2 != null) {
            cVar2.d(hVar4);
        }
        if (z10) {
            Log.d("COUIDeformAnimatorUnit", "handleTouchMove: scaleX=" + f22 + " scaleY=" + f23);
        }
    }

    @Override // b4.i
    public final void r() {
        this.f2553s = this.f2557b.b();
        float fY = y(0);
        c4.f fVar = this.f2553s;
        final int i7 = 0;
        y3.h hVarL = i.l(this, fY, fVar == null ? 0.0f : fVar.d(), new h(this) { // from class: b4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f2540b;

            {
                this.f2540b = this;
            }

            @Override // b4.h
            public final void d(Object obj, float f2) {
                switch (i7) {
                    case 0:
                        e eVar = this.f2540b;
                        eVar.f2551q = f2;
                        y3.h hVar = eVar.f2548n;
                        y3.c cVar = eVar.f2558c;
                        if (cVar != null) {
                            cVar.d(hVar);
                        }
                        break;
                    default:
                        e eVar2 = this.f2540b;
                        eVar2.f2552r = f2;
                        y3.h hVar2 = eVar2.f2549o;
                        y3.c cVar2 = eVar2.f2558c;
                        if (cVar2 != null) {
                            cVar2.d(hVar2);
                        }
                        break;
                }
            }
        }, new b(0));
        this.f2548n = hVarL;
        hVarL.h(0.001f);
        final int i10 = 0;
        this.f2548n.a(new y3.e(this) { // from class: b4.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f2543b;

            {
                this.f2543b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i10) {
                    case 0:
                        this.f2543b.u(gVar);
                        break;
                    default:
                        this.f2543b.u(gVar);
                        break;
                }
            }
        });
        float fY2 = y(0);
        c4.f fVar2 = this.f2553s;
        final int i11 = 1;
        y3.h hVarL2 = i.l(this, fY2, fVar2 != null ? fVar2.d() : 0.0f, new h(this) { // from class: b4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f2540b;

            {
                this.f2540b = this;
            }

            @Override // b4.h
            public final void d(Object obj, float f2) {
                switch (i11) {
                    case 0:
                        e eVar = this.f2540b;
                        eVar.f2551q = f2;
                        y3.h hVar = eVar.f2548n;
                        y3.c cVar = eVar.f2558c;
                        if (cVar != null) {
                            cVar.d(hVar);
                        }
                        break;
                    default:
                        e eVar2 = this.f2540b;
                        eVar2.f2552r = f2;
                        y3.h hVar2 = eVar2.f2549o;
                        y3.c cVar2 = eVar2.f2558c;
                        if (cVar2 != null) {
                            cVar2.d(hVar2);
                        }
                        break;
                }
            }
        }, new b(1));
        this.f2549o = hVarL2;
        hVarL2.h(0.001f);
        final int i12 = 1;
        this.f2549o.a(new y3.e(this) { // from class: b4.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f2543b;

            {
                this.f2543b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i12) {
                    case 0:
                        this.f2543b.u(gVar);
                        break;
                    default:
                        this.f2543b.u(gVar);
                        break;
                }
            }
        });
    }

    @Override // b4.i
    public final void s() {
        e(false);
    }

    public final void v(float f2, float f10) {
        if (this.f2553s == null || this.f2556a == null) {
            return;
        }
        if (this.f2558c != null) {
            y3.h hVar = this.f2548n;
            if (!hVar.f10770h) {
                t(hVar);
            }
            y3.h hVar2 = this.f2549o;
            if (!hVar2.f10770h) {
                t(hVar2);
            }
        }
        float fC = this.f2553s.c();
        float fG = this.f2553s.g();
        this.f2556a.getClass();
        float fY = y(1);
        if (f2547t) {
            Log.d("COUIDeformAnimatorUnit", "handleTouchUp: maxVelocity=0.1 response=" + fY);
        }
        this.f2548n.f10778y.b(fY);
        this.f2548n.f10778y.a(i.h(f2, fC, fG));
        this.f2549o.f10778y.b(fY);
        this.f2549o.f10778y.a(i.h(f10, fC, fG));
        this.f2548n.a(this);
        this.f2549o.a(this);
        this.f2548n.k(1.0f);
        this.f2549o.k(1.0f);
    }

    public final d w(float f2, float f10, boolean z10) {
        if (f2 <= 0.0f) {
            return new d(1.0f, 1.0f, 0);
        }
        float fMin = (f10 <= 0.0f ? 1.0f : Math.min(f2 / f10, 1.0f)) - 1.0f;
        float fC = okio.a.c(this.f2550p, 1.0f, (fMin * fMin * fMin) + 1.0f, 1.0f);
        float f11 = fC > 0.0f ? 1.0f / fC : 1.0f;
        if (f2547t) {
            Log.d("COUIDeformAnimatorUnit", "calculateDirectionScale primaryScale = " + fC + " secondaryScale = " + f11);
        }
        return z10 ? new d(fC, f11, 0) : new d(f11, fC, 0);
    }

    public final float x(d dVar, float f2, boolean z10) {
        float f10 = z10 ? dVar.f2545b : dVar.f2546c;
        if (Float.compare(f10, 1.0f) != 0) {
            float f11 = this.f2550p - 1.0f;
            if (Float.compare(f11, 0.0f) <= 0) {
                return 1.0f;
            }
            float fCbrt = 1.0f - ((float) Math.cbrt(1.0f - Math.min((f10 - 1.0f) / f11, 1.0f)));
            if (f2 > 0.0f) {
                float f12 = fCbrt * f2;
                if (f2547t) {
                    Log.d("COUIDeformAnimatorUnit", "calculateEffectiveDistanceFromScale primaryScale = " + f10 + " effectiveDistance = " + f12);
                }
                return f12;
            }
        }
        return 0.0f;
    }

    public final float y(int i7) {
        c4.f fVar = this.f2553s;
        if (fVar == null) {
            return 0.01f;
        }
        return (i7 == 1 || i7 == 3) ? this.f2553s.f() : fVar.a();
    }
}
