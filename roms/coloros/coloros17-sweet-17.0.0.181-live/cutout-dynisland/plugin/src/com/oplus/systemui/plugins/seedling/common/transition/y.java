package com.oplus.systemui.plugins.seedling.common.transition;

import android.content.Context;
import com.android.systemui.plugins.statusbar.UserProxy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y {
    public final Context a;
    public final int b;
    public final UserProxy c;

    public y(Context context, int i, UserProxy proxy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = context;
        this.b = i;
        this.c = proxy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.areEqual(this.a, yVar.a) && this.b == yVar.b && Intrinsics.areEqual(this.c, yVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "UserProxyWrapper(context=" + this.a + ", userId=" + this.b + ", proxy=" + this.c + ")";
    }
}
