package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class N {
    public final int a;
    public int b;
    public final w c;

    public N(int i, int i2, w wVar) {
        this.a = i;
        this.b = i2;
        this.c = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n = (N) obj;
        return this.a == n.a && this.b == n.b && Intrinsics.areEqual(this.c, n.c);
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31);
        w wVar = this.c;
        return iC + (wVar == null ? 0 : wVar.hashCode());
    }

    public final String toString() {
        int i = this.b;
        StringBuilder sb = new StringBuilder("SegmentModel(length=");
        com.heytap.log.a.x(sb, this.a, ", color=", i, ", labelText=");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
