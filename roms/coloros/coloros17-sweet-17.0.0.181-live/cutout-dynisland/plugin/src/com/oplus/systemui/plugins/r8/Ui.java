package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Ui {
    public final String a;
    public final Long b;

    public Ui(String serviceId, Long l) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        this.a = serviceId;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ui)) {
            return false;
        }
        Ui ui = (Ui) obj;
        return Intrinsics.areEqual(this.a, ui.a) && Intrinsics.areEqual(this.b, ui.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "QueryEntity(serviceId=" + this.a + ", version=" + this.b + ')';
    }
}
