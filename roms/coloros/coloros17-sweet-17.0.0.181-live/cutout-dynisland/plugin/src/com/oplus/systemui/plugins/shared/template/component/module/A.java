package com.oplus.systemui.plugins.shared.template.component.module;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements x {
    public final float a;
    public final int b;
    public final int c;
    public float d;
    public float e;

    public A(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(A.class, obj.getClass())) {
            return false;
        }
        A a = (A) obj;
        return Float.compare(this.a, a.a) == 0 && this.b == a.b;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.a), Integer.valueOf(this.b), Boolean.FALSE);
    }

    public final String toString() {
        return "Segment(fraction=" + this.a + ", color=" + this.b + ", faded=false), start = " + this.d + ", end = " + this.e;
    }
}
