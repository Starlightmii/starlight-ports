package com.oplus.systemui.plugins.r8;

import android.graphics.RectF;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0390n3 {
    public final defpackage.c a;
    public final defpackage.c b;
    public final defpackage.c c;
    public final defpackage.c d;
    public final defpackage.c e;
    public final defpackage.c f;
    public Ka g;
    public RectF h;
    public RectF i;
    public C0390n3 j;
    public R7 k;
    public boolean l;
    public float m;
    public float n;
    public float o;
    public final float p;
    public float q;
    public float r;
    public float s;
    public final int t;
    public final int u;
    public final boolean v;
    public boolean w;
    public String x;

    public C0390n3(defpackage.c cVar, int i, int i2, float f, float f2) {
        defpackage.c cVar2 = new defpackage.c();
        this.a = cVar2;
        this.b = new defpackage.c();
        this.c = new defpackage.c();
        this.d = new defpackage.c(5, 0.0f, 0.0f);
        this.e = new defpackage.c();
        this.f = new defpackage.c();
        this.g = null;
        this.l = false;
        this.m = 50.0f;
        this.v = false;
        this.w = false;
        this.x = "";
        this.t = i;
        this.u = i2;
        cVar2.b = cVar.b;
        cVar2.c = cVar.c;
        this.p = 1.0f;
        b(f, f2);
        this.v = true;
        this.k = null;
        this.j = null;
    }

    public final void a(RectF rectF) {
        if (rectF == null || rectF.isEmpty()) {
            return;
        }
        if (this.h == null) {
            this.h = new RectF();
        }
        RectF rectF2 = this.h;
        float f = rectF.left;
        float f2 = AbstractC0423o8.Y0;
        rectF2.set(f / f2, rectF.top / f2, rectF.right / f2, rectF.bottom / f2);
    }

    public final void b(float f, float f2) {
        this.n = f;
        this.o = f2;
        if (this.t == 0) {
            this.q = 1.0f;
            this.r = 1.0f;
            this.s = 0.0f;
            return;
        }
        float f3 = f * f2 * this.p;
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        this.q = f3;
        this.r = 1.0f / f3;
        this.s = (((float) StrictMath.sqrt(f3)) * 2.8600001f) + 2.2141f;
        if (!this.v || this.u == 1) {
            float f4 = this.n * 0.5f;
            float f5 = this.o * 0.5f;
            defpackage.c cVar = this.b;
            cVar.b = f4;
            cVar.c = f5;
            defpackage.c cVar2 = this.c;
            defpackage.c cVar3 = this.a;
            cVar2.b = cVar3.b;
            cVar2.c = cVar3.c;
            cVar2.a(cVar);
        }
    }

    public final boolean c(Ka ka) {
        RectF rectF = this.h;
        if (rectF == null || rectF.isEmpty()) {
            return false;
        }
        this.g = ka;
        if (this.i == null) {
            this.i = new RectF();
        }
        RectF rectF2 = this.i;
        RectF rectF3 = this.h;
        float f = rectF3.left;
        defpackage.c cVar = this.d;
        float f2 = cVar.b;
        float f3 = rectF3.top;
        float f4 = cVar.c;
        rectF2.set(f + f2, f3 + f4, rectF3.right - (this.n - f2), rectF3.bottom - (this.o - f4));
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Body{mType=");
        sb.append(this.t);
        sb.append(", mProperty=");
        sb.append(this.u);
        sb.append(", mLinearVelocity=");
        defpackage.c cVar = this.e;
        sb.append(cVar);
        sb.append(", mLinearDamping=");
        sb.append(this.s);
        sb.append(", mPosition=");
        sb.append(this.a);
        sb.append(", mHookPosition=");
        sb.append(this.d);
        sb.append(", mOriginActiveRect=");
        sb.append(this.h);
        sb.append(", mActiveRect=");
        sb.append(this.i);
        sb.append(", mMassCenter='");
        sb.append(this.b);
        sb.append(", mWorldCenter='");
        sb.append(this.c);
        sb.append(", mLinearVelocity='");
        sb.append(cVar);
        sb.append(", mForce='");
        sb.append(this.f);
        sb.append(", mWidth='");
        sb.append(this.n);
        sb.append(", mHeight='");
        sb.append(this.o);
        sb.append(", mDensity='");
        sb.append(this.p);
        sb.append(", mMass='");
        sb.append(this.q);
        sb.append(", mInvMass='");
        sb.append(this.r);
        sb.append(", mLinearDamping='");
        sb.append(this.s);
        sb.append(", mType='");
        sb.append(this.t);
        sb.append(", mIsSolved='");
        sb.append(this.w);
        sb.append(", mTag='");
        sb.append(this.x);
        sb.append("}@");
        sb.append(hashCode());
        return sb.toString();
    }
}
