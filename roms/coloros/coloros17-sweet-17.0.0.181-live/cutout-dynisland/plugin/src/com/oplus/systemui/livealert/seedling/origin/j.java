package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends com.heytap.log.strategy.f {
    public final ArrayList g;

    public j(ArrayList pkgList) {
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        this.g = pkgList;
    }

    @Override // com.heytap.log.strategy.f
    public final boolean K(Context context, String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return !this.g.contains(pkgName);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.areEqual(this.g, ((j) obj).g);
    }

    public final int hashCode() {
        return this.g.hashCode();
    }

    public final String toString() {
        return "DisabledSeedling(pkgList=" + this.g + ")";
    }
}
