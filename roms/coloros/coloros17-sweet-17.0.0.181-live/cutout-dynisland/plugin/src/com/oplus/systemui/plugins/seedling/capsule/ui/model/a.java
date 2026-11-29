package com.oplus.systemui.plugins.seedling.capsule.ui.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.heytap.log.core.bean.b {
    public final String c;
    public final boolean d;

    public a(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.c = key;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Click-" + this.c + "-" + this.d;
    }
}
