package com.oplus.systemui.plugins.shared.data.media.model;

import java.util.List;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final List a;
    public final Object b = kotlin.a.a(LazyThreadSafetyMode.c, new com.oplus.systemui.livealert.classic.origin.a(28, this));

    public s(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && hashCode() == ((s) obj).hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final int hashCode() {
        return ((Number) this.b.getValue()).intValue();
    }

    public final String toString() {
        return "LyricModel(lines=" + this.a + ")";
    }
}
