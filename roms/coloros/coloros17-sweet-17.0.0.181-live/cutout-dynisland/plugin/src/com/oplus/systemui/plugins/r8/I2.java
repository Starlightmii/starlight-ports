package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public abstract class I2 extends AbstractC0655wh {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(I2.class, Object.class, "_consensus");

    @Volatile
    private volatile Object _consensus = AbstractC0324kl.c;

    @Override // com.oplus.systemui.plugins.r8.AbstractC0655wh
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object objC = atomicReferenceFieldUpdater.get(this);
        C0248i0 c0248i0 = AbstractC0324kl.c;
        if (objC == c0248i0) {
            objC = c(obj);
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != c0248i0) {
                objC = obj2;
            } else if (!atomicReferenceFieldUpdater.compareAndSet(this, c0248i0, objC)) {
                objC = atomicReferenceFieldUpdater.get(this);
            }
        }
        b(obj, objC);
        return objC;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract C0248i0 c(Object obj);
}
