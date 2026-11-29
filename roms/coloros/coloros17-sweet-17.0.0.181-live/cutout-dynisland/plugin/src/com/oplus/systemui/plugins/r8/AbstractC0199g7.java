package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0199g7 {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0199g7.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(AbstractC0199g7.class, Object.class, "_prev");

    @Volatile
    private volatile Object _next;

    @Volatile
    private volatile Object _prev;

    public AbstractC0199g7(AbstractC0296jl abstractC0296jl) {
        this._prev = abstractC0296jl;
    }

    public final void a() {
        c.lazySet(this, null);
    }

    public final AbstractC0199g7 b() {
        Object obj = b.get(this);
        if (obj == AbstractC0171f7.a) {
            return null;
        }
        return (AbstractC0199g7) obj;
    }

    public abstract boolean c();

    public final void d() {
        Object obj;
        AbstractC0199g7 abstractC0199g7B;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            AbstractC0199g7 abstractC0199g7 = (AbstractC0199g7) atomicReferenceFieldUpdater.get(this);
            while (abstractC0199g7 != null && abstractC0199g7.c()) {
                abstractC0199g7 = (AbstractC0199g7) atomicReferenceFieldUpdater.get(abstractC0199g7);
            }
            AbstractC0199g7 abstractC0199g7B2 = b();
            Intrinsics.checkNotNull(abstractC0199g7B2);
            while (abstractC0199g7B2.c() && (abstractC0199g7B = abstractC0199g7B2.b()) != null) {
                abstractC0199g7B2 = abstractC0199g7B;
            }
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC0199g7B2);
            } while (!atomicReferenceFieldUpdater.compareAndSet(abstractC0199g7B2, obj, ((AbstractC0199g7) obj) == null ? null : abstractC0199g7));
            if (abstractC0199g7 != null) {
                b.set(abstractC0199g7, abstractC0199g7B2);
            }
            if (!abstractC0199g7B2.c() || abstractC0199g7B2.b() == null) {
                if (abstractC0199g7 == null || !abstractC0199g7.c()) {
                    return;
                }
            }
        }
    }
}
