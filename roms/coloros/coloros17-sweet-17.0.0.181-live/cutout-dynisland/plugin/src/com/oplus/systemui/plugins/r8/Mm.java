package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public final class Mm extends B {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(Mm.class, Object.class, "_state");

    @Volatile
    private volatile Object _state;

    @Override // com.oplus.systemui.plugins.r8.B
    public final boolean a(A a2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, AbstractC0423o8.S0);
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.B
    public final Continuation[] b(A a2) {
        a.set(this, null);
        return AbstractC0423o8.a;
    }
}
