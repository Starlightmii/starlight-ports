package com.oplus.systemui.plugins.r8;

import android.graphics.RectF;
import android.view.Choreographer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Ka {
    public float a;
    public boolean b;
    public boolean c;
    public Oa d;
    public HashMap e;
    public K8 f;
    public Lo g;
    public C0390n3 h;
    public C0520rm i;
    public C0409nm j;
    public final RectF k;
    public C0390n3 l;
    public boolean m;
    public boolean n;
    public float o;
    public float p;
    public int q;
    public final int r;
    public float s;
    public float t;

    public Ka(float f) {
        RectF rectF = new RectF(0.0f, 0.0f, f, f);
        this.a = 1.0f;
        this.b = false;
        this.c = false;
        this.d = null;
        this.f = null;
        this.j = null;
        RectF rectF2 = new RectF();
        this.k = rectF2;
        this.m = false;
        this.n = false;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0;
        this.r = 4;
        if (!rectF.isEmpty()) {
            rectF2.set(rectF);
            C0390n3 c0390n3 = this.h;
            if (c0390n3 != null) {
                c0390n3.a(rectF2);
                this.h.c(this);
            }
        }
        if (e()) {
            C0520rm c0520rm = new C0520rm();
            this.i = c0520rm;
            c0520rm.d = 1.0f;
            c0520rm.e = 0.4f;
        }
        this.s = 0.0f;
        this.t = 0.0f;
    }

    public static void k(C0390n3 c0390n3, defpackage.c cVar) {
        defpackage.c cVar2 = c0390n3.a;
        cVar2.getClass();
        cVar2.b = cVar.b;
        cVar2.c = cVar.c;
        defpackage.c cVar3 = c0390n3.c;
        cVar3.b = cVar.b;
        cVar3.c = cVar.c;
        cVar3.a(c0390n3.b);
    }

    public final void a(float f, float f2) {
        this.q = 0;
        RectF rectF = this.h.i;
        if (rectF != null) {
            if (this.c || !rectF.isEmpty()) {
                RectF rectF2 = this.h.i;
                if (f < rectF2.left) {
                    this.q |= 1;
                } else if (f > rectF2.right) {
                    this.q |= 4;
                }
                if (f2 < rectF2.top) {
                    this.q |= 2;
                } else if (f2 > rectF2.bottom) {
                    this.q |= 8;
                }
            }
        }
    }

    public final void b() {
        C0390n3 c0390n3 = this.h;
        if (c0390n3.i != null) {
            defpackage.c cVar = c0390n3.a;
            a(cVar.b, cVar.c);
        }
        int i = this.r;
        if (i == 0) {
            defpackage.c cVar2 = this.g.c;
            C0390n3 c0390n4 = this.h;
            defpackage.c cVar3 = c0390n4.a;
            cVar2.b = cVar3.b;
            cVar2.c = cVar3.c;
            k(c0390n4, cVar2);
        } else if (i == 1) {
            defpackage.c cVar4 = this.g.c;
            defpackage.c cVar5 = this.h.a;
            float f = cVar5.b;
            cVar4.b = f;
            cVar4.c = cVar5.c;
            if (this.m) {
                cVar4.b = this.l.a.b;
            } else {
                this.o = c(f);
            }
            if (f()) {
                this.m = true;
            }
            if (this.n) {
                this.g.c.c = this.l.a.c;
            } else {
                this.p = d(this.g.c.c);
            }
            if (g()) {
                this.n = true;
            }
            j(this.g.c);
        } else if (i == 2) {
            if (this.m || this.n) {
                defpackage.c cVar6 = this.g.c;
                defpackage.c cVar7 = this.l.a;
                cVar6.b = cVar7.b;
                cVar6.c = cVar7.c;
            } else {
                if (this.q != 0) {
                    C0390n3 c0390n5 = this.h;
                    defpackage.c cVar8 = c0390n5.e;
                    cVar8.b(0.5f);
                    float f2 = -cVar8.b;
                    cVar8.b = f2;
                    float f3 = -cVar8.c;
                    cVar8.c = f3;
                    if (c0390n5.t != 0) {
                        defpackage.c cVar9 = c0390n5.e;
                        cVar9.b = f2;
                        cVar9.c = f3;
                    }
                }
                defpackage.c cVar10 = this.g.c;
                float fC = c(this.h.a.b);
                float fD = d(this.h.a.c);
                cVar10.b = fC;
                cVar10.c = fD;
                this.o = c(this.g.c.b);
                this.p = d(this.g.c.c);
            }
            j(this.g.c);
        } else if (i == 3) {
            if (this.m || this.n) {
                defpackage.c cVar11 = this.g.c;
                defpackage.c cVar12 = this.l.a;
                cVar11.b = cVar12.b;
                cVar11.c = cVar12.c;
            } else {
                if (this.q != 0) {
                    defpackage.c cVar13 = this.h.e;
                    cVar13.b = 0.0f;
                    cVar13.c = 0.0f;
                }
                defpackage.c cVar14 = this.g.c;
                float fC2 = c(this.h.a.b);
                float fD2 = d(this.h.a.c);
                cVar14.b = fC2;
                cVar14.c = fD2;
                this.o = c(this.g.c.b);
                this.p = d(this.g.c.c);
            }
            j(this.g.c);
        } else if (i == 4) {
            defpackage.c cVar15 = this.g.c;
            defpackage.c cVar16 = this.h.a;
            float f4 = cVar16.b;
            cVar15.b = f4;
            cVar15.c = cVar16.c;
            if (this.m) {
                cVar15.b = this.l.a.b;
            } else {
                this.o = c(f4);
            }
            if (f()) {
                this.m = true;
            } else {
                this.m = false;
            }
            if (this.n) {
                this.g.c.c = this.l.a.c;
            } else {
                this.p = d(this.g.c.c);
            }
            if (g()) {
                this.n = true;
            } else {
                this.n = false;
            }
            j(this.g.c);
        }
        Lo lo = this.g;
        C0390n3 c0390n6 = this.h;
        defpackage.c cVar17 = c0390n6.a;
        float f5 = cVar17.b;
        defpackage.c cVar18 = c0390n6.d;
        float f6 = f5 - cVar18.b;
        float f7 = AbstractC0423o8.Y0;
        float f8 = (cVar17.c - cVar18.c) * f7;
        defpackage.c cVar19 = lo.g;
        cVar19.b = f6 * f7;
        cVar19.c = f8;
    }

    public final float c(float f) {
        RectF rectF = this.h.i;
        if (rectF != null && (this.c || !rectF.isEmpty())) {
            RectF rectF2 = this.h.i;
            float f2 = rectF2.left;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.right;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public final float d(float f) {
        RectF rectF = this.h.i;
        if (rectF != null && (this.c || !rectF.isEmpty())) {
            RectF rectF2 = this.h.i;
            float f2 = rectF2.top;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.bottom;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public final boolean e() {
        int i = this.r;
        return i == 1 || i == 3 || i == 2 || i == 4;
    }

    public final boolean f() {
        int i = this.q;
        return ((i & 1) == 0 && (i & 4) == 0) ? false : true;
    }

    public final boolean g() {
        int i = this.q;
        return ((i & 2) == 0 && (i & 8) == 0) ? false : true;
    }

    public final void h() {
        if (!this.c) {
            HashMap map = this.e;
            if (map == null) {
                Lo lo = this.g;
                defpackage.c cVar = lo.g;
                float f = cVar.b;
                float f2 = cVar.c;
                defpackage.c cVar2 = lo.d;
                cVar2.b = f;
                cVar2.c = f2;
            } else {
                for (Oa oa : map.values()) {
                    if (oa != null) {
                        Lo lo2 = this.g;
                        if (!oa.b) {
                            oa.a = oa.c;
                        }
                        lo2.d.b = oa.a;
                    }
                }
            }
            Lo lo3 = this.g;
            defpackage.c cVar3 = lo3.c;
            defpackage.c cVar4 = lo3.d;
            float f3 = cVar4.b;
            float f4 = AbstractC0423o8.Y0;
            C0390n3 c0390n3 = this.h;
            defpackage.c cVar5 = c0390n3.d;
            float f5 = (f3 / f4) + cVar5.b;
            float f6 = this.a;
            float f7 = ((cVar4.c / f4) + cVar5.c) / f6;
            cVar3.b = f5 / f6;
            cVar3.c = f7;
            k(c0390n3, cVar3);
            C0390n3 c0390n4 = this.l;
            if (c0390n4 != null) {
                k(c0390n4, this.g.c);
            }
            b();
            this.f.getClass();
            K8.d(this);
            K8 k8 = this.f;
            B2 b2 = (B2) k8.b;
            if (!b2.contains(this) || !k8.a) {
                for (int i = 0; i < b2.d; i++) {
                }
                b2.add(this);
                if (!k8.a) {
                    C0560t6 c0560t6 = (C0560t6) k8.f;
                    if (!c0560t6.b && ((K8) c0560t6.e) != null) {
                        ((Choreographer) c0560t6.c).postFrameCallback((ChoreographerFrameCallbackC0532s6) c0560t6.d);
                        c0560t6.b = true;
                    }
                    k8.a = true;
                }
                HashMap map2 = (HashMap) k8.d;
                if (map2 != null && ((C0265ii) map2.get(this)) != null) {
                    Intrinsics.checkNotNullParameter(this, "behavior");
                    AbstractC0586u4.d("PhysicsAnimationHandler", "onAnimationStart");
                }
            }
            this.c = true;
        }
        if (this.h.c(this) && e()) {
            defpackage.c cVar6 = this.h.a;
            a(cVar6.b, cVar6.c);
            this.m = f();
            this.n = g();
            this.o = c(this.h.a.b);
            this.p = d(this.h.a.c);
            C0390n3 c0390n5 = this.l;
            c0390n5.l = true;
            C0390n3 c0390n6 = this.h;
            defpackage.c cVar7 = c0390n6.e;
            if (c0390n5.t != 0) {
                defpackage.c cVar8 = c0390n5.e;
                cVar8.b = cVar7.b;
                cVar8.c = cVar7.c;
            }
            k(c0390n5, c0390n6.a);
            C0520rm c0520rm = this.i;
            if (!this.b) {
                C0390n3 c0390n7 = this.h;
                C0409nm c0409nm = null;
                if (c0520rm != null && c0390n7 != null) {
                    defpackage.c cVar9 = c0520rm.c;
                    defpackage.c cVar10 = c0390n7.c;
                    cVar9.b = cVar10.b;
                    cVar9.c = cVar10.c;
                    C0435ok c0435ok = (C0435ok) this.f.g;
                    C0409nm c0409nm2 = new C0409nm((defpackage.c) c0435ok.f, c0520rm);
                    c0409nm2.a = null;
                    C0409nm c0409nm3 = (C0409nm) c0435ok.e;
                    c0409nm2.b = c0409nm3;
                    if (c0409nm3 != null) {
                        c0409nm3.a = c0409nm2;
                    }
                    c0435ok.e = c0409nm2;
                    c0435ok.c++;
                    R7 r7 = c0409nm2.c;
                    r7.b = c0409nm2;
                    C0390n3 c0390n8 = c0409nm2.m;
                    r7.a = c0390n8;
                    r7.c = null;
                    C0390n3 c0390n9 = c0409nm2.l;
                    R7 r8 = c0390n9.k;
                    r7.d = r8;
                    if (r8 != null) {
                        r8.c = r7;
                    }
                    c0390n9.k = r7;
                    R7 r9 = c0409nm2.d;
                    r9.b = c0409nm2;
                    r9.a = c0390n9;
                    r9.c = null;
                    R7 r10 = c0390n8.k;
                    r9.d = r10;
                    if (r10 != null) {
                        r10.c = r9;
                    }
                    c0390n8.k = r9;
                    c0409nm = c0409nm2;
                }
                this.j = c0409nm;
                if (c0409nm != null) {
                    this.b = true;
                    float f8 = this.o;
                    float f9 = this.p;
                    defpackage.c cVar11 = c0409nm.p;
                    cVar11.b = f8;
                    cVar11.c = f9;
                }
            }
        }
        float f10 = this.t;
        if (f10 != 0.0f) {
            C0390n3 c0390n10 = this.h;
            this.s = c0390n10.s;
            c0390n10.s = f10;
            C0390n3 c0390n11 = this.l;
            if (c0390n11 != null) {
                c0390n11.s = f10;
            }
        }
    }

    public final boolean i() {
        C0265ii c0265ii;
        Ka ka;
        float f = this.s;
        if (f != 0.0f) {
            this.h.s = f;
            C0390n3 c0390n3 = this.l;
            if (c0390n3 != null) {
                c0390n3.s = f;
            }
        }
        C0390n3 c0390n4 = this.h;
        RectF rectF = c0390n4.i;
        if (rectF != null && (ka = c0390n4.g) != null && ka == this) {
            rectF.setEmpty();
        }
        if (e()) {
            if (this.b) {
                C0409nm c0409nm = this.j;
                C0435ok c0435ok = (C0435ok) this.f.g;
                int i = c0435ok.c;
                if (i > 0) {
                    C0409nm c0409nm2 = c0409nm.a;
                    if (c0409nm2 != null) {
                        c0409nm2.b = c0409nm.b;
                    }
                    C0409nm c0409nm3 = c0409nm.b;
                    if (c0409nm3 != null) {
                        c0409nm3.a = c0409nm2;
                    }
                    if (c0409nm == ((C0409nm) c0435ok.e)) {
                        c0435ok.e = c0409nm3;
                    }
                    R7 r7 = c0409nm.c;
                    R7 r8 = (R7) r7.c;
                    if (r8 != null) {
                        r8.d = (R7) r7.d;
                    }
                    R7 r9 = (R7) r7.d;
                    if (r9 != null) {
                        r9.c = r8;
                    }
                    C0390n3 c0390n5 = c0409nm.l;
                    if (r7 == c0390n5.k) {
                        c0390n5.k = r9;
                    }
                    r7.c = null;
                    r7.d = null;
                    R7 r10 = c0409nm.d;
                    R7 r11 = (R7) r10.c;
                    if (r11 != null) {
                        r11.d = (R7) r10.d;
                    }
                    R7 r12 = (R7) r10.d;
                    if (r12 != null) {
                        r12.c = r11;
                    }
                    C0390n3 c0390n6 = c0409nm.m;
                    if (r10 == c0390n6.k) {
                        c0390n6.k = r12;
                    }
                    r10.c = null;
                    r10.d = null;
                    c0435ok.c = i - 1;
                }
                this.j = null;
                this.b = false;
            }
            this.q = 0;
            this.m = false;
            this.n = false;
            this.l.l = false;
        }
        if (!this.c) {
            return false;
        }
        defpackage.c cVar = this.g.f;
        cVar.b = 0.0f;
        cVar.c = 0.0f;
        K8 k8 = this.f;
        ((B2) k8.b).remove(this);
        HashMap map = (HashMap) k8.d;
        if (map != null && (c0265ii = (C0265ii) map.get(this)) != null) {
            Intrinsics.checkNotNullParameter(this, "behavior");
            AbstractC0586u4.d("PhysicsAnimationHandler", "onAnimationEnd");
            Vg vg = c0265ii.h;
            if (vg != null) {
                com.coui.appcompat.seekbar.a aVar = (com.coui.appcompat.seekbar.a) vg.c;
                if (!aVar.w0.d) {
                    aVar.getMDeformationRenderer();
                    U4 mOnSeekBarChangeListener = aVar.getMOnSeekBarChangeListener();
                    if (mOnSeekBarChangeListener != null) {
                        ((com.oplus.systemui.plugins.shared.template.section.media.m1) mOnSeekBarChangeListener).b(aVar);
                    }
                    aVar.invalidate();
                }
            }
        }
        this.c = false;
        return true;
    }

    public final void j(defpackage.c cVar) {
        k(this.h, cVar);
        C0409nm c0409nm = this.j;
        if (c0409nm != null) {
            float f = this.o;
            float f2 = this.p;
            defpackage.c cVar2 = c0409nm.p;
            cVar2.b = f;
            cVar2.c = f2;
            k(this.l, cVar);
        }
    }

    public final void l() {
        String str;
        C0390n3 c0390n3A;
        K8 k8 = this.f;
        if (k8 != null && this.h == null) {
            B2 b2 = (B2) k8.c;
            b2.getClass();
            C0556t2 c0556t2 = new C0556t2(b2);
            while (c0556t2.hasNext()) {
                Lo lo = ((Ka) c0556t2.next()).g;
            }
            Lo lo2 = new Lo();
            lo2.a = 0.0f;
            lo2.b = 0.0f;
            this.g = lo2;
            K8 k9 = this.f;
            int i = this.d != null ? 0 : 1;
            B2 b3 = (B2) k9.c;
            b3.getClass();
            C0556t2 c0556t3 = new C0556t2(b3);
            while (true) {
                if (!c0556t3.hasNext()) {
                    defpackage.c cVar = (defpackage.c) ((C0435ok) k9.g).f;
                    defpackage.c cVar2 = lo2.d;
                    float f = cVar2.b;
                    float f2 = AbstractC0423o8.Y0;
                    float f3 = cVar2.c / f2;
                    cVar.b = f / f2;
                    cVar.c = f3;
                    float f4 = lo2.a / f2;
                    float f5 = lo2.b / f2;
                    if (i == 1) {
                        str = "position";
                    } else if (i == 2) {
                        str = "scale";
                    } else if (i != 3) {
                        str = i != 4 ? "custom" : "alpha";
                    } else {
                        str = "rotation";
                    }
                    c0390n3A = k9.a(cVar, 1, i, f4, f5, str);
                    defpackage.c cVar3 = c0390n3A.e;
                    cVar3.b = 0.0f;
                    cVar3.c = 0.0f;
                    c0390n3A.l = true;
                    break;
                }
                Ka ka = (Ka) c0556t3.next();
                Lo lo3 = ka.g;
                if (lo3 != null && lo3 == lo2 && (c0390n3A = ka.h) != null && c0390n3A.u == i) {
                    break;
                }
            }
            this.h = c0390n3A;
            RectF rectF = this.k;
            if (rectF != null && !rectF.isEmpty()) {
                this.h.a(rectF);
                this.h.c(this);
                if (e()) {
                    C0390n3 c0390n3 = this.h;
                    if (c0390n3.m == 50.0f) {
                        c0390n3.m = this.i.d;
                    }
                }
            }
            if (this.i != null) {
                C0390n3 c0390n3A2 = this.l;
                if (c0390n3A2 == null) {
                    C0390n3 c0390n4 = this.h;
                    c0390n3A2 = this.f.a(c0390n4.a, c0390n4.t, c0390n4.u, c0390n4.n, c0390n4.o, "Assist");
                } else {
                    C0390n3 c0390n5 = this.h;
                    c0390n3A2.b(c0390n5.n, c0390n5.o);
                }
                defpackage.c cVar4 = this.h.e;
                if (c0390n3A2.t != 0) {
                    defpackage.c cVar5 = c0390n3A2.e;
                    cVar5.b = cVar4.b;
                    cVar5.c = cVar4.c;
                }
                c0390n3A2.l = false;
                this.l = c0390n3A2;
                this.i.b = c0390n3A2;
            }
        }
    }

    public final String toString() {
        return "ConstraintBehavior{sPhysicalSizeToPixelsRatio=" + AbstractC0423o8.Y0 + ", mConstraintRect=" + this.k + ", mShouldFixXSide=" + this.m + ", mShouldFixYSide=" + this.n + ", mConstraintPointX=" + this.o + ", mConstraintPointY=" + this.p + ", mOverBoundsState=" + this.q + ", mCollisionMode=" + this.r + ", type=2, mFirstProperty=" + this.d + ", mValueThreshold=" + this.a + ", mTarget=null, mPropertyBody=" + this.h + ", mActiveUIItem=" + this.g + ", mSpring=" + this.j + ", mSpringDef=" + this.i + ", mIsSpringApplied=" + this.b + ", mIsStarted=" + this.c + ", mHasCustomStartVelocity=false, mAssistBody=" + this.l + "}@" + hashCode();
    }
}
