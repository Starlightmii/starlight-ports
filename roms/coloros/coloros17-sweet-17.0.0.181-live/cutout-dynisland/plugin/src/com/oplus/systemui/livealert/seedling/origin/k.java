package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k extends com.heytap.log.strategy.f {
    public static final k g = new k();

    @Override // com.heytap.log.strategy.f
    public final boolean K(Context context, String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return true;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof k);
    }

    public final int hashCode() {
        return 1009863889;
    }

    public final String toString() {
        return "EMPTY";
    }
}
