package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Ob {
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;

    public Ob(float[] rectLineSize, float[] rectLineColor, float[] rectLineNear, float[] rectLineFar, float[] rectLineAlpha, float[] rectLineFade) {
        Intrinsics.checkNotNullParameter(rectLineSize, "rectLineSize");
        Intrinsics.checkNotNullParameter(rectLineColor, "rectLineColor");
        Intrinsics.checkNotNullParameter(rectLineNear, "rectLineNear");
        Intrinsics.checkNotNullParameter(rectLineFar, "rectLineFar");
        Intrinsics.checkNotNullParameter(rectLineAlpha, "rectLineAlpha");
        Intrinsics.checkNotNullParameter(rectLineFade, "rectLineFade");
        this.a = rectLineSize;
        this.b = rectLineColor;
        this.c = rectLineNear;
        this.d = rectLineFar;
        this.e = rectLineAlpha;
        this.f = rectLineFade;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Ob.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.coui.appcompat.shadowedge.GradientStrokeStyleSpec");
        Ob ob = (Ob) obj;
        ob.getClass();
        return Arrays.equals(this.a, ob.a) && Arrays.equals(this.b, ob.b) && Arrays.equals(this.c, ob.c) && Arrays.equals(this.d, ob.d) && Arrays.equals(this.e, ob.e) && Arrays.equals(this.f, ob.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + ((Arrays.hashCode(this.b) + ((Arrays.hashCode(this.a) + com.heytap.log.a.b(0.8f, com.heytap.log.a.b(4.0f, Float.hashCode(0.0f) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GradientStrokeStyleSpec(rectLineSize=" + Arrays.toString(this.a) + ", rectLineColor=" + Arrays.toString(this.b) + ", rectLineNear=" + Arrays.toString(this.c) + ", rectLineFar=" + Arrays.toString(this.d) + ", rectLineAlpha=" + Arrays.toString(this.e) + ", rectLineFade=" + Arrays.toString(this.f) + ", angle=0.0, rectLinePara1=4.0, rectLinePara2=0.8)";
    }
}
