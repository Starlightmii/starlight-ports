package j1;

import android.util.Log;
import android.view.MotionEvent;
import androidx.core.view.z;
import androidx.recyclerview.widget.e0;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public class k extends g implements g1.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f10306u = Log.isLoggable("COUIRubberAnimatorUnit", 3);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g1.i f10307p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g1.i f10308q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10309r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10310s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public k1.e f10311t;

    public final void A(float f3, float f10) {
        u uVar;
        if (this.f10311t == null || this.f10282a == null || (uVar = this.f10283b) == null) {
            return;
        }
        if (uVar != null) {
            this.f10311t = uVar.h();
        }
        v();
        float fE = t.e(this.f10290k, this.f10311t);
        float f11 = this.f10282a.f10598k;
        this.f10307p.h(f11);
        this.f10308q.h(f11);
        g1.i iVar = this.f10307p;
        float f12 = this.f10309r;
        i(iVar, f12, f3, fE, Math.abs(f12), this.f10311t, "translateX");
        g1.i iVar2 = this.f10308q;
        float f13 = this.f10310s;
        i(iVar2, f13, f10, fE, Math.abs(f13), this.f10311t, "translateY");
        if (this.c != null) {
            w(this.f10307p);
            w(this.f10308q);
        }
        this.f10307p.a(this);
        this.f10308q.a(this);
        y(0.0f, 0.0f);
    }

    public final float B(float f3) {
        k1.e eVar = this.f10311t;
        if (eVar == null) {
            return f3;
        }
        float fA = e0.a(this.f10290k, eVar.f10616a);
        if (fA <= 0.0f) {
            return f3;
        }
        float fC = t.c(f3, this.f10311t.f10617b, fA);
        if (f10306u) {
            Log.d("COUIRubberAnimatorUnit", "inverseRubberBand: translate = " + f3 + " absOffset = " + fC);
        }
        return fC;
    }

    public final float C() {
        k1.a aVar = this.f10282a;
        return aVar == null ? hg.c.h(0.5f, 0.5f, 2.0f) : hg.c.h(aVar.f10598k, 0.5f, 2.0f);
    }

    @Override // j1.d
    public void cancel() {
        x(this.f10307p);
        x(this.f10308q);
        this.f10307p.c();
        this.f10308q.c();
        this.f10291l = false;
    }

    @Override // j1.d
    public final void d(m mVar) {
        mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_X, this.f10309r);
        mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_Y, this.f10310s);
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        if (!(this.f10307p.f9042i || this.f10308q.f9042i)) {
            if (f10306u) {
                Log.d("COUIRubberAnimatorUnit", "onAnimationEnd: " + f3 + " velocity = " + f10 + " value = " + f3);
            }
            this.f10291l = false;
        }
        hVar.f(this);
    }

    @Override // j1.g, j1.d
    public final void f(boolean z10) {
        super.f(z10);
        if (z10) {
            A(0.0f, 0.0f);
            return;
        }
        x(this.f10307p);
        x(this.f10308q);
        this.f10309r = 0.0f;
        this.f10310s = 0.0f;
        this.f10307p.n();
        this.f10308q.n();
        this.f10307p.j(this.f10309r);
        this.f10308q.j(this.f10310s);
        this.f10291l = false;
    }

    @Override // j1.g
    public final float j() {
        float fB = B(this.f10309r);
        if (f10306u) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveX = " + fB);
        }
        return fB;
    }

    @Override // j1.g
    public final float k() {
        float fB = B(this.f10310s);
        if (f10306u) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveY = " + fB);
        }
        return fB;
    }

    @Override // j1.g
    public final void l() {
        v();
        u uVar = this.f10283b;
        if (uVar != null) {
            this.f10311t = uVar.h();
        }
        float fC = C();
        g1.i iVar = this.f10307p;
        if (iVar != null) {
            iVar.h(fC);
        }
        g1.i iVar2 = this.f10308q;
        if (iVar2 != null) {
            iVar2.h(fC);
        }
    }

    @Override // j1.g
    public final void o(MotionEvent motionEvent) {
        q(motionEvent, 0.0f, 0.0f);
    }

    @Override // j1.g
    public final void p(MotionEvent motionEvent) {
        float fC = C();
        g1.i iVar = this.f10307p;
        if (iVar != null) {
            iVar.h(fC);
        }
        g1.i iVar2 = this.f10308q;
        if (iVar2 != null) {
            iVar2.h(fC);
        }
        super.p(motionEvent);
    }

    @Override // j1.g
    public final void q(MotionEvent motionEvent, float f3, float f10) {
        if (this.f10291l) {
            A(f3, f10);
        }
        if (f10306u) {
            Log.d("COUIRubberAnimatorUnit", "handleTouchUp: velocityX=" + f3 + " velocityY=" + f10);
        }
        this.f10288i = 0.0f;
        this.f10289j = 0.0f;
        this.d = -1;
    }

    @Override // j1.g
    public final void r(float f3, float f10, float f11, float f12) {
        if (this.f10292m) {
            u uVar = this.f10283b;
            if (uVar != null) {
                this.f10311t = uVar.h();
            }
            v();
            if (this.f10311t == null) {
                return;
            }
            this.f10291l = true;
            g1.d dVar = this.c;
            if (dVar != null) {
                g1.i iVar = this.f10307p;
                if (!iVar.f9042i) {
                    dVar.f(iVar);
                }
                g1.i iVar2 = this.f10308q;
                if (!iVar2.f9042i) {
                    this.c.f(iVar2);
                }
            }
            g3.b bVar = this.f10311t.f10618e;
            float f13 = bVar.f9081b;
            float f14 = bVar.f9080a;
            this.f10307p.x.b(f13);
            this.f10307p.x.a(f14);
            this.f10308q.x.b(f13);
            this.f10308q.x.a(f14);
            y(z(f3), z(f10));
            if (f10306u) {
                Log.d("COUIRubberAnimatorUnit", "handleTouchMove: rawDx=" + f3 + " rawDy=" + f10);
            }
        }
    }

    @Override // j1.g
    public final void s() {
        k1.e eVarH = this.f10283b.h();
        this.f10311t = eVarH;
        g3.b bVar = eVarH.f10618e;
        float f3 = bVar.f9081b;
        float f10 = bVar.f9080a;
        final int i9 = 0;
        g1.i iVarM = g.m("COUIRubberAnimatorUnit translateX", this, f3, f10, new f(this) { // from class: j1.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f10303b;

            {
                this.f10303b = this;
            }

            @Override // j1.f
            public final void a(Object obj, float f11) {
                switch (i9) {
                    case 0:
                        k kVar = this.f10303b;
                        kVar.f10309r = f11;
                        g1.i iVar = kVar.f10307p;
                        g1.d dVar = kVar.c;
                        if (dVar != null) {
                            dVar.d(iVar);
                        }
                        break;
                    default:
                        k kVar2 = this.f10303b;
                        kVar2.f10310s = f11;
                        g1.i iVar2 = kVar2.f10308q;
                        g1.d dVar2 = kVar2.c;
                        if (dVar2 != null) {
                            dVar2.d(iVar2);
                        }
                        break;
                }
            }
        }, new z(9));
        this.f10307p = iVarM;
        iVarM.h(C());
        final int i10 = 0;
        this.f10307p.a(new g1.f(this) { // from class: j1.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f10305b;

            {
                this.f10305b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar, boolean z10, float f11, float f12) {
                switch (i10) {
                    case 0:
                        this.f10305b.x(hVar);
                        break;
                    default:
                        this.f10305b.x(hVar);
                        break;
                }
            }
        });
        final int i11 = 1;
        g1.i iVarM2 = g.m("COUIRubberAnimatorUnit translateY", this, f3, f10, new f(this) { // from class: j1.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f10303b;

            {
                this.f10303b = this;
            }

            @Override // j1.f
            public final void a(Object obj, float f11) {
                switch (i11) {
                    case 0:
                        k kVar = this.f10303b;
                        kVar.f10309r = f11;
                        g1.i iVar = kVar.f10307p;
                        g1.d dVar = kVar.c;
                        if (dVar != null) {
                            dVar.d(iVar);
                        }
                        break;
                    default:
                        k kVar2 = this.f10303b;
                        kVar2.f10310s = f11;
                        g1.i iVar2 = kVar2.f10308q;
                        g1.d dVar2 = kVar2.c;
                        if (dVar2 != null) {
                            dVar2.d(iVar2);
                        }
                        break;
                }
            }
        }, new z(10));
        this.f10308q = iVarM2;
        iVarM2.h(C());
        final int i12 = 1;
        this.f10308q.a(new g1.f(this) { // from class: j1.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f10305b;

            {
                this.f10305b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar, boolean z10, float f11, float f12) {
                switch (i12) {
                    case 0:
                        this.f10305b.x(hVar);
                        break;
                    default:
                        this.f10305b.x(hVar);
                        break;
                }
            }
        });
    }

    @Override // j1.g
    public final void t() {
        f(false);
    }

    public void y(float f3, float f10) {
        this.f10307p.k(f3);
        this.f10308q.k(f10);
    }

    public final float z(float f3) {
        k1.e eVar = this.f10311t;
        if (eVar == null) {
            return f3;
        }
        float fA = e0.a(this.f10290k, eVar.f10616a);
        if (f10306u) {
            Log.d("COUIRubberAnimatorUnit", "applyRubberBand: maxStretchDistance=" + this.f10311t.f10616a + " maxDistance=" + fA);
        }
        if (fA <= 0.0f) {
            return 0.0f;
        }
        return t.a(f3, this.f10311t.f10617b, fA);
    }
}
