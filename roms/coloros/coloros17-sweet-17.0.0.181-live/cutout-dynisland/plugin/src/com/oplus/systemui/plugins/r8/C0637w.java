package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0637w extends AbstractC0324kl {
    public final AtomicReferenceFieldUpdater A;
    public final AtomicReferenceFieldUpdater w;
    public final AtomicReferenceFieldUpdater x;
    public final AtomicReferenceFieldUpdater y;
    public final AtomicReferenceFieldUpdater z;

    public C0637w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.w = atomicReferenceFieldUpdater;
        this.x = atomicReferenceFieldUpdater2;
        this.y = atomicReferenceFieldUpdater3;
        this.z = atomicReferenceFieldUpdater4;
        this.A = atomicReferenceFieldUpdater5;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void E(C0693y c0693y, C0693y c0693y2) {
        this.x.lazySet(c0693y, c0693y2);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void F(C0693y c0693y, Thread thread) {
        this.w.lazySet(c0693y, thread);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean i(AbstractFutureC0721z abstractFutureC0721z, C0609v c0609v) {
        return this.z.compareAndSet(abstractFutureC0721z, c0609v, C0609v.b);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean j(AbstractFutureC0721z abstractFutureC0721z, Object obj, Object obj2) {
        return this.A.compareAndSet(abstractFutureC0721z, obj, obj2);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean k(AbstractFutureC0721z abstractFutureC0721z, C0693y c0693y, C0693y c0693y2) {
        return this.y.compareAndSet(abstractFutureC0721z, c0693y, c0693y2);
    }
}
