package com.oplus.systemui.plugins.seedling.util;

import android.os.SystemClock;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final int a;
    public long b;
    public long c;
    public final com.oplus.systemui.livealert.classic.source.d d;

    public j(int i, long j, com.oplus.systemui.livealert.classic.source.d observe) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Intrinsics.checkNotNullParameter(observe, "observe");
        this.a = i;
        this.b = j;
        this.c = jUptimeMillis;
        this.d = observe;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a == jVar.a && this.b == jVar.b && this.c == jVar.c && Intrinsics.areEqual(this.d, jVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0517rj.c(this.c, AbstractC0517rj.c(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "TaskData(runFlag=" + this.a + ", delay=" + this.b + ", executeTime=" + this.c + ", observe=" + this.d + ")";
    }
}
