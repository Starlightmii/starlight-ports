package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0409nm {
    public final R7 c;
    public final R7 d;
    public boolean e;
    public float f;
    public float g;
    public final float i;
    public float k;
    public final C0390n3 l;
    public final C0390n3 m;
    public final defpackage.c n;
    public final defpackage.c o;
    public final defpackage.c p;
    public final defpackage.c q;
    public final defpackage.c r;
    public final C0667x1 s;
    public C0409nm a = null;
    public C0409nm b = null;
    public float h = 0.0f;
    public float j = 0.0f;

    public C0409nm(defpackage.c cVar, C0520rm c0520rm) {
        defpackage.c cVar2 = new defpackage.c();
        this.n = cVar2;
        this.o = new defpackage.c();
        defpackage.c cVar3 = new defpackage.c();
        this.p = cVar3;
        this.q = new defpackage.c();
        this.s = new C0667x1(17);
        this.r = cVar;
        this.l = c0520rm.a;
        C0390n3 c0390n3 = c0520rm.b;
        this.m = c0390n3;
        this.e = false;
        this.c = new R7(4);
        this.d = new R7(4);
        if (c0520rm.d < 0.0f || c0520rm.e < 0.0f) {
            return;
        }
        defpackage.c cVar4 = c0520rm.c;
        float f = cVar4.b;
        cVar3.b = f;
        float f2 = cVar4.c;
        cVar3.c = f2;
        cVar2.b = f;
        cVar2.c = f2;
        cVar2.c(c0390n3.a);
        this.i = Float.MAX_VALUE;
        this.f = c0520rm.d;
        this.g = c0520rm.e;
    }

    public final String toString() {
        return "Spring{mIsSolved=" + this.e + ", mFrequencyHz=" + this.f + ", mDampingRatio=" + this.g + ", mBeta=" + this.h + ", mMaxForce=" + this.i + ", mGamma=" + this.j + ", mInvMass=" + this.k + ", mTarget=" + this.p + ", mLocalAnchor=" + this.n + ", mPositionCenter=" + this.o + ", mImpulse=" + this.q + ", mImpulseTemp=" + this.r + "}@" + hashCode();
    }
}
