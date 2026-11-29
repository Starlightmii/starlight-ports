package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6816b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6817c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6818e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f6819a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public final h a(h hVar) {
        if (hVar.f6806b.f6807a == 1) {
            f6818e.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return hVar;
        }
        int i7 = this.producerIndex & 127;
        while (this.f6819a.get(i7) != null) {
            Thread.yield();
        }
        this.f6819a.lazySet(i7, hVar);
        f6817c.incrementAndGet(this);
        return null;
    }

    public final int b() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final h c() {
        h hVar;
        while (true) {
            int i7 = this.consumerIndex;
            if (i7 - this.producerIndex == 0) {
                return null;
            }
            int i10 = i7 & 127;
            if (d.compareAndSet(this, i7, i7 + 1) && (hVar = (h) this.f6819a.getAndSet(i10, null)) != null) {
                if (hVar.f6806b.f6807a == 1) {
                    f6818e.decrementAndGet(this);
                }
                return hVar;
            }
        }
    }

    public final long d(m mVar) {
        int i7 = mVar.producerIndex;
        AtomicReferenceArray atomicReferenceArray = mVar.f6819a;
        for (int i10 = mVar.consumerIndex; i10 != i7; i10++) {
            int i11 = i10 & 127;
            if (mVar.blockingTasksInBuffer == 0) {
                break;
            }
            h hVar = (h) atomicReferenceArray.get(i11);
            if (hVar != null && hVar.f6806b.f6807a == 1 && atomicReferenceArray.compareAndSet(i11, hVar, null)) {
                f6818e.decrementAndGet(mVar);
                h hVar2 = (h) f6816b.getAndSet(this, hVar);
                if (hVar2 == null) {
                    return -1L;
                }
                a(hVar2);
                return -1L;
            }
        }
        return e(mVar, true);
    }

    public final long e(m mVar, boolean z10) {
        h hVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            hVar = (h) mVar.lastScheduledTask;
            if (hVar == null) {
                return -2L;
            }
            if (z10 && hVar.f6806b.f6807a != 1) {
                return -2L;
            }
            k.f6812e.getClass();
            long jNanoTime = System.nanoTime() - hVar.f6805a;
            long j = k.f6809a;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
            atomicReferenceFieldUpdater = f6816b;
        } while (!atomicReferenceFieldUpdater.compareAndSet(mVar, hVar, null));
        h hVar2 = (h) atomicReferenceFieldUpdater.getAndSet(this, hVar);
        if (hVar2 == null) {
            return -1L;
        }
        a(hVar2);
        return -1L;
    }
}
