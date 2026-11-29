package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Yn {
    public static final C0730z8 m = new C0730z8(25);
    public float a;
    public float b;
    public float c;
    public float d;
    public final C0493qm e;
    public final C0493qm f;
    public final C0493qm g;
    public final float h;
    public final int i;
    public final int j;
    public final C0195g3 k;
    public final boolean l;

    public Yn(float f, float f2, float f3, float f4, C0493qm iolDragSpring, C0493qm iolHandUpSpring, C0493qm iolHandUpSpringLargeArea, float f5, int i, int i2, C0195g3 iolHandUpAreaBezier, boolean z) {
        Intrinsics.checkNotNullParameter(iolDragSpring, "iolDragSpring");
        Intrinsics.checkNotNullParameter(iolHandUpSpring, "iolHandUpSpring");
        Intrinsics.checkNotNullParameter(iolHandUpSpringLargeArea, "iolHandUpSpringLargeArea");
        Intrinsics.checkNotNullParameter(iolHandUpAreaBezier, "iolHandUpAreaBezier");
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = iolDragSpring;
        this.f = iolHandUpSpring;
        this.g = iolHandUpSpringLargeArea;
        this.h = f5;
        this.i = i;
        this.j = i2;
        this.k = iolHandUpAreaBezier;
        this.l = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Yn)) {
            return false;
        }
        Yn yn = (Yn) obj;
        return Float.compare(this.a, yn.a) == 0 && Float.compare(this.b, yn.b) == 0 && Float.compare(this.c, yn.c) == 0 && Float.compare(this.d, yn.d) == 0 && Intrinsics.areEqual(this.e, yn.e) && Intrinsics.areEqual(this.f, yn.f) && Intrinsics.areEqual(this.g, yn.g) && Float.compare(this.h, yn.h) == 0 && this.i == yn.i && this.j == yn.j && Intrinsics.areEqual(this.k, yn.k) && this.l == yn.l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l) + ((this.k.hashCode() + com.heytap.log.a.c(this.j, com.heytap.log.a.c(this.i, com.heytap.log.a.b(this.h, (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31)) * 31)) * 31)) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "TouchMotionTierParams(iolMaxStretchDistance=" + this.a + ", iolRubberCurveRatio=" + this.b + ", iolMaxDeformRubberDistance=" + this.c + ", iolDeformRubberCurveRatio=" + this.d + ", iolDragSpring=" + this.e + ", iolHandUpSpring=" + this.f + ", iolHandUpSpringLargeArea=" + this.g + ", iolHandUpMaxInitialVelocity=" + this.h + ", iolHandUpSmallAreaRefWidthDp=" + this.i + ", iolHandUpLargeAreaRefWidthDp=" + this.j + ", iolHandUpAreaBezier=" + this.k + ", iolHandUpAreaAttenuationEnabled=" + this.l + ')';
    }
}
