package com.oplus.systemui.plugins.shared.data.media.model;

import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m implements com.oplus.systemui.plugins.shared.template.component.model.v {
    public final ArrayList a;
    public final String b;
    public final Object c;

    public m(ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter("", "desc");
        this.a = items;
        this.b = "";
        this.c = kotlin.a.a(LazyThreadSafetyMode.c, new com.oplus.systemui.livealert.classic.origin.a(26, this));
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && hashCode() == ((m) obj).hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final int hashCode() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LAMiniCardModel(items=");
        sb.append(this.a);
        sb.append(", desc=");
        return com.heytap.log.a.j(sb, this.b, ")");
    }
}
