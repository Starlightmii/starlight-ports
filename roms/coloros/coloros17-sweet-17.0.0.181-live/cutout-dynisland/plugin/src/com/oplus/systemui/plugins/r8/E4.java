package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public class E4 extends AbstractC0335l4 implements Y3 {
    public static final boolean x = Log.isLoggable("COUIPressAnimatorUnit", 3);
    public C0086c5 p;
    public float q;
    public float r;
    public Bi s;
    public C0699y5 t;
    public boolean u;
    public float v;
    public float w;

    public E4(Context context) {
        super(context);
        this.q = 1.0f;
        this.r = 1.0f;
        this.u = false;
        this.v = 1.0f;
        this.w = 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.Y3
    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
        if (!this.p.i) {
            if (x) {
                Log.d("COUIPressAnimatorUnit", "onAnimationEnd: " + f + " velocity = " + f2);
            }
            this.l = false;
        }
        abstractC0029a4.f(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public final void b(C0559t5 c0559t5) {
        c0559t5.b(COUIIComposeMotionUnit$Property.d, this.r);
        c0559t5.b(COUIIComposeMotionUnit$Property.e, this.r);
        if (x) {
            Log.d("COUIPressAnimatorUnit", "contribute mScale: " + this.r);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public void cancel() {
        s(this.p);
        this.p.c();
        this.l = false;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final float d() {
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final float e() {
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void f() {
        q();
        u();
        C0086c5 c0086c5 = this.p;
        if (c0086c5 != null) {
            S6 s6 = this.a;
            c0086c5.h(s6 == null ? AbstractC0594uc.d(0.001f, 8.0E-4f, 0.002f) : AbstractC0594uc.d(s6.h, 8.0E-4f, 0.002f));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void i(MotionEvent motionEvent) {
        k(motionEvent, 0.0f, 0.0f);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void j(MotionEvent motionEvent) {
        float f;
        C0699y5 c0699y5;
        super.j(motionEvent);
        this.l = true;
        u();
        C0086c5 c0086c5 = this.p;
        if (c0086c5 != null) {
            S6 s6 = this.a;
            c0086c5.h(s6 == null ? AbstractC0594uc.d(0.001f, 8.0E-4f, 0.002f) : AbstractC0594uc.d(s6.h, 8.0E-4f, 0.002f));
        }
        C0086c5 c0086c6 = this.p;
        if (!c0086c6.i) {
            r(c0086c6);
        }
        if (this.s == null || (c0699y5 = this.t) == null) {
            f = this.v;
        } else {
            this.p.z.b(c0699y5.d);
            this.p.z.a(this.t.e);
            this.p.c = this.w;
            if (x) {
                Log.d("COUIPressAnimatorUnit", "handleTouchDown backAnimation:  按压参数尺寸: " + this.s.getClass().getSimpleName() + " mTargetHeight: " + this.h + " mTargetWidth: " + this.g + " 面积: " + (this.h * this.g) + " targetScale: " + this.v + " 按压速度 velocity: " + this.w + " 按压 bounce: " + this.t.e + " 按压 response: " + this.t.d + " mUseCandy: " + this.u);
            }
            f = this.v;
        }
        t(f);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void k(MotionEvent motionEvent, float f, float f2) {
        if (this.l) {
            C0086c5 c0086c5 = this.p;
            if (!c0086c5.i) {
                r(c0086c5);
            }
            if (this.t != null) {
                if (x) {
                    Log.v("COUIPressAnimatorUnit", "pressableConfig bounceRelease:" + this.t.g + " responseRelease:" + this.t.f);
                }
                this.p.z.b(this.t.f);
                this.p.z.a(this.t.g);
            }
            S6 s6 = this.a;
            this.p.h(s6 != null ? s6.i : 1.0E-4f);
            this.p.a(this);
            t(1.0f);
        }
        if (x) {
            Log.d("COUIPressAnimatorUnit", "handleTouchUp: " + this.p.i);
        }
        this.i = 0.0f;
        this.j = 0.0f;
        this.d = -1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public void l(float f, float f2, float f3, float f4) {
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void m() {
        if (this.b != null) {
            C0730z8 c0730z8 = Bi.h;
            Bi bi = Ci.a;
            Intrinsics.checkNotNullParameter(c0730z8, "<this>");
            this.s = Ci.a;
        }
        C0086c5 c0086c5G = AbstractC0335l4.g("COUIPressAnimatorUnit scale progress", this, 0.2f, 0.35f, new com.oplus.systemui.livealert.seedling.source.e(this), new T3(2));
        this.p = c0086c5G;
        S6 s6 = this.a;
        c0086c5G.h(s6 == null ? AbstractC0594uc.d(0.001f, 8.0E-4f, 0.002f) : AbstractC0594uc.d(s6.h, 8.0E-4f, 0.002f));
        this.p.a(new D4(0, this));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4
    public final void n() {
        reset();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0335l4, com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public final void reset() {
        super.reset();
        s(this.p);
        this.r = 1.0f;
        this.p.n();
        this.l = false;
    }

    public void t(float f) {
        this.p.k(f);
    }

    public final void u() {
        C0493qm c0493qm;
        C0493qm c0493qm2;
        Ai ai;
        Context context = this.k;
        float fMin = Math.min(this.g, this.h);
        this.u = fMin > 0.0f && ((float) Math.max(this.g, this.h)) / fMin > 2.0f;
        if (this.b != null) {
            C0730z8 c0730z8 = Bi.h;
            Bi bi = Ci.a;
            Intrinsics.checkNotNullParameter(c0730z8, "<this>");
            this.s = Ci.a;
        }
        Bi bi2 = this.s;
        if (bi2 != null) {
            if (this.t == null) {
                C0699y5 c0699y5 = new C0699y5();
                c0699y5.b = 0.88f;
                c0699y5.c = 0.97f;
                c0699y5.d = 0.13f;
                c0699y5.e = 0.18f;
                c0699y5.f = 0.35f;
                c0699y5.g = 0.62f;
                this.t = c0699y5;
            }
            if (this.u) {
                c0493qm = bi2.c;
                c0493qm2 = bi2.d;
            } else {
                c0493qm = bi2.a;
                c0493qm2 = bi2.b;
            }
            C0699y5 c0699y6 = this.t;
            c0699y6.b = 0.85f;
            c0699y6.c = 0.97f;
            c0699y6.d = c0493qm.b;
            c0699y6.e = c0493qm.a;
            c0699y6.f = c0493qm2.b;
            c0699y6.g = c0493qm2.a;
            float f = this.g;
            float f2 = this.h;
            bi2.getClass();
            float fA = Vn.a(context, 20);
            float f3 = fA * fA;
            this.s.getClass();
            float fA2 = Vn.a(context, EntranceTypeKt.ENTRANCE_HOST_ID_POI);
            float f4 = fA2 * fA2;
            Bi bi3 = this.s;
            bi3.getClass();
            C0195g3 bezier = bi3.g;
            Di tuning = new Di(f3, f4, bezier);
            Intrinsics.checkNotNullParameter(tuning, "tuning");
            C0712yi areaConfig = new C0712yi(f3, f4, 0.85f, 0.97f);
            C0740zi aspectRatioConfig = new C0740zi();
            Interpolator bezierInterpolator = AbstractC0324kl.x(bezier);
            Intrinsics.checkNotNullParameter(areaConfig, "areaConfig");
            Intrinsics.checkNotNullParameter(aspectRatioConfig, "aspectRatioConfig");
            Intrinsics.checkNotNullParameter(bezierInterpolator, "bezierInterpolator");
            float f5 = f * f2;
            if (f5 <= 0.0f) {
                ai = new Ai(1.0f, 1.0f, 1.0f, false);
            } else {
                float fA3 = com.heytap.log.a.a(0.97f, 0.85f, bezierInterpolator.getInterpolation((AbstractC0594uc.d(f5, f3, f4) - f3) / (f4 - f3)), 0.85f);
                float f6 = f / f2;
                float fMax = Math.max(f6, 1.0f / f6);
                if (fMax <= 2.0f) {
                    ai = new Ai(fA3, fA3, fA3, false);
                } else {
                    float interpolation = (bezierInterpolator.getInterpolation(AbstractC0594uc.d((fMax - 2.0f) / 13.0f, 0.0f, 1.0f)) * 0.14999998f) + 0.85f;
                    ai = new Ai(fA3, interpolation, (fA3 + interpolation) / 2.0f, true);
                }
            }
            float fMax2 = Math.max(0.4f, Math.min(1.0f, ai.d));
            Intrinsics.checkNotNullParameter(bezier, "bezier");
            this.v = fMax2;
            float f7 = this.r;
            this.t.getClass();
            this.w = -((f7 - fMax2) * 0.0f * 80.0f);
        }
    }
}
