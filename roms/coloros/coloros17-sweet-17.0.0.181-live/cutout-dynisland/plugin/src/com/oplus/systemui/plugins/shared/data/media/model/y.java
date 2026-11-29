package com.oplus.systemui.plugins.shared.data.media.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final A a;
    public final q b;

    public y(A a, q qVar) {
        this.a = a;
        this.b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (Intrinsics.areEqual(this.b, yVar.b)) {
            return Intrinsics.areEqual(this.a, yVar.a);
        }
        return false;
    }

    public final int hashCode() {
        A a = this.a;
        int iHashCode = (a != null ? a.hashCode() : 0) * 31;
        q qVar = this.b;
        return iHashCode + (qVar != null ? qVar.hashCode() : 0);
    }

    public final String toString() {
        return "MultiIconModel(staticIcon=" + this.a + ", lottieIcon=" + this.b + ")";
    }
}
