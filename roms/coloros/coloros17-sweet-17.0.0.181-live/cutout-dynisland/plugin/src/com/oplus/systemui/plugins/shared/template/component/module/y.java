package com.oplus.systemui.plugins.shared.template.component.module;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements x {
    public final int a;

    public y(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Intrinsics.areEqual(y.class, obj.getClass()) && this.a == ((y) obj).a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a));
    }

    public final String toString() {
        return com.heytap.log.a.i(new StringBuilder("Point(color="), this.a, ")");
    }
}
