package com.oplus.systemui.plugins.seedling.capsule.ui.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.heytap.log.core.bean.b {
    public final String c;

    public b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.c = key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.c, ((b) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "LongClick-" + this.c;
    }
}
