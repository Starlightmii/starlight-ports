package j1;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.view.z;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public class c extends g implements g1.f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g1.i f10271p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g1.i f10272q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10273r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10274s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10275t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public k1.e f10276u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10277v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f10278w;
    public float x;

    public final androidx.dynamicanimation.animation.d A(float f3, float f10, float f11, boolean z10) {
        if (f3 > 0.0f && f11 > 0.0f) {
            float fA = androidx.view.e.a(this.f10273r, 1.0f, t.a(f3, f10, f11) / f11, 1.0f);
            float f12 = fA > 0.0f ? 1.0f / fA : 1.0f;
            return z10 ? new androidx.dynamicanimation.animation.d(fA, f12) : new androidx.dynamicanimation.animation.d(f12, fA);
        }
        return new androidx.dynamicanimation.animation.d(1.0f, 1.0f);
    }

    public final void B() {
        k1.e eVar = this.f10276u;
        if (eVar == null) {
            this.f10277v = 0.0f;
            this.f10278w = 1.0f;
            this.x = Float.NaN;
            return;
        }
        float f3 = eVar.c;
        float f10 = eVar.d;
        if (f3 == this.x && f10 == this.f10278w) {
            return;
        }
        this.x = f3;
        this.f10278w = f10;
        Context context = this.f10290k;
        kotlin.jvm.internal.j.g(context, "context");
        this.f10277v = TypedValue.applyDimension(1, f3, context.getResources().getDisplayMetrics());
    }

    @Override // j1.d
    public void cancel() {
        x(this.f10271p);
        x(this.f10272q);
        this.f10271p.c();
        this.f10272q.c();
        this.f10291l = false;
    }

    @Override // j1.d
    public final void d(m mVar) {
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_X, this.f10274s);
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_Y, this.f10275t);
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        if (!(this.f10271p.f9042i || this.f10272q.f9042i)) {
            this.f10291l = false;
        }
        hVar.f(this);
    }

    @Override // j1.g, j1.d
    public final void f(boolean z10) {
        super.f(z10);
        if (z10) {
            z(0.0f, 0.0f);
            return;
        }
        x(this.f10271p);
        x(this.f10272q);
        this.f10274s = 1.0f;
        this.f10275t = 1.0f;
        this.f10271p.n();
        this.f10272q.n();
        this.f10271p.j(this.f10274s);
        this.f10272q.j(this.f10275t);
        this.f10291l = false;
    }

    @Override // j1.g
    public final float j() {
        float f3 = this.f10274s;
        float f10 = this.f10275t;
        boolean z10 = f3 >= f10;
        if (!z10 || this.f10276u == null) {
            return 0.0f;
        }
        if (!z10) {
            f3 = f10;
        }
        if (Float.compare(f3, 1.0f) == 0) {
            return 0.0f;
        }
        float f11 = this.f10273r - 1.0f;
        if (Float.compare(f11, 0.0f) <= 0) {
            return 1.0f;
        }
        float f12 = this.f10277v;
        if (f12 <= 0.0f) {
            return 0.0f;
        }
        return t.c(Math.min((f3 - 1.0f) / f11, 1.0f) * f12, this.f10278w, f12);
    }

    @Override // j1.g
    public final float k() {
        float f3 = this.f10274s;
        float f10 = this.f10275t;
        boolean z10 = f3 >= f10;
        if (z10 || this.f10276u == null) {
            return 0.0f;
        }
        if (!z10) {
            f3 = f10;
        }
        if (Float.compare(f3, 1.0f) == 0) {
            return 0.0f;
        }
        float f11 = this.f10273r - 1.0f;
        if (Float.compare(f11, 0.0f) <= 0) {
            return 1.0f;
        }
        float f12 = this.f10277v;
        if (f12 <= 0.0f) {
            return 0.0f;
        }
        return t.c(Math.min((f3 - 1.0f) / f11, 1.0f) * f12, this.f10278w, f12);
    }

    @Override // j1.g
    public final void l() {
        v();
        v();
        u uVar = this.f10283b;
        if (uVar != null) {
            this.f10276u = uVar.h();
        }
        B();
        k1.a aVar = this.f10282a;
        if (aVar != null && this.f10276u != null) {
            float f3 = this.f10286g;
            float f10 = this.f10287h;
            int i9 = (int) (f3 * f10);
            float fMax = Math.max(f3, f10);
            float fMin = Math.min(f3, f10);
            float fMax2 = aVar.f10592e;
            if (i9 > 38416 && fMin != 0.0f) {
                double d = 1.0f;
                fMax2 = Math.max(((fMax2 - 1.03f) * ((float) (d - Math.min(((((double) aVar.f10594g) / 1000.0d) * ((double) ((fMax / fMin) - 1.0f))) + ((((double) aVar.f10593f) / 1000000.0d) * Math.log(((double) i9) / ((double) 38416))), 1.0d)))) + 1.03f, 1.03f);
            }
            this.f10273r = fMax2;
        }
        k1.a aVar2 = this.f10282a;
        float f11 = aVar2 == null ? 5.0E-4f : aVar2.f10597j;
        g1.i iVar = this.f10271p;
        if (iVar != null) {
            iVar.h(f11);
        }
        g1.i iVar2 = this.f10272q;
        if (iVar2 != null) {
            iVar2.h(f11);
        }
    }

    @Override // j1.g
    public final void o(MotionEvent motionEvent) {
        q(motionEvent, 0.0f, 0.0f);
    }

    @Override // j1.g
    public final void p(MotionEvent motionEvent) {
        k1.a aVar = this.f10282a;
        float f3 = aVar == null ? 5.0E-4f : aVar.f10597j;
        g1.i iVar = this.f10271p;
        if (iVar != null) {
            iVar.h(f3);
        }
        g1.i iVar2 = this.f10272q;
        if (iVar2 != null) {
            iVar2.h(f3);
        }
        super.p(motionEvent);
    }

    @Override // j1.g
    public final void q(MotionEvent motionEvent, float f3, float f10) {
        if (this.f10291l) {
            z(f3, f10);
        }
        this.f10288i = 0.0f;
        this.f10289j = 0.0f;
        this.d = -1;
    }

    @Override // j1.g
    public void r(float f3, float f10, float f11, float f12) {
        androidx.dynamicanimation.animation.d dVar;
        if (this.f10292m) {
            this.f10291l = true;
            g1.d dVar2 = this.c;
            if (dVar2 instanceof n) {
                u uVar = ((n) dVar2).f10328s;
            }
            u uVar2 = this.f10283b;
            if (uVar2 != null) {
                this.f10276u = uVar2.h();
            }
            B();
            if (this.f10276u == null) {
                dVar = new androidx.dynamicanimation.animation.d(1.0f, 1.0f);
            } else {
                float fAbs = Math.abs(f3);
                float fAbs2 = Math.abs(f10);
                float fMax = Math.max(0.0f, fAbs);
                float fMax2 = Math.max(0.0f, fAbs2);
                float f13 = this.f10277v;
                float f14 = this.f10278w;
                androidx.dynamicanimation.animation.d dVarA = A(fMax, f14, f13, true);
                androidx.dynamicanimation.animation.d dVarA2 = A(fMax2, f14, f13, false);
                float f15 = fMax + fMax2;
                if (f15 <= 0.0f) {
                    dVar = new androidx.dynamicanimation.animation.d(1.0f, 1.0f);
                } else if (fMax2 <= 0.0f) {
                    dVar = dVarA;
                } else if (fMax <= 0.0f) {
                    dVar = dVarA2;
                } else {
                    float f16 = fMax / f15;
                    float f17 = fMax2 / f15;
                    dVar = new androidx.dynamicanimation.animation.d((float) Math.exp((((float) Math.log(dVarA2.f1515a)) * f17) + (((float) Math.log(dVarA.f1515a)) * f16)), (float) Math.exp((f17 * ((float) Math.log(dVarA2.f1516b))) + (f16 * ((float) Math.log(dVarA.f1516b)))));
                }
            }
            if (this.f10276u == null) {
                return;
            }
            if (this.c != null) {
                g1.i iVar = this.f10271p;
                if (!iVar.f9042i) {
                    w(iVar);
                }
                g1.i iVar2 = this.f10272q;
                if (!iVar2.f9042i) {
                    w(iVar2);
                }
            }
            g3.b bVar = this.f10276u.f10618e;
            float f18 = bVar.f9081b;
            float f19 = bVar.f9080a;
            this.f10271p.x.b(f18);
            this.f10271p.x.a(f19);
            this.f10272q.x.b(f18);
            this.f10272q.x.a(f19);
            float f20 = dVar.f1515a;
            float f21 = dVar.f1516b;
            this.f10271p.k(f20);
            this.f10272q.k(f21);
        }
    }

    @Override // j1.g
    public final void s() {
        u uVar = this.f10283b;
        if (uVar != null) {
            this.f10276u = uVar.h();
        }
        k1.e eVar = this.f10276u;
        float f3 = eVar == null ? 0.01f : eVar.f10618e.f9081b;
        float f10 = eVar == null ? 0.0f : eVar.f10618e.f9080a;
        final int i9 = 0;
        g1.i iVarM = g.m("COUIDeformAnimatorUnit scaleX", this, f3, f10, new f(this) { // from class: j1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f10268b;

            {
                this.f10268b = this;
            }

            @Override // j1.f
            public final void a(Object obj, float f11) {
                switch (i9) {
                    case 0:
                        c cVar = this.f10268b;
                        cVar.f10274s = f11;
                        g1.i iVar = cVar.f10271p;
                        g1.d dVar = cVar.c;
                        if (dVar != null) {
                            dVar.d(iVar);
                        }
                        break;
                    default:
                        c cVar2 = this.f10268b;
                        cVar2.f10275t = f11;
                        g1.i iVar2 = cVar2.f10272q;
                        g1.d dVar2 = cVar2.c;
                        if (dVar2 != null) {
                            dVar2.d(iVar2);
                        }
                        break;
                }
            }
        }, new z(6));
        this.f10271p = iVarM;
        k1.a aVar = this.f10282a;
        iVarM.h(aVar == null ? 5.0E-4f : aVar.f10597j);
        final int i10 = 0;
        this.f10271p.a(new g1.f(this) { // from class: j1.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f10270b;

            {
                this.f10270b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar, boolean z10, float f11, float f12) {
                switch (i10) {
                    case 0:
                        this.f10270b.x(hVar);
                        break;
                    default:
                        this.f10270b.x(hVar);
                        break;
                }
            }
        });
        k1.e eVar2 = this.f10276u;
        float f11 = eVar2 != null ? eVar2.f10618e.f9081b : 0.01f;
        float f12 = eVar2 != null ? eVar2.f10618e.f9080a : 0.0f;
        final int i11 = 1;
        g1.i iVarM2 = g.m("COUIDeformAnimatorUnit scaleY", this, f11, f12, new f(this) { // from class: j1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f10268b;

            {
                this.f10268b = this;
            }

            @Override // j1.f
            public final void a(Object obj, float f13) {
                switch (i11) {
                    case 0:
                        c cVar = this.f10268b;
                        cVar.f10274s = f13;
                        g1.i iVar = cVar.f10271p;
                        g1.d dVar = cVar.c;
                        if (dVar != null) {
                            dVar.d(iVar);
                        }
                        break;
                    default:
                        c cVar2 = this.f10268b;
                        cVar2.f10275t = f13;
                        g1.i iVar2 = cVar2.f10272q;
                        g1.d dVar2 = cVar2.c;
                        if (dVar2 != null) {
                            dVar2.d(iVar2);
                        }
                        break;
                }
            }
        }, new z(7));
        this.f10272q = iVarM2;
        k1.a aVar2 = this.f10282a;
        iVarM2.h(aVar2 != null ? aVar2.f10597j : 5.0E-4f);
        final int i12 = 1;
        this.f10272q.a(new g1.f(this) { // from class: j1.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f10270b;

            {
                this.f10270b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar, boolean z10, float f13, float f14) {
                switch (i12) {
                    case 0:
                        this.f10270b.x(hVar);
                        break;
                    default:
                        this.f10270b.x(hVar);
                        break;
                }
            }
        });
    }

    @Override // j1.g
    public final void t() {
        f(false);
    }

    public final boolean y(g1.i iVar, float f3, float f10, float f11, boolean z10, String str) {
        float f12 = f3 - 1.0f;
        if (Math.abs(f12) >= 0.002f) {
            i(iVar, f3, f10, f11, Math.abs(f12), this.f10276u, str);
            return true;
        }
        if (z10) {
            this.f10274s = 1.0f;
            g1.i iVar2 = this.f10271p;
            g1.d dVar = this.c;
            if (dVar != null) {
                dVar.d(iVar2);
            }
        } else {
            this.f10275t = 1.0f;
            g1.i iVar3 = this.f10272q;
            g1.d dVar2 = this.c;
            if (dVar2 != null) {
                dVar2.d(iVar3);
            }
        }
        x(iVar);
        iVar.m();
        return false;
    }

    public final void z(float f3, float f10) {
        u uVar;
        if (this.f10276u == null || this.f10282a == null || (uVar = this.f10283b) == null) {
            return;
        }
        if (uVar != null) {
            this.f10276u = uVar.h();
        }
        v();
        float fE = t.e(this.f10290k, this.f10276u);
        float f11 = this.f10282a.f10597j;
        this.f10271p.h(f11);
        this.f10272q.h(f11);
        boolean zY = y(this.f10271p, this.f10274s, f3, fE, true, "scaleX");
        boolean zY2 = y(this.f10272q, this.f10275t, f10, fE, false, "scaleY");
        if (zY || zY2) {
            if (this.c != null) {
                if (zY) {
                    w(this.f10271p);
                }
                if (zY2) {
                    w(this.f10272q);
                }
            }
            if (zY) {
                this.f10271p.a(this);
                this.f10271p.k(1.0f);
            }
            if (zY2) {
                this.f10272q.a(this);
                this.f10272q.k(1.0f);
            }
            g1.d dVar = this.c;
            if (dVar != null) {
                dVar.c();
            }
        }
    }
}
