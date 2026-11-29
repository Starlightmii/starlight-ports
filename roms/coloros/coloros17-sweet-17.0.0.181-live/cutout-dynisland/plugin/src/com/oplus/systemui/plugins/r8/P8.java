package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public final class P8 extends C0602uk {
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(P8.class, "_decision");

    @Volatile
    private volatile int _decision;

    @Override // com.oplus.systemui.plugins.r8.C0602uk, com.oplus.systemui.plugins.r8.C0261id
    public final void k(Object obj) {
        l(obj);
    }

    @Override // com.oplus.systemui.plugins.r8.C0602uk, com.oplus.systemui.plugins.r8.C0261id
    public final void l(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                fr.L(AbstractC0324kl.H(obj), IntrinsicsKt.intercepted(this.e));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
