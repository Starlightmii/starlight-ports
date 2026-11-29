package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Q {
    public final int a;
    public final int b;
    public final int c;
    public final SpanTypes d;
    public final Integer e;

    public Q(int i, int i2, int i3, SpanTypes spanType, Integer num) {
        Intrinsics.checkNotNullParameter(spanType, "spanType");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = spanType;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q = (Q) obj;
        return this.a == q.a && this.b == q.b && this.c == q.c && this.d == q.d && Intrinsics.areEqual(this.e, q.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31;
        Integer num = this.e;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "SpanAttr(start=" + this.a + ", end=" + this.b + ", flag=" + this.c + ", spanType=" + this.d + ", colorArgb=" + this.e + ")";
    }
}
