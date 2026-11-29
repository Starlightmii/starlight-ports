package com.oplus.systemui.plugins.seedling.capsule.animation;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class K {
    public final StatusBarAnimationType a;
    public final long[] b;
    public final long c;
    public final long d;

    public K(StatusBarAnimationType type, long[] durations, long j, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(durations, "durations");
        this.a = type;
        this.b = durations;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return this.a == k.a && Intrinsics.areEqual(this.b, k.b) && this.c == k.c && this.d == k.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0517rj.c(this.c, (Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "AnimatorProperties(type=" + this.a + ", durations=" + Arrays.toString(this.b) + ", totalDuration=" + this.c + ", delay=" + this.d + ")";
    }
}
