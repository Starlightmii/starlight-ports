package com.oplus.systemui.plugins.baseservice;

import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final TreeMap a = new TreeMap();

    public final synchronized void a(c module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.a.put(module.getClass().getName(), module);
    }
}
