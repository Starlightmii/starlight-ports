package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0450p7 implements InterfaceC0464pl {
    public final AtomicReference a;

    public C0450p7(E2 sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.a = new AtomicReference(sequence);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0464pl
    public final Iterator iterator() {
        InterfaceC0464pl interfaceC0464pl = (InterfaceC0464pl) this.a.getAndSet(null);
        if (interfaceC0464pl != null) {
            return interfaceC0464pl.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
