package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Jc {
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;

    public Jc(float[] fadeSize, float[] fadeColor, float[] fadeAlpha, float[] fadeOffset, float[] fadeScale, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(fadeSize, "fadeSize");
        Intrinsics.checkNotNullParameter(fadeColor, "fadeColor");
        Intrinsics.checkNotNullParameter(fadeAlpha, "fadeAlpha");
        Intrinsics.checkNotNullParameter(fadeOffset, "fadeOffset");
        Intrinsics.checkNotNullParameter(fadeScale, "fadeScale");
        this.a = fadeSize;
        this.b = fadeColor;
        this.c = fadeAlpha;
        this.d = fadeOffset;
        this.e = fadeScale;
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Jc.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.coui.appcompat.shadowedge.InnerShadowStyleSpec");
        Jc jc = (Jc) obj;
        return this.f == jc.f && this.g == jc.g && this.h == jc.h && this.i == jc.i && this.j == jc.j && Arrays.equals(this.a, jc.a) && Arrays.equals(this.b, jc.b) && Arrays.equals(this.c, jc.c) && Arrays.equals(this.d, jc.d) && Arrays.equals(this.e, jc.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + ((Arrays.hashCode(this.b) + ((Arrays.hashCode(this.a) + com.heytap.log.a.b(this.j, com.heytap.log.a.b(this.i, com.heytap.log.a.b(this.h, com.heytap.log.a.b(this.g, com.heytap.log.a.b(4.0f, Float.hashCode(this.f) * 31, 31), 31), 31), 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "InnerShadowStyleSpec(fadeSize=" + Arrays.toString(this.a) + ", fadeColor=" + Arrays.toString(this.b) + ", fadeAlpha=" + Arrays.toString(this.c) + ", fadeOffset=" + Arrays.toString(this.d) + ", fadeScale=" + Arrays.toString(this.e) + ", fadeIn=" + this.f + ", fadeInPara1=4.0, fadeInPara2=" + this.g + ", fadeOut=" + this.h + ", fadeOutPara1=" + this.i + ", fadeOutPara2=" + this.j + ')';
    }
}
