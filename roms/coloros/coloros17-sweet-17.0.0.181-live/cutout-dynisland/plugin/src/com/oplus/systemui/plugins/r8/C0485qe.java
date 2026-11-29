package com.oplus.systemui.plugins.r8;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0485qe {
    public Lifecycle$State a;
    public InterfaceC0401ne b;

    public final void a(InterfaceC0457pe interfaceC0457pe, Lifecycle$Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lifecycle$State lifecycle$StateA = event.a();
        Lifecycle$State state1 = this.a;
        Intrinsics.checkNotNullParameter(state1, "state1");
        if (lifecycle$StateA.compareTo(state1) < 0) {
            state1 = lifecycle$StateA;
        }
        this.a = state1;
        Intrinsics.checkNotNull(interfaceC0457pe);
        this.b.a(interfaceC0457pe, event);
        this.a = lifecycle$StateA;
    }
}
