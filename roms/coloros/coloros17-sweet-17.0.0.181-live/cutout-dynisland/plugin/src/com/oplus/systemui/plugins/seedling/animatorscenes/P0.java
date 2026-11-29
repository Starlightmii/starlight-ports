package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class P0 {
    public final StatusBarAnimationType a;
    public final long[] b;
    public final long c;

    public P0(StatusBarAnimationType type, long[] durations, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(durations, "durations");
        this.a = type;
        this.b = durations;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P0)) {
            return false;
        }
        P0 p0 = (P0) obj;
        return this.a == p0.a && Intrinsics.areEqual(this.b, p0.b) && this.c == p0.c;
    }

    public final int hashCode() {
        return Long.hashCode(0L) + AbstractC0517rj.c(this.c, (Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "AnimatorProperties(type=" + this.a + ", durations=" + Arrays.toString(this.b) + ", totalDuration=" + this.c + ", delay=0)";
    }
}
