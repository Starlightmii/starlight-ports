package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class S6 {
    public static final P3 l = new P3(20);
    public float a;
    public DragDirection b;
    public float c;
    public float d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;

    public S6(float f, DragDirection iolDragDirection, float f2, float f3, float f4, int i, int i2, float f5, float f6, float f7, float f8) {
        Intrinsics.checkNotNullParameter(iolDragDirection, "iolDragDirection");
        this.a = f;
        this.b = iolDragDirection;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = i;
        this.g = i2;
        this.h = f5;
        this.i = f6;
        this.j = f7;
        this.k = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S6)) {
            return false;
        }
        S6 s6 = (S6) obj;
        return Float.compare(this.a, s6.a) == 0 && this.b == s6.b && Float.compare(this.c, s6.c) == 0 && Float.compare(this.d, s6.d) == 0 && Float.compare(this.e, s6.e) == 0 && this.f == s6.f && this.g == s6.g && Float.compare(this.h, s6.h) == 0 && Float.compare(this.i, s6.i) == 0 && Float.compare(this.j, s6.j) == 0 && Float.compare(this.k, s6.k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.k) + com.heytap.log.a.b(this.j, com.heytap.log.a.b(this.i, com.heytap.log.a.b(this.h, com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, (this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "CommonParams(iolDeadZone=" + this.a + ", iolDragDirection=" + this.b + ", iolPivotX=" + this.c + ", iolPivotY=" + this.d + ", iolMaxScale=" + this.e + ", iolK1=" + this.f + ", iolK2=" + this.g + ", iolPressMinimumVisibleChange=" + this.h + ", iolPressHandUpMinimumVisibleChange=" + this.i + ", iolDeformMinimumVisibleChange=" + this.j + ", iolRubberMinimumVisibleChange=" + this.k + ')';
    }
}
