package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Mo implements Comparable {
    public final int b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.b ^ Integer.MIN_VALUE, ((Mo) obj).b ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Mo) {
            return this.b == ((Mo) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(((long) this.b) & 4294967295L);
    }
}
