package com.oplus.systemui.plugins.r8;

import android.animation.TimeInterpolator;
import android.view.animation.PathInterpolator;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Wh {
    public final String a;
    public final Serializable b;
    public TimeInterpolator c;
    public final long d;

    public Wh(String name, Serializable serializable, PathInterpolator interpolator, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter("bezier", "ipol");
        this.a = name;
        this.b = serializable;
        this.c = interpolator;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wh)) {
            return false;
        }
        Wh wh = (Wh) obj;
        return Intrinsics.areEqual(this.a, wh.a) && Intrinsics.areEqual(this.b, wh.b) && Intrinsics.areEqual(this.c, wh.c) && this.d == wh.d && Intrinsics.areEqual("bezier", "bezier");
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Serializable serializable = this.b;
        return ((Long.hashCode(0L) + AbstractC0517rj.c(this.d, (this.c.hashCode() + ((iHashCode + (serializable == null ? 0 : serializable.hashCode())) * 31)) * 31, 31)) * 31) - 1392296225;
    }

    public final String toString() {
        return "Param(name=" + this.a + ", defaultValue=" + this.b + ", interpolator=" + this.c + ", duration=" + this.d + ", delay=0, ipol=bezier)";
    }
}
