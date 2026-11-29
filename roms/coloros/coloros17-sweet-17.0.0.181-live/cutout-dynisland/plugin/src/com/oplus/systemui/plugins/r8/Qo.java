package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Qo implements Comparable {
    public final short b;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.b & 65535, ((Qo) obj).b & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Qo) {
            return this.b == ((Qo) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b & 65535);
    }
}
