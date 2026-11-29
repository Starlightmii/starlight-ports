package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class V3 extends AbstractC0335l4 implements Y3 {
    public C0086c5 p;
    public C0086c5 q;
    public float r;
    public float s;
    public float t;
    public Yn u;
    public float v;
    public float w;
    public float x;

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        if (!this.p.i && !this.q.i) {
            this.l = false;
        }
        abstractC0029a4.f(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public final void b(C0559t5 c0559t5) {
        c0559t5.b(COUIIComposeMotionUnit$Property.d, this.s);
        c0559t5.b(COUIIComposeMotionUnit$Property.e, this.t);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public void cancel() {
        s(this.p);
        s(this.q);
        this.p.c();
        this.q.c();
        this.l = false;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final float d() {
        float f = this.s;
        float f2 = this.t;
        boolean z = f >= f2;
        if (z && this.u != null) {
            if (!z) {
                f = f2;
            }
            if (Float.compare(f, 1.0f) != 0) {
                float f3 = this.r - 1.0f;
                if (Float.compare(f3, 0.0f) <= 0) {
                    return 1.0f;
                }
                float f4 = this.v;
                if (f4 > 0.0f) {
                    return AbstractC0594uc.o(Math.min((f - 1.0f) / f3, 1.0f) * f4, this.w, f4);
                }
            }
        }
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final float e() {
        float f = this.s;
        float f2 = this.t;
        boolean z = f >= f2;
        if (!z && this.u != null) {
            if (!z) {
                f = f2;
            }
            if (Float.compare(f, 1.0f) != 0) {
                float f3 = this.r - 1.0f;
                if (Float.compare(f3, 0.0f) <= 0) {
                    return 1.0f;
                }
                float f4 = this.v;
                if (f4 > 0.0f) {
                    return AbstractC0594uc.o(Math.min((f - 1.0f) / f3, 1.0f) * f4, this.w, f4);
                }
            }
        }
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void f() {
        q();
        q();
        Un un = this.b;
        if (un != null) {
            this.u = un.d();
        }
        v();
        S6 s6 = this.a;
        if (s6 != null && this.u != null) {
            float f = this.g;
            float f2 = this.h;
            int i = (int) (f * f2);
            float fMax = Math.max(f, f2);
            float fMin = Math.min(f, f2);
            float fMax2 = s6.e;
            if (i > 38416 && fMin != 0.0f) {
                double d = 1.0f;
                fMax2 = Math.max(((fMax2 - 1.03f) * ((float) (d - Math.min(((((double) s6.g) / 1000.0d) * ((double) ((fMax / fMin) - 1.0f))) + ((((double) s6.f) / 1000000.0d) * Math.log(((double) i) / ((double) 38416))), 1.0d)))) + 1.03f, 1.03f);
            }
            this.r = fMax2;
        }
        S6 s7 = this.a;
        float f3 = s7 == null ? 5.0E-4f : s7.j;
        C0086c5 c0086c5 = this.p;
        if (c0086c5 != null) {
            c0086c5.h(f3);
        }
        C0086c5 c0086c6 = this.q;
        if (c0086c6 != null) {
            c0086c6.h(f3);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void i(MotionEvent motionEvent) {
        k(motionEvent, 0.0f, 0.0f);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void j(MotionEvent motionEvent) {
        S6 s6 = this.a;
        float f = s6 == null ? 5.0E-4f : s6.j;
        C0086c5 c0086c5 = this.p;
        if (c0086c5 != null) {
            c0086c5.h(f);
        }
        C0086c5 c0086c6 = this.q;
        if (c0086c6 != null) {
            c0086c6.h(f);
        }
        super.j(motionEvent);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void k(MotionEvent motionEvent, float f, float f2) {
        V3 v3;
        Un un;
        if (!this.l || this.u == null || this.a == null || (un = this.b) == null) {
            v3 = this;
        } else {
            if (un != null) {
                this.u = un.d();
            }
            q();
            float fA = AbstractC0510rc.A(this.k, this.u);
            float f3 = this.a.j;
            this.p.h(f3);
            this.q.h(f3);
            v3 = this;
            boolean zT = v3.t(this.p, this.s, f, fA, true, "scaleX");
            boolean zT2 = v3.t(v3.q, v3.t, f2, fA, false, "scaleY");
            if (zT || zT2) {
                if (v3.c != null) {
                    if (zT) {
                        v3.r(v3.p);
                    }
                    if (zT2) {
                        v3.r(v3.q);
                    }
                }
                if (zT) {
                    v3.p.a(v3);
                    v3.p.k(1.0f);
                }
                if (zT2) {
                    v3.q.a(v3);
                    v3.q.k(1.0f);
                }
                C0587u5 c0587u5 = v3.c;
                if (c0587u5 != null) {
                    c0587u5.b();
                }
            }
        }
        v3.i = 0.0f;
        v3.j = 0.0f;
        v3.d = -1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public void l(float f, float f2, float f3, float f4) {
        defpackage.c cVar;
        if (this.m) {
            this.l = true;
            C0587u5 c0587u5 = this.c;
            if (c0587u5 != null) {
                Un un = c0587u5.j;
            }
            Un un2 = this.b;
            if (un2 != null) {
                this.u = un2.d();
            }
            v();
            if (this.u == null) {
                cVar = new defpackage.c(1, 1.0f, 1.0f);
            } else {
                float fAbs = Math.abs(f);
                float fAbs2 = Math.abs(f2);
                float fMax = Math.max(0.0f, fAbs);
                float fMax2 = Math.max(0.0f, fAbs2);
                float f5 = this.v;
                float f6 = this.w;
                defpackage.c cVarU = u(fMax, f6, f5, true);
                defpackage.c cVarU2 = u(fMax2, f6, f5, false);
                float f7 = fMax + fMax2;
                if (f7 <= 0.0f) {
                    cVar = new defpackage.c(1, 1.0f, 1.0f);
                } else if (fMax2 <= 0.0f) {
                    cVar = cVarU;
                } else if (fMax <= 0.0f) {
                    cVar = cVarU2;
                } else {
                    float f8 = fMax / f7;
                    float f9 = fMax2 / f7;
                    cVar = new defpackage.c(1, (float) Math.exp((((float) Math.log(cVarU2.b)) * f9) + (((float) Math.log(cVarU.b)) * f8)), (float) Math.exp((f9 * ((float) Math.log(cVarU2.c))) + (f8 * ((float) Math.log(cVarU.c)))));
                }
            }
            if (this.u == null) {
                return;
            }
            if (this.c != null) {
                C0086c5 c0086c5 = this.p;
                if (!c0086c5.i) {
                    r(c0086c5);
                }
                C0086c5 c0086c6 = this.q;
                if (!c0086c6.i) {
                    r(c0086c6);
                }
            }
            C0493qm c0493qm = this.u.e;
            float f10 = c0493qm.b;
            float f11 = c0493qm.a;
            this.p.z.b(f10);
            this.p.z.a(f11);
            this.q.z.b(f10);
            this.q.z.a(f11);
            float f12 = cVar.b;
            float f13 = cVar.c;
            this.p.k(f12);
            this.q.k(f13);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void m() {
        Un un = this.b;
        if (un != null) {
            this.u = un.d();
        }
        Yn yn = this.u;
        float f = yn == null ? 0.01f : yn.e.b;
        float f2 = yn == null ? 0.0f : yn.e.a;
        final int i = 0;
        C0086c5 c0086c5G = AbstractC0335l4.g("COUIDeformAnimatorUnit scaleX", this, f, f2, new InterfaceC0307k4(this) { // from class: com.oplus.systemui.plugins.r8.S3
            public final /* synthetic */ V3 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.InterfaceC0307k4
            public final void a(Object obj, float f3) {
                switch (i) {
                    case 0:
                        V3 v3 = this.b;
                        v3.s = f3;
                        v3.o(v3.p);
                        break;
                    default:
                        V3 v4 = this.b;
                        v4.t = f3;
                        v4.o(v4.q);
                        break;
                }
            }
        }, new T3(0));
        this.p = c0086c5G;
        S6 s6 = this.a;
        c0086c5G.h(s6 == null ? 5.0E-4f : s6.j);
        final int i2 = 0;
        this.p.a(new Y3(this) { // from class: com.oplus.systemui.plugins.r8.U3
            public final /* synthetic */ V3 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Y3
            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f3, float f4) {
                switch (i2) {
                    case 0:
                        this.b.s(abstractC0029a4);
                        break;
                    default:
                        this.b.s(abstractC0029a4);
                        break;
                }
            }
        });
        Yn yn2 = this.u;
        float f3 = yn2 != null ? yn2.e.b : 0.01f;
        float f4 = yn2 != null ? yn2.e.a : 0.0f;
        final int i3 = 1;
        C0086c5 c0086c5G2 = AbstractC0335l4.g("COUIDeformAnimatorUnit scaleY", this, f3, f4, new InterfaceC0307k4(this) { // from class: com.oplus.systemui.plugins.r8.S3
            public final /* synthetic */ V3 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.InterfaceC0307k4
            public final void a(Object obj, float f5) {
                switch (i3) {
                    case 0:
                        V3 v3 = this.b;
                        v3.s = f5;
                        v3.o(v3.p);
                        break;
                    default:
                        V3 v4 = this.b;
                        v4.t = f5;
                        v4.o(v4.q);
                        break;
                }
            }
        }, new T3(1));
        this.q = c0086c5G2;
        S6 s7 = this.a;
        c0086c5G2.h(s7 != null ? s7.j : 5.0E-4f);
        final int i4 = 1;
        this.q.a(new Y3(this) { // from class: com.oplus.systemui.plugins.r8.U3
            public final /* synthetic */ V3 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Y3
            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f5, float f6) {
                switch (i4) {
                    case 0:
                        this.b.s(abstractC0029a4);
                        break;
                    default:
                        this.b.s(abstractC0029a4);
                        break;
                }
            }
        });
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void n() {
        reset();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4, com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public final void reset() {
        super.reset();
        s(this.p);
        s(this.q);
        this.s = 1.0f;
        this.t = 1.0f;
        this.p.n();
        this.q.n();
        this.l = false;
    }

    public final boolean t(C0086c5 c0086c5, float f, float f2, float f3, boolean z, String str) {
        float f4 = f - 1.0f;
        if (Math.abs(f4) >= 0.002f) {
            c(c0086c5, f, f2, f3, Math.abs(f4), this.u, str);
            return true;
        }
        if (z) {
            this.s = 1.0f;
            o(this.p);
        } else {
            this.t = 1.0f;
            o(this.q);
        }
        s(c0086c5);
        c0086c5.m();
        return false;
    }

    public final defpackage.c u(float f, float f2, float f3, boolean z) {
        if (f > 0.0f && f3 > 0.0f) {
            float fA = com.heytap.log.a.a(this.r, 1.0f, AbstractC0594uc.b(f, f2, f3) / f3, 1.0f);
            float f4 = fA > 0.0f ? 1.0f / fA : 1.0f;
            return z ? new defpackage.c(1, fA, f4) : new defpackage.c(1, f4, fA);
        }
        return new defpackage.c(1, 1.0f, 1.0f);
    }

    public final void v() {
        Yn yn = this.u;
        if (yn == null) {
            this.v = 0.0f;
            this.w = 1.0f;
            this.x = Float.NaN;
            return;
        }
        float f = yn.c;
        float f2 = yn.d;
        if (f == this.x && f2 == this.w) {
            return;
        }
        this.x = f;
        this.w = f2;
        Context context = this.k;
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
