package com.oplus.systemui.plugins.seedling.common.transition;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes2.dex */
public final class u {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public u(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.a == uVar.a && this.b == uVar.b && this.c == uVar.c && this.d == uVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0517rj.c(this.c, AbstractC0517rj.c(this.b, AbstractC0517rj.c(0L, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Timings(totalDuration=" + this.a + ", contentBeforeFadeOutDelay=0, contentBeforeFadeOutDuration=" + this.b + ", contentAfterFadeInDelay=" + this.c + ", contentAfterFadeInDuration=" + this.d + ")";
    }
}
