package com.oplus.drs.track.init;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentLinkedDeque f7829a = new ConcurrentLinkedDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f7830b = new AtomicInteger(0);
    public static final AtomicLong c = new AtomicLong(0);

    public static void a(long j2, sf.b consumer) {
        kotlin.jvm.internal.j.g(consumer, "consumer");
        int i9 = 0;
        int i10 = 0;
        while (i9 < 2) {
            ArrayList<h> arrayList = new ArrayList();
            Iterator it = f7829a.iterator();
            kotlin.jvm.internal.j.f(it, "queue.iterator()");
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar.f7832b == j2) {
                    it.remove();
                    f7830b.decrementAndGet();
                    arrayList.add(hVar);
                }
            }
            if (arrayList.isEmpty()) {
                break;
            }
            for (h hVar2 : arrayList) {
                try {
                    consumer.invoke(hVar2);
                    i10++;
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("PendingTrackBuffer", "consumer failed for event %s/%s", th, hVar2.c, hVar2.d);
                }
            }
            i9++;
        }
        if (i10 > 0) {
            com.oplus.drs.rom.sdk.comm.log.c.e("PendingTrackBuffer", "drainAllForApp(%s) consumed %s events in %s round(s), totalDropped=%s", Long.valueOf(j2), Integer.valueOf(i10), Integer.valueOf(i9), Long.valueOf(c.get()));
        }
    }

    public static void b(h hVar) {
        AtomicInteger atomicInteger = f7830b;
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        ConcurrentLinkedDeque concurrentLinkedDeque = f7829a;
        if (iIncrementAndGet > 10000) {
            h hVar2 = (h) concurrentLinkedDeque.pollFirst();
            if (hVar2 != null) {
                long jIncrementAndGet = c.incrementAndGet();
                atomicInteger.decrementAndGet();
                if (jIncrementAndGet % ((long) 100) == 0) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("PendingTrackBuffer", "buffer overflow, dropped oldest event, totalDropped=%s, dropped=%s/%s", null, Long.valueOf(jIncrementAndGet), hVar2.c, hVar2.d);
                }
            } else {
                atomicInteger.decrementAndGet();
            }
        }
        concurrentLinkedDeque.offerLast(hVar);
    }
}
