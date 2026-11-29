package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class M {
    public final int a;
    public final L b;
    public final int c;
    public final w d;

    public M(int i, L l, int i2, w wVar) {
        this.a = i;
        this.b = l;
        this.c = i2;
        this.d = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m = (M) obj;
        return this.a == m.a && Intrinsics.areEqual(this.b, m.b) && this.c == m.c && Intrinsics.areEqual(this.d, m.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        L l = this.b;
        int iC = com.heytap.log.a.c(this.c, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31);
        w wVar = this.d;
        return iC + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        return "PointModel(position=" + this.a + ", icon=" + this.b + ", color=" + this.c + ", labelText=" + this.d + ")";
    }
}
