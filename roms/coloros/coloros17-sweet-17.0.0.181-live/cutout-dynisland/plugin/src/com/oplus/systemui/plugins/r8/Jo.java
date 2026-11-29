package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Jo implements Comparable {
    public final byte b;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.b & 255, ((Jo) obj).b & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Jo) {
            return this.b == ((Jo) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b & 255);
    }
}
