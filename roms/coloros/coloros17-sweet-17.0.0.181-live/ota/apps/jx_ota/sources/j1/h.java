package j1;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import androidx.core.view.z;
import androidx.recyclerview.widget.e0;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public class h extends g implements g1.f {
    public static final boolean x = Log.isLoggable("COUIPressAnimatorUnit", 3);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g1.i f10294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public k1.c f10297s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s f10298t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10299u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10300v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f10301w;

    public h(Context context) {
        super(context);
        this.f10295q = 1.0f;
        this.f10296r = 1.0f;
        this.f10299u = false;
        this.f10300v = 1.0f;
        this.f10301w = 0.0f;
    }

    public final void A() {
        g3.b bVar;
        g3.b bVar2;
        r rVar;
        float fMin = Math.min(this.f10286g, this.f10287h);
        boolean z10 = fMin > 0.0f && ((float) Math.max(this.f10286g, this.f10287h)) / fMin > 2.0f;
        this.f10299u = z10;
        if (this.f10283b != null) {
            this.f10297s = k1.d.f10615a;
        }
        k1.c cVar = this.f10297s;
        if (cVar != null) {
            if (this.f10298t == null) {
                s sVar = new s(0);
                sVar.f10339b = 0.88f;
                sVar.c = 0.97f;
                sVar.d = 0.13f;
                sVar.f10340e = 0.18f;
                sVar.f10341f = 0.35f;
                sVar.f10342g = 0.62f;
                this.f10298t = sVar;
            }
            if (z10) {
                bVar = cVar.c;
                bVar2 = cVar.d;
            } else {
                bVar = cVar.f10600a;
                bVar2 = cVar.f10601b;
            }
            s sVar2 = this.f10298t;
            float f3 = cVar.f10609l;
            sVar2.f10339b = f3;
            float f10 = cVar.f10610m;
            sVar2.c = f10;
            sVar2.d = bVar.f9081b;
            sVar2.f10340e = bVar.f9080a;
            sVar2.f10341f = bVar2.f9081b;
            sVar2.f10342g = bVar2.f9080a;
            float f11 = this.f10286g;
            float f12 = this.f10287h;
            float fA = e0.a(this.f10290k, cVar.f10607j);
            float f13 = fA * fA;
            float fA2 = e0.a(this.f10290k, this.f10297s.f10608k);
            float f14 = fA2 * fA2;
            k1.c cVar2 = this.f10297s;
            float f15 = cVar2.f10606i;
            g3.a bezier = cVar2.f10614q;
            kotlin.jvm.internal.j.g(bezier, "bezier");
            Interpolator interpolatorB = t.b(bezier);
            float f16 = f11 * f12;
            if (f16 <= 0.0f) {
                rVar = new r(1.0f, 1.0f, 1.0f, false);
            } else {
                float fA3 = androidx.view.e.a(f10, f3, interpolatorB.getInterpolation((hg.c.h(f16, f13, f14) - f13) / (f14 - f13)), f3);
                float f17 = f11 / f12;
                float fMax = Math.max(f17, 1.0f / f17);
                if (fMax <= f15) {
                    rVar = new r(fA3, fA3, fA3, false);
                } else {
                    float interpolation = interpolatorB.getInterpolation(hg.c.h((fMax - f15) / (cVar2.f10611n - f15), 0.0f, 1.0f));
                    float f18 = cVar2.f10613p;
                    float f19 = cVar2.f10612o;
                    float fA4 = androidx.view.e.a(f18, f19, interpolation, f19);
                    rVar = new r(fA3, fA4, (fA3 + fA4) / 2.0f, true);
                }
            }
            float fMax2 = Math.max(0.4f, Math.min(1.0f, rVar.d));
            this.f10300v = fMax2;
            float f20 = this.f10296r;
            this.f10298t.getClass();
            this.f10301w = -((f20 - fMax2) * 0.0f * 80.0f);
        }
    }

    @Override // j1.d
    public void cancel() {
        x(this.f10294p);
        this.f10294p.c();
        this.f10291l = false;
    }

    @Override // j1.d
    public final void d(m mVar) {
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_X, this.f10296r);
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_Y, this.f10296r);
        if (x) {
            Log.d("COUIPressAnimatorUnit", "contribute mScale: " + this.f10296r);
        }
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        if (!this.f10294p.f9042i) {
            if (x) {
                Log.d("COUIPressAnimatorUnit", "onAnimationEnd: " + f3 + " velocity = " + f10);
            }
            this.f10291l = false;
        }
        hVar.f(this);
    }

    @Override // j1.g, j1.d
    public final void f(boolean z10) {
        super.f(z10);
        if (z10) {
            z();
            return;
        }
        x(this.f10294p);
        this.f10296r = 1.0f;
        this.f10294p.n();
        this.f10294p.j(this.f10296r);
        this.f10291l = false;
    }

    @Override // j1.g
    public final float j() {
        return 0.0f;
    }

    @Override // j1.g
    public final float k() {
        return 0.0f;
    }

    @Override // j1.g
    public final void l() {
        v();
        A();
        g1.i iVar = this.f10294p;
        if (iVar != null) {
            k1.a aVar = this.f10282a;
            iVar.h(aVar == null ? hg.c.h(0.001f, 8.0E-4f, 0.002f) : hg.c.h(aVar.f10595h, 8.0E-4f, 0.002f));
        }
    }

    @Override // j1.g
    public final void o(MotionEvent motionEvent) {
        q(motionEvent, 0.0f, 0.0f);
    }

    @Override // j1.g
    public final void p(MotionEvent motionEvent) {
        float f3;
        s sVar;
        super.p(motionEvent);
        this.f10291l = true;
        A();
        g1.i iVar = this.f10294p;
        if (iVar != null) {
            k1.a aVar = this.f10282a;
            iVar.h(aVar == null ? hg.c.h(0.001f, 8.0E-4f, 0.002f) : hg.c.h(aVar.f10595h, 8.0E-4f, 0.002f));
        }
        g1.i iVar2 = this.f10294p;
        if (!iVar2.f9042i) {
            w(iVar2);
        }
        if (this.f10297s == null || (sVar = this.f10298t) == null) {
            f3 = this.f10300v;
        } else {
            this.f10294p.x.b(sVar.d);
            this.f10294p.x.a(this.f10298t.f10340e);
            this.f10294p.c = this.f10301w;
            if (x) {
                Log.d("COUIPressAnimatorUnit", "handleTouchDown backAnimation:  按压参数尺寸: " + this.f10297s.getClass().getSimpleName() + " mTargetHeight: " + this.f10287h + " mTargetWidth: " + this.f10286g + " 面积: " + (this.f10287h * this.f10286g) + " targetScale: " + this.f10300v + " 按压速度 velocity: " + this.f10301w + " 按压 bounce: " + this.f10298t.f10340e + " 按压 response: " + this.f10298t.d + " mUseCandy: " + this.f10299u);
            }
            f3 = this.f10300v;
        }
        y(f3);
    }

    @Override // j1.g
    public final void q(MotionEvent motionEvent, float f3, float f10) {
        if (this.f10291l) {
            z();
        }
        if (x) {
            Log.d("COUIPressAnimatorUnit", "handleTouchUp: " + this.f10294p.f9042i);
        }
        this.f10288i = 0.0f;
        this.f10289j = 0.0f;
        this.d = -1;
    }

    @Override // j1.g
    public void r(float f3, float f10, float f11, float f12) {
    }

    @Override // j1.g
    public final void s() {
        if (this.f10283b != null) {
            this.f10297s = k1.d.f10615a;
        }
        g1.i iVarM = g.m("COUIPressAnimatorUnit scale progress", this, 0.2f, 0.35f, new androidx.window.area.c(this, 8), new z(8));
        this.f10294p = iVarM;
        k1.a aVar = this.f10282a;
        iVarM.h(aVar == null ? hg.c.h(0.001f, 8.0E-4f, 0.002f) : hg.c.h(aVar.f10595h, 8.0E-4f, 0.002f));
        this.f10294p.a(new androidx.recyclerview.widget.f(this, 3));
    }

    @Override // j1.g
    public final void t() {
        f(false);
    }

    public void y(float f3) {
        this.f10294p.k(f3);
    }

    public final void z() {
        g1.i iVar = this.f10294p;
        if (!iVar.f9042i) {
            w(iVar);
        }
        if (this.f10298t != null) {
            if (x) {
                Log.v("COUIPressAnimatorUnit", "pressableConfig bounceRelease:" + this.f10298t.f10342g + " responseRelease:" + this.f10298t.f10341f);
            }
            this.f10294p.x.b(this.f10298t.f10341f);
            this.f10294p.x.a(this.f10298t.f10342g);
        }
        k1.a aVar = this.f10282a;
        this.f10294p.h(aVar != null ? aVar.f10596i : 1.0E-4f);
        this.f10294p.a(this);
        y(1.0f);
    }
}
