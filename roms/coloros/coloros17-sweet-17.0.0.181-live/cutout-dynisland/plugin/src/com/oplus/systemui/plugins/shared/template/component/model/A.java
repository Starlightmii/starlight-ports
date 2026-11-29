package com.oplus.systemui.plugins.shared.template.component.model;

import java.time.Duration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements B {
    public final Duration a;
    public final boolean b;
    public final boolean c;
    public final CharSequence d;
    public final int e;

    public A(Duration pausedDuration, boolean z, boolean z2, CharSequence label, int i) {
        Intrinsics.checkNotNullParameter(pausedDuration, "pausedDuration");
        Intrinsics.checkNotNullParameter(label, "label");
        this.a = pausedDuration;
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
        if (!(obj instanceof A)) {
            return false;
        }
        A a = (A) obj;
        return Intrinsics.areEqual(this.a, a.a) && this.b == a.b && this.c == a.c && Intrinsics.areEqual(this.d, a.d) && this.e == a.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((this.d.hashCode() + com.heytap.log.a.d(com.heytap.log.a.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Paused(pausedDuration=");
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
