package com.oplus.systemui.plugins.r8;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0317ke implements InterfaceC0401ne, InterfaceC0172f8 {
    public final C0512re b;
    public final CoroutineContext c;

    public C0317ke(C0512re lifecycle, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.b = lifecycle;
        this.c = coroutineContext;
        if (lifecycle.d == Lifecycle$State.b) {
            kotlinx.coroutines.a.a(coroutineContext, null);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0401ne
    public final void a(InterfaceC0457pe source, Lifecycle$Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        C0512re c0512re = this.b;
        if (c0512re.d.compareTo(Lifecycle$State.b) <= 0) {
            Intrinsics.checkNotNullParameter(this, "observer");
            c0512re.c("removeObserver");
            c0512re.c.b(this);
            kotlinx.coroutines.a.a(this.c, null);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.c;
    }
}
