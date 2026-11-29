package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0151ef implements Iterable, KMappedMarker {
    public final long b;
    public final long c;
    public final long d;

    public C0151ef(long j, long j2) {
        this.b = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.c = j2;
        this.d = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0151ef)) {
            return false;
        }
        long j = this.b;
        long j2 = this.c;
        if (j > j2) {
            C0151ef c0151ef = (C0151ef) obj;
            if (c0151ef.b > c0151ef.c) {
                return true;
            }
        }
        C0151ef c0151ef2 = (C0151ef) obj;
        return j == c0151ef2.b && j2 == c0151ef2.c;
    }

    public final int hashCode() {
        long j = this.b;
        long j2 = this.c;
        if (j > j2) {
            return -1;
        }
        return (int) ((((long) 31) * (j ^ (j >>> 32))) + ((j2 >>> 32) ^ j2));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0124df(this.b, this.c, this.d);
    }

    public final String toString() {
        return this.b + ".." + this.c;
    }
}
