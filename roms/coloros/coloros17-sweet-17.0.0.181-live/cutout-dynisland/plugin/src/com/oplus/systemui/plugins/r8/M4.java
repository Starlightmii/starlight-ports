package com.oplus.systemui.plugins.r8;

import android.util.Log;
import android.view.MotionEvent;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public class M4 extends AbstractC0335l4 implements Y3 {
    public static final boolean u = Log.isLoggable("COUIRubberAnimatorUnit", 3);
    public C0086c5 p;
    public C0086c5 q;
    public float r;
    public float s;
    public Yn t;

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        if (!this.p.i && !this.q.i) {
            if (u) {
                Log.d("COUIRubberAnimatorUnit", "onAnimationEnd: " + f + " velocity = " + f2 + " value = " + f);
            }
            this.l = false;
        }
        abstractC0029a4.f(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public final void b(C0559t5 c0559t5) {
        c0559t5.b(COUIIComposeMotionUnit$Property.b, this.r);
        c0559t5.b(COUIIComposeMotionUnit$Property.c, this.s);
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
        float fV = v(this.r);
        if (u) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveX = " + fV);
        }
        return fV;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final float e() {
        float fV = v(this.s);
        if (u) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveY = " + fV);
        }
        return fV;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void f() {
        q();
        Un un = this.b;
        if (un != null) {
            this.t = un.d();
        }
        float fW = w();
        C0086c5 c0086c5 = this.p;
        if (c0086c5 != null) {
            c0086c5.h(fW);
        }
        C0086c5 c0086c6 = this.q;
        if (c0086c6 != null) {
            c0086c6.h(fW);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void i(MotionEvent motionEvent) {
        k(motionEvent, 0.0f, 0.0f);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void j(MotionEvent motionEvent) {
        float fW = w();
        C0086c5 c0086c5 = this.p;
        if (c0086c5 != null) {
            c0086c5.h(fW);
        }
        C0086c5 c0086c6 = this.q;
        if (c0086c6 != null) {
            c0086c6.h(fW);
        }
        super.j(motionEvent);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void k(MotionEvent motionEvent, float f, float f2) {
        M4 m4;
        float f3;
        float f4;
        Un un;
        if (!this.l || this.t == null || this.a == null || (un = this.b) == null) {
            m4 = this;
            f3 = f;
            f4 = f2;
        } else {
            if (un != null) {
                this.t = un.d();
            }
            q();
            float fA = AbstractC0510rc.A(this.k, this.t);
            float f5 = this.a.k;
            this.p.h(f5);
            this.q.h(f5);
            C0086c5 c0086c5 = this.p;
            float f6 = this.r;
            m4 = this;
            m4.c(c0086c5, f6, f, fA, Math.abs(f6), this.t, "translateX");
            f3 = f;
            C0086c5 c0086c6 = m4.q;
            float f7 = m4.s;
            f4 = f2;
            m4.c(c0086c6, f7, f4, fA, Math.abs(f7), m4.t, "translateY");
            if (m4.c != null) {
                m4.r(m4.p);
                m4.r(m4.q);
            }
            m4.p.a(m4);
            m4.q.a(m4);
            m4.t(0.0f, 0.0f);
        }
        if (u) {
            Log.d("COUIRubberAnimatorUnit", "handleTouchUp: velocityX=" + f3 + " velocityY=" + f4);
        }
        m4.i = 0.0f;
        m4.j = 0.0f;
        m4.d = -1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void l(float f, float f2, float f3, float f4) {
        if (this.m) {
            Un un = this.b;
            if (un != null) {
                this.t = un.d();
            }
            q();
            if (this.t == null) {
                return;
            }
            this.l = true;
            C0587u5 c0587u5 = this.c;
            if (c0587u5 != null) {
                C0086c5 c0086c5 = this.p;
                if (!c0086c5.i) {
                    c0587u5.c(c0086c5);
                }
                C0086c5 c0086c6 = this.q;
                if (!c0086c6.i) {
                    this.c.c(c0086c6);
                }
            }
            C0493qm c0493qm = this.t.e;
            float f5 = c0493qm.b;
            float f6 = c0493qm.a;
            this.p.z.b(f5);
            this.p.z.a(f6);
            this.q.z.b(f5);
            this.q.z.a(f6);
            t(u(f), u(f2));
            if (u) {
                Log.d("COUIRubberAnimatorUnit", "handleTouchMove: rawDx=" + f + " rawDy=" + f2);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void m() {
        Yn ynD = this.b.d();
        this.t = ynD;
        C0493qm c0493qm = ynD.e;
        float f = c0493qm.b;
        float f2 = c0493qm.a;
        final int i = 0;
        C0086c5 c0086c5G = AbstractC0335l4.g("COUIRubberAnimatorUnit translateX", this, f, f2, new InterfaceC0307k4(this) { // from class: com.oplus.systemui.plugins.r8.K4
            public final /* synthetic */ M4 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.InterfaceC0307k4
            public final void a(Object obj, float f3) {
                switch (i) {
                    case 0:
                        M4 m4 = this.b;
                        m4.r = f3;
                        m4.o(m4.p);
                        break;
                    default:
                        M4 m5 = this.b;
                        m5.s = f3;
                        m5.o(m5.q);
                        break;
                }
            }
        }, new T3(3));
        this.p = c0086c5G;
        c0086c5G.h(w());
        final int i2 = 0;
        this.p.a(new Y3(this) { // from class: com.oplus.systemui.plugins.r8.L4
            public final /* synthetic */ M4 b;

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
        final int i3 = 1;
        C0086c5 c0086c5G2 = AbstractC0335l4.g("COUIRubberAnimatorUnit translateY", this, f, f2, new InterfaceC0307k4(this) { // from class: com.oplus.systemui.plugins.r8.K4
            public final /* synthetic */ M4 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.InterfaceC0307k4
            public final void a(Object obj, float f3) {
                switch (i3) {
                    case 0:
                        M4 m4 = this.b;
                        m4.r = f3;
                        m4.o(m4.p);
                        break;
                    default:
                        M4 m5 = this.b;
                        m5.s = f3;
                        m5.o(m5.q);
                        break;
                }
            }
        }, new T3(4));
        this.q = c0086c5G2;
        c0086c5G2.h(w());
        final int i4 = 1;
        this.q.a(new Y3(this) { // from class: com.oplus.systemui.plugins.r8.L4
            public final /* synthetic */ M4 b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Y3
            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f3, float f4) {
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
        this.r = 0.0f;
        this.s = 0.0f;
        this.p.n();
        this.q.n();
        this.l = false;
    }

    public void t(float f, float f2) {
        this.p.k(f);
        this.q.k(f2);
    }

    public final float u(float f) {
        Yn yn = this.t;
        if (yn == null) {
            return f;
        }
        float fA = Vn.a(this.k, yn.a);
        if (u) {
            Log.d("COUIRubberAnimatorUnit", "applyRubberBand: maxStretchDistance=" + this.t.a + " maxDistance=" + fA);
        }
        if (fA <= 0.0f) {
            return 0.0f;
        }
        return AbstractC0594uc.b(f, this.t.b, fA);
    }

    public final float v(float f) {
        Yn yn = this.t;
        if (yn != null) {
            float fA = Vn.a(this.k, yn.a);
            if (fA > 0.0f) {
                float fO = AbstractC0594uc.o(f, this.t.b, fA);
                if (u) {
                    Log.d("COUIRubberAnimatorUnit", "inverseRubberBand: translate = " + f + " absOffset = " + fO);
                }
                return fO;
            }
        }
        return f;
    }

    public final float w() {
        S6 s6 = this.a;
        return s6 == null ? AbstractC0594uc.d(0.5f, 0.5f, 2.0f) : AbstractC0594uc.d(s6.k, 0.5f, 2.0f);
    }
}
