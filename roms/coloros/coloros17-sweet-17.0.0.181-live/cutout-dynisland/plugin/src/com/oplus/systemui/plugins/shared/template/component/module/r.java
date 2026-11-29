package com.oplus.systemui.plugins.shared.template.component.module;

import com.oplus.systemui.plugins.shared.template.component.model.L;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements q {
    public final int a;
    public final L b;

    public r(int i, L l) {
        this.a = i;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Intrinsics.areEqual(r.class, obj.getClass()) && this.a == ((r) obj).a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a));
    }

    public final String toString() {
        return com.heytap.log.a.i(new StringBuilder("Point(color="), this.a, ")");
    }
}
