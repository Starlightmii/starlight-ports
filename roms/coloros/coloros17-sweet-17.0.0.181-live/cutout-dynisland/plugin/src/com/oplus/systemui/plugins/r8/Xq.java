package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public final class Xq {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(Xq.class, Object.class, "lastScheduledTask");
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(Xq.class, "producerIndex");
    public static final AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(Xq.class, "consumerIndex");
    public static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(Xq.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);

    @Volatile
    private volatile int blockingTasksInBuffer;

    @Volatile
    private volatile int consumerIndex;

    @Volatile
    private volatile Object lastScheduledTask;

    @Volatile
    private volatile int producerIndex;

    public final AbstractRunnableC0410nn a(AbstractRunnableC0410nn abstractRunnableC0410nn) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return abstractRunnableC0410nn;
        }
        if (abstractRunnableC0410nn.c.b == 1) {
            e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, abstractRunnableC0410nn);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final AbstractRunnableC0410nn b() {
        AbstractRunnableC0410nn abstractRunnableC0410nn;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (abstractRunnableC0410nn = (AbstractRunnableC0410nn) this.a.getAndSet(i2, null)) != null) {
                if (abstractRunnableC0410nn.c.b == 1) {
                    e.decrementAndGet(this);
                }
                return abstractRunnableC0410nn;
            }
        }
    }

    public final AbstractRunnableC0410nn c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        AbstractRunnableC0410nn abstractRunnableC0410nn = (AbstractRunnableC0410nn) atomicReferenceArray.get(i2);
        if (abstractRunnableC0410nn != null) {
            if ((abstractRunnableC0410nn.c.b == 1) == z && atomicReferenceArray.compareAndSet(i2, abstractRunnableC0410nn, null)) {
                if (z) {
                    e.decrementAndGet(this);
                }
                return abstractRunnableC0410nn;
            }
        }
        return null;
    }
}
