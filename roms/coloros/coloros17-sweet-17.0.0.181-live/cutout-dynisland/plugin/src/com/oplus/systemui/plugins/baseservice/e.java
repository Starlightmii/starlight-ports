package com.oplus.systemui.plugins.baseservice;

import android.util.ArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final ArrayMap a = new ArrayMap();

    public e() {
        com.heytap.log.strategy.f.a = this;
    }

    public final void a(Class cls, Object obj) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        synchronized (this.a) {
            this.a.put(cls, obj);
        }
    }
}
