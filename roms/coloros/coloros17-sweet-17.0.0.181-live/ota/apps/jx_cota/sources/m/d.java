package m;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7083c;
    public final AtomicReferenceFieldUpdater d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7084e;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f7081a = atomicReferenceFieldUpdater;
        this.f7082b = atomicReferenceFieldUpdater2;
        this.f7083c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.f7084e = atomicReferenceFieldUpdater5;
    }

    @Override // x1.b0
    public final boolean k(g gVar, c cVar) {
        return this.d.compareAndSet(gVar, cVar, c.f7079b);
    }

    @Override // x1.b0
    public final boolean l(g gVar, Object obj, Object obj2) {
        return this.f7084e.compareAndSet(gVar, obj, obj2);
    }

    @Override // x1.b0
    public final boolean m(g gVar, f fVar, f fVar2) {
        return this.f7083c.compareAndSet(gVar, fVar, fVar2);
    }

    @Override // x1.b0
    public final void x(f fVar, f fVar2) {
        this.f7082b.lazySet(fVar, fVar2);
    }

    @Override // x1.b0
    public final void y(f fVar, Thread thread) {
        this.f7081a.lazySet(fVar, thread);
    }
}
