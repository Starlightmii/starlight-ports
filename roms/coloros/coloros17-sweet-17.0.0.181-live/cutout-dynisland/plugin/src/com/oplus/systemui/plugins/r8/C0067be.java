package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0067be implements Comparable {
    public static final C0067be c = new C0067be();
    public final int b = 131328;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0067be other = (C0067be) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.b - other.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0067be c0067be = obj instanceof C0067be ? (C0067be) obj : null;
        return c0067be != null && this.b == c0067be.b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return "2.1.0";
    }
}
