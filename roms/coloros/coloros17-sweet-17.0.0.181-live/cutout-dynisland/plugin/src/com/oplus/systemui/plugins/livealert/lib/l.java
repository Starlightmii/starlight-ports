package com.oplus.systemui.plugins.livealert.lib;

import android.content.Context;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public final Context a;
    public final Context b;
    public final int c;
    public final Looper d;

    public l(Context hostContext, Context pluginContext, int i, Looper bgLooper) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(bgLooper, "bgLooper");
        this.a = hostContext;
        this.b = pluginContext;
        this.c = i;
        this.d = bgLooper;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.a, lVar.a) && Intrinsics.areEqual(this.b, lVar.b) && this.c == lVar.c && Intrinsics.areEqual(this.d, lVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + com.heytap.log.a.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "LiveAlertContext(hostContext=" + this.a + ", pluginContext=" + this.b + ", userId=" + this.c + ", bgLooper=" + this.d + ")";
    }
}
