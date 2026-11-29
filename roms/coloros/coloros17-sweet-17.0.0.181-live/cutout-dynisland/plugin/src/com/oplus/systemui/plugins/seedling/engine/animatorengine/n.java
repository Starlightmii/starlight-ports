package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public FragmentStatus a;
    public long b;
    public long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.a == nVar.a && this.b == nVar.b && this.c == nVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0517rj.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "StatusInfo(status=" + this.a + ", startTime=" + this.b + ", endTime=" + this.c + ")";
    }
}
