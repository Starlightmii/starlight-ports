package com.oplus.systemui.plugins.r8;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Q5 {
    public final int a;
    public final int b;
    public final long c;
    public final CopyOnWriteArrayList d;
    public final boolean e;

    public Q5(int i, int i2, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CopyOnWriteArrayList subStepArr = new CopyOnWriteArrayList();
        Intrinsics.checkNotNullParameter(subStepArr, "subStepArr");
        this.a = i;
        this.b = i2;
        this.c = jCurrentTimeMillis;
        this.d = subStepArr;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q5)) {
            return false;
        }
        Q5 q5 = (Q5) obj;
        return this.a == q5.a && this.b == q5.b && this.c == q5.c && Intrinsics.areEqual(this.d, q5.d) && this.e == q5.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + AbstractC0517rj.c(this.c, com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31;
        boolean z = this.e;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iHashCode + r4;
    }

    public final String toString() {
        return "CardTrackStep(processCode=" + this.a + ", stepCode=" + this.b + ", timestamp=" + this.c + ", subStepArr=" + this.d + ", reportData=" + this.e + ")";
    }
}
