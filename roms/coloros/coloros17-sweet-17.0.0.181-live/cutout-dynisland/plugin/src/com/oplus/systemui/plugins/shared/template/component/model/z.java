package com.oplus.systemui.plugins.shared.template.component.model;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements B {
    public final Instant a;
    public final boolean b;
    public final boolean c;
    public final CharSequence d;
    public final int e;

    public z(Instant zeroTime, boolean z, boolean z2, CharSequence label, int i) {
        Intrinsics.checkNotNullParameter(zeroTime, "zeroTime");
        Intrinsics.checkNotNullParameter(label, "label");
        this.a = zeroTime;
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
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.a, zVar.a) && this.b == zVar.b && this.c == zVar.c && Intrinsics.areEqual(this.d, zVar.d) && this.e == zVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((this.d.hashCode() + com.heytap.log.a.d(com.heytap.log.a.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Instant(zeroTime=");
        sb.append(this.a);
        sb.append(", isTimer=");
        sb.append(this.b);
        sb.append(", useAdaptiveFormat=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append((Object) this.d);
        sb.append(", semanticStyle=");
        return com.heytap.log.a.i(sb, this.e, ")");
    }
}
