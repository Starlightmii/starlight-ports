package com.oplus.systemui.plugins.baseservice.keyguard;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c, b {
    public final ArrayList a = new ArrayList();
    public LockNtfMode b = LockNtfMode.b;
    public boolean c;

    public final synchronized void a(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.a.contains(listener)) {
            this.a.add(listener);
        }
    }

    public final synchronized void b(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.remove(listener);
    }
}
