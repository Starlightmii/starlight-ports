package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.livealert.seedling.origin.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0023i extends com.heytap.log.strategy.f {
    public static final C0023i g = new C0023i();

    @Override // com.heytap.log.strategy.f
    public final boolean K(Context context, String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        r.f.n();
        return !r.b(pkgName);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C0023i);
    }

    public final int hashCode() {
        return 1677022757;
    }

    public final String toString() {
        return "ALL";
    }
}
