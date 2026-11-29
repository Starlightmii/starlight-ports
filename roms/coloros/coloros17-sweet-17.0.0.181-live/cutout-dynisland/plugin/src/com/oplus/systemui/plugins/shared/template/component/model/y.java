package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements B {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final CharSequence d;
    public final int e;

    public y(long j, boolean z, boolean z2, CharSequence label, int i) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = label;
        this.e = i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.C
    public final CharSequence a() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.C
    public final Integer b() {
        return Integer.valueOf(this.e);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.B
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.a == yVar.a && this.b == yVar.b && this.c == yVar.c && Intrinsics.areEqual(this.d, yVar.d) && this.e == yVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((this.d.hashCode() + com.heytap.log.a.d(com.heytap.log.a.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31);
    }

    public final String toString() {
        return "ElapsedRealtime(zeroElapsedRealtime=" + this.a + ", isTimer=" + this.b + ", useAdaptiveFormat=" + this.c + ", label=" + ((Object) this.d) + ", semanticStyle=" + this.e + ")";
    }
}
