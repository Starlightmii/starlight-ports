package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class D0 {
    public final String a;
    public final long b;
    public final long c;
    public final long d;

    public D0(long j, long j2, String name, long j3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D0)) {
            return false;
        }
        D0 d0 = (D0) obj;
        return Intrinsics.areEqual(this.a, d0.a) && this.b == d0.b && this.c == d0.c && this.d == d0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0517rj.c(this.c, AbstractC0517rj.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "AnimStat(name=" + this.a + ", startTime=" + this.b + ", endTime=" + this.c + ", duration=" + this.d + ")";
    }
}
