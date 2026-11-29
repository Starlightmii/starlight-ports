package com.google.common.cache;

import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class LocalCache$Segment<K, V> extends ReentrantLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6043a = 0;
    final Queue<r0> accessQueue;
    volatile int count;
    final ReferenceQueue<K> keyReferenceQueue;
    final m0 map;
    final long maxSegmentWeight;
    int modCount;
    final AtomicInteger readCount = new AtomicInteger();
    final Queue<r0> recencyQueue;
    final b statsCounter;
    volatile AtomicReferenceArray<r0> table;
    int threshold;
    long totalWeight;
    final ReferenceQueue<V> valueReferenceQueue;
    final Queue<r0> writeQueue;

    public LocalCache$Segment(m0 m0Var, int i9, long j2, b bVar) {
        this.map = m0Var;
        this.maxSegmentWeight = j2;
        bVar.getClass();
        this.statsCounter = bVar;
        initTable(newEntryArray(i9));
        LocalCache$Strength localCache$Strength = m0Var.f6098g;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        this.keyReferenceQueue = localCache$Strength != localCache$Strength2 ? new ReferenceQueue<>() : null;
        this.valueReferenceQueue = m0Var.f6099h != localCache$Strength2 ? new ReferenceQueue<>() : null;
        this.recencyQueue = (m0Var.b() || m0Var.a()) ? new ConcurrentLinkedQueue<>() : m0.D;
        this.writeQueue = m0Var.c() ? new r(1) : m0.D;
        this.accessQueue = (m0Var.b() || m0Var.a()) ? new r(0) : m0.D;
    }

    public void cleanUp() {
        runLockedCleanup(this.map.f6106u.a());
        runUnlockedCleanup();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void clear() {
        if (this.count != 0) {
            lock();
            try {
                preWriteCleanup(this.map.f6106u.a());
                AtomicReferenceArray<r0> atomicReferenceArray = this.table;
                for (int i9 = 0; i9 < atomicReferenceArray.length(); i9++) {
                    for (r0 next = atomicReferenceArray.get(i9); next != null; next = next.getNext()) {
                        if (next.getValueReference().a()) {
                            Object key = next.getKey();
                            Object obj = next.getValueReference().get();
                            enqueueNotification(key, next.getHash(), obj, next.getValueReference().g(), (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                        }
                    }
                }
                for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                    atomicReferenceArray.set(i10, null);
                }
                clearReferenceQueues();
                this.writeQueue.clear();
                this.accessQueue.clear();
                this.readCount.set(0);
                this.modCount++;
                this.count = 0;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }
    }

    public void clearKeyReferenceQueue() {
        while (this.keyReferenceQueue.poll() != null) {
        }
    }

    public void clearReferenceQueues() {
        LocalCache$Strength localCache$Strength = this.map.f6098g;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            clearKeyReferenceQueue();
        }
        if (this.map.f6099h != localCache$Strength2) {
            clearValueReferenceQueue();
        }
    }

    public void clearValueReferenceQueue() {
        while (this.valueReferenceQueue.poll() != null) {
        }
    }

    public boolean containsKey(Object obj, int i9) {
        try {
            if (this.count == 0) {
                return false;
            }
            r0 liveEntry = getLiveEntry(obj, i9, this.map.f6106u.a());
            if (liveEntry == null) {
                return false;
            }
            return liveEntry.getValueReference().get() != null;
        } finally {
            postReadCleanup();
        }
    }

    public boolean containsValue(Object obj) {
        try {
            if (this.count != 0) {
                long jA = this.map.f6106u.a();
                AtomicReferenceArray<r0> atomicReferenceArray = this.table;
                int length = atomicReferenceArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    for (r0 next = atomicReferenceArray.get(i9); next != null; next = next.getNext()) {
                        V liveValue = getLiveValue(next, jA);
                        if (liveValue != null && this.map.f6097f.equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            postReadCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r0 copyEntry(r0 r0Var, r0 r0Var2) {
        Object key = r0Var.getKey();
        if (key == null) {
            return null;
        }
        c0 valueReference = r0Var.getValueReference();
        Object obj = valueReference.get();
        if (obj == null && valueReference.a()) {
            return null;
        }
        r0 r0VarCopyEntry = this.map.f6107v.copyEntry(this, r0Var, r0Var2, key);
        r0VarCopyEntry.setValueReference(valueReference.e(this.valueReferenceQueue, obj, r0VarCopyEntry));
        return r0VarCopyEntry;
    }

    public void drainKeyReferenceQueue() {
        int i9 = 0;
        do {
            Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            r0 r0Var = (r0) referencePoll;
            m0 m0Var = this.map;
            m0Var.getClass();
            int hash = r0Var.getHash();
            m0Var.g(hash).reclaimKey(r0Var, hash);
            i9++;
        } while (i9 != 16);
    }

    public void drainRecencyQueue() {
        while (true) {
            r0 r0VarPoll = this.recencyQueue.poll();
            if (r0VarPoll == null) {
                return;
            }
            if (this.accessQueue.contains(r0VarPoll)) {
                this.accessQueue.add(r0VarPoll);
            }
        }
    }

    public void drainReferenceQueues() {
        LocalCache$Strength localCache$Strength = this.map.f6098g;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            drainKeyReferenceQueue();
        }
        if (this.map.f6099h != localCache$Strength2) {
            drainValueReferenceQueue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drainValueReferenceQueue() {
        int i9 = 0;
        do {
            Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
            if (referencePoll == null) {
                return;
            }
            c0 c0Var = (c0) referencePoll;
            m0 m0Var = this.map;
            m0Var.getClass();
            r0 r0VarB = c0Var.b();
            int hash = r0VarB.getHash();
            m0Var.g(hash).reclaimValue(r0VarB.getKey(), hash, c0Var);
            i9++;
        } while (i9 != 16);
    }

    public void enqueueNotification(K k3, int i9, V v5, int i10, RemovalCause removalCause) {
        this.totalWeight -= (long) i10;
        if (removalCause.wasEvicted()) {
            this.statsCounter.c();
        }
        if (this.map.f6104s != m0.D) {
            this.map.f6104s.offer(RemovalNotification.create(k3, v5, removalCause));
        }
    }

    public void evictEntries(r0 r0Var) {
        if (this.map.a()) {
            drainRecencyQueue();
            if (r0Var.getValueReference().g() > this.maxSegmentWeight && !removeEntry(r0Var, r0Var.getHash(), RemovalCause.SIZE)) {
                throw new AssertionError();
            }
            while (this.totalWeight > this.maxSegmentWeight) {
                r0 nextEvictable = getNextEvictable();
                if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
            }
        }
    }

    public void expand() {
        AtomicReferenceArray<r0> atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i9 = this.count;
        AtomicReferenceArray<r0> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
        this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
        int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
        for (int i10 = 0; i10 < length; i10++) {
            r0 next = atomicReferenceArray.get(i10);
            if (next != null) {
                r0 next2 = next.getNext();
                int hash = next.getHash() & length2;
                if (next2 == null) {
                    atomicReferenceArrayNewEntryArray.set(hash, next);
                } else {
                    r0 r0Var = next;
                    while (next2 != null) {
                        int hash2 = next2.getHash() & length2;
                        if (hash2 != hash) {
                            r0Var = next2;
                            hash = hash2;
                        }
                        next2 = next2.getNext();
                    }
                    atomicReferenceArrayNewEntryArray.set(hash, r0Var);
                    while (next != r0Var) {
                        int hash3 = next.getHash() & length2;
                        r0 r0VarCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                        if (r0VarCopyEntry != null) {
                            atomicReferenceArrayNewEntryArray.set(hash3, r0VarCopyEntry);
                        } else {
                            removeCollectedEntry(next);
                            i9--;
                        }
                        next = next.getNext();
                    }
                }
            }
        }
        this.table = atomicReferenceArrayNewEntryArray;
        this.count = i9;
    }

    public void expireEntries(long j2) {
        r0 r0VarPeek;
        r0 r0VarPeek2;
        drainRecencyQueue();
        do {
            r0VarPeek = this.writeQueue.peek();
            if (r0VarPeek == null || !this.map.e(r0VarPeek, j2)) {
                do {
                    r0VarPeek2 = this.accessQueue.peek();
                    if (r0VarPeek2 == null || !this.map.e(r0VarPeek2, j2)) {
                        return;
                    }
                } while (removeEntry(r0VarPeek2, r0VarPeek2.getHash(), RemovalCause.EXPIRED));
                throw new AssertionError();
            }
        } while (removeEntry(r0VarPeek, r0VarPeek.getHash(), RemovalCause.EXPIRED));
        throw new AssertionError();
    }

    public V get(K k3, int i9, i iVar) throws ExecutionException {
        r0 entry;
        k3.getClass();
        iVar.getClass();
        try {
            try {
                if (this.count != 0 && (entry = getEntry(k3, i9)) != null) {
                    long jA = this.map.f6106u.a();
                    V liveValue = getLiveValue(entry, jA);
                    if (liveValue != null) {
                        recordRead(entry, jA);
                        this.statsCounter.d(1);
                        V vScheduleRefresh = scheduleRefresh(entry, k3, i9, liveValue, jA, iVar);
                        postReadCleanup();
                        return vScheduleRefresh;
                    }
                    c0 valueReference = entry.getValueReference();
                    if (valueReference.c()) {
                        V vWaitForLoadingValue = waitForLoadingValue(entry, k3, valueReference);
                        postReadCleanup();
                        return vWaitForLoadingValue;
                    }
                }
                V vLockedGetOrLoad = lockedGetOrLoad(k3, i9, iVar);
                postReadCleanup();
                return vLockedGetOrLoad;
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                if (cause instanceof Error) {
                    throw new ExecutionError((Error) cause);
                }
                if (cause instanceof RuntimeException) {
                    throw new UncheckedExecutionException(cause);
                }
                throw e3;
            }
        } catch (Throwable th) {
            postReadCleanup();
            throw th;
        }
    }

    public V getAndRecordStats(K k3, int i9, u uVar, com.google.common.util.concurrent.d0 d0Var) throws Throwable {
        V v5;
        try {
            v5 = (V) com.google.common.util.concurrent.w.c(d0Var);
            try {
                if (v5 != null) {
                    this.statsCounter.e(uVar.c.a(TimeUnit.NANOSECONDS));
                    storeLoadedValue(k3, i9, uVar, v5);
                    return v5;
                }
                throw new CacheLoader$InvalidCacheLoadException("CacheLoader returned null for key " + k3 + ".");
            } catch (Throwable th) {
                th = th;
                if (v5 == null) {
                    this.statsCounter.b(uVar.c.a(TimeUnit.NANOSECONDS));
                    removeLoadingValue(k3, i9, uVar);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            v5 = null;
        }
    }

    public r0 getEntry(Object obj, int i9) {
        for (r0 first = getFirst(i9); first != null; first = first.getNext()) {
            if (first.getHash() == i9) {
                Object key = first.getKey();
                if (key == null) {
                    tryDrainReferenceQueues();
                } else if (this.map.f6096e.equivalent(obj, key)) {
                    return first;
                }
            }
        }
        return null;
    }

    public r0 getFirst(int i9) {
        AtomicReferenceArray<r0> atomicReferenceArray = this.table;
        return atomicReferenceArray.get(i9 & (atomicReferenceArray.length() - 1));
    }

    public r0 getLiveEntry(Object obj, int i9, long j2) {
        r0 entry = getEntry(obj, i9);
        if (entry == null) {
            return null;
        }
        if (!this.map.e(entry, j2)) {
            return entry;
        }
        tryExpireEntries(j2);
        return null;
    }

    public V getLiveValue(r0 r0Var, long j2) {
        if (r0Var.getKey() == null) {
            tryDrainReferenceQueues();
            return null;
        }
        V v5 = (V) r0Var.getValueReference().get();
        if (v5 == null) {
            tryDrainReferenceQueues();
            return null;
        }
        if (!this.map.e(r0Var, j2)) {
            return v5;
        }
        tryExpireEntries(j2);
        return null;
    }

    public r0 getNextEvictable() {
        for (r0 r0Var : this.accessQueue) {
            if (r0Var.getValueReference().g() > 0) {
                return r0Var;
            }
        }
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray<r0> atomicReferenceArray) {
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.threshold = length;
        if (this.map.f6101j == CacheBuilder$OneWeigher.INSTANCE && length == this.maxSegmentWeight) {
            this.threshold = length + 1;
        }
        this.table = atomicReferenceArray;
    }

    public u insertLoadingValueReference(K k3, int i9, boolean z10) {
        lock();
        try {
            long jA = this.map.f6106u.a();
            preWriteCleanup(jA);
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i9;
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(k3, key)) {
                    c0 valueReference = next.getValueReference();
                    if (!valueReference.c()) {
                        if (z10) {
                            long writeTime = jA - next.getWriteTime();
                            this.map.getClass();
                            if (writeTime < 0) {
                            }
                        }
                        this.modCount++;
                        u uVar = new u(valueReference);
                        next.setValueReference(uVar);
                        return uVar;
                    }
                    return null;
                }
            }
            this.modCount++;
            u uVar2 = new u();
            r0 r0VarNewEntry = newEntry(k3, i9, r0Var);
            r0VarNewEntry.setValueReference(uVar2);
            atomicReferenceArray.set(length, r0VarNewEntry);
            return uVar2;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public com.google.common.util.concurrent.d0 loadAsync(final K k3, final int i9, final u uVar, i iVar) {
        final com.google.common.util.concurrent.d0 d0VarH = uVar.h(k3, iVar);
        d0VarH.addListener(new Runnable() { // from class: com.google.common.cache.w
            @Override // java.lang.Runnable
            public final void run() {
                Object obj = k3;
                int i10 = i9;
                u uVar2 = uVar;
                com.google.common.util.concurrent.d0 d0Var = d0VarH;
                int i11 = LocalCache$Segment.f6043a;
                LocalCache$Segment localCache$Segment = this.f6140a;
                localCache$Segment.getClass();
                try {
                    localCache$Segment.getAndRecordStats(obj, i10, uVar2, d0Var);
                } catch (Throwable th) {
                    m0.B.log(Level.WARNING, "Exception thrown during refresh", th);
                    uVar2.f6127b.setException(th);
                }
            }
        }, com.google.common.util.concurrent.w.b());
        return d0VarH;
    }

    public V loadSync(K k3, int i9, u uVar, i iVar) throws ExecutionException {
        return getAndRecordStats(k3, i9, uVar, uVar.h(k3, iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V lockedGetOrLoad(K k3, int i9, i iVar) throws ExecutionException {
        u uVar;
        boolean z10;
        c0 c0Var;
        V v5;
        lock();
        try {
            long jA = this.map.f6106u.a();
            preWriteCleanup(jA);
            int i10 = this.count - 1;
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = i9 & (atomicReferenceArray.length() - 1);
            r0 r0Var = atomicReferenceArray.get(length);
            r0 r0VarNewEntry = r0Var;
            while (true) {
                uVar = null;
                if (r0VarNewEntry == null) {
                    z10 = true;
                    c0Var = null;
                    break;
                }
                Object key = r0VarNewEntry.getKey();
                if (r0VarNewEntry.getHash() == i9 && key != null && this.map.f6096e.equivalent(k3, key)) {
                    c0 valueReference = r0VarNewEntry.getValueReference();
                    if (valueReference.c()) {
                        z10 = false;
                    } else {
                        V v7 = (V) valueReference.get();
                        if (v7 == null) {
                            enqueueNotification(key, i9, v7, valueReference.g(), RemovalCause.COLLECTED);
                        } else {
                            if (!this.map.e(r0VarNewEntry, jA)) {
                                recordLockedRead(r0VarNewEntry, jA);
                                this.statsCounter.d(1);
                                unlock();
                                postWriteCleanup();
                                return v7;
                            }
                            enqueueNotification(key, i9, v7, valueReference.g(), RemovalCause.EXPIRED);
                        }
                        this.writeQueue.remove(r0VarNewEntry);
                        this.accessQueue.remove(r0VarNewEntry);
                        this.count = i10;
                        z10 = true;
                    }
                    c0Var = valueReference;
                    break;
                }
                r0VarNewEntry = r0VarNewEntry.getNext();
            }
            if (z10) {
                uVar = new u();
                if (r0VarNewEntry == null) {
                    r0VarNewEntry = newEntry(k3, i9, r0Var);
                    r0VarNewEntry.setValueReference(uVar);
                    atomicReferenceArray.set(length, r0VarNewEntry);
                } else {
                    r0VarNewEntry.setValueReference(uVar);
                }
            }
            unlock();
            postWriteCleanup();
            if (!z10) {
                return (V) waitForLoadingValue(r0VarNewEntry, k3, c0Var);
            }
            try {
                synchronized (r0VarNewEntry) {
                    v5 = (V) loadSync(k3, i9, uVar, iVar);
                }
                this.statsCounter.a(1);
                return v5;
            } catch (Throwable th) {
                this.statsCounter.a(1);
                throw th;
            }
        } catch (Throwable th2) {
            unlock();
            postWriteCleanup();
            throw th2;
        }
    }

    public r0 newEntry(K k3, int i9, r0 r0Var) {
        LocalCache$EntryFactory localCache$EntryFactory = this.map.f6107v;
        k3.getClass();
        return localCache$EntryFactory.newEntry(this, k3, i9, r0Var);
    }

    public AtomicReferenceArray<r0> newEntryArray(int i9) {
        return new AtomicReferenceArray<>(i9);
    }

    public void postReadCleanup() {
        if ((this.readCount.incrementAndGet() & 63) == 0) {
            cleanUp();
        }
    }

    public void postWriteCleanup() {
        runUnlockedCleanup();
    }

    public void preWriteCleanup(long j2) {
        runLockedCleanup(j2);
    }

    public V put(K k3, int i9, V v5, boolean z10) {
        int i10;
        lock();
        try {
            long jA = this.map.f6106u.a();
            preWriteCleanup(jA);
            if (this.count + 1 > this.threshold) {
                expand();
            }
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = i9 & (atomicReferenceArray.length() - 1);
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(k3, key)) {
                    c0 valueReference = next.getValueReference();
                    V v7 = (V) valueReference.get();
                    if (v7 != null) {
                        if (z10) {
                            recordLockedRead(next, jA);
                        } else {
                            this.modCount++;
                            enqueueNotification(k3, i9, v7, valueReference.g(), RemovalCause.REPLACED);
                            setValue(next, k3, v5, jA);
                            evictEntries(next);
                        }
                        return v7;
                    }
                    this.modCount++;
                    if (valueReference.a()) {
                        enqueueNotification(k3, i9, v7, valueReference.g(), RemovalCause.COLLECTED);
                        setValue(next, k3, v5, jA);
                        i10 = this.count;
                    } else {
                        setValue(next, k3, v5, jA);
                        i10 = this.count + 1;
                    }
                    this.count = i10;
                    evictEntries(next);
                    return null;
                }
            }
            this.modCount++;
            r0 r0VarNewEntry = newEntry(k3, i9, r0Var);
            setValue(r0VarNewEntry, k3, v5, jA);
            atomicReferenceArray.set(length, r0VarNewEntry);
            this.count++;
            evictEntries(r0VarNewEntry);
            return null;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean reclaimKey(r0 r0Var, int i9) {
        lock();
        try {
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i9;
            r0 r0Var2 = atomicReferenceArray.get(length);
            for (r0 next = r0Var2; next != null; next = next.getNext()) {
                if (next == r0Var) {
                    this.modCount++;
                    r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var2, next, next.getKey(), i9, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                    this.count = i10;
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean reclaimValue(K k3, int i9, c0 c0Var) {
        lock();
        try {
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i9;
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(k3, key)) {
                    if (next.getValueReference() != c0Var) {
                        return false;
                    }
                    this.modCount++;
                    r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var, next, key, i9, c0Var.get(), c0Var, RemovalCause.COLLECTED);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                    this.count = i10;
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
            if (!isHeldByCurrentThread()) {
                postWriteCleanup();
            }
        }
    }

    public void recordLockedRead(r0 r0Var, long j2) {
        if (this.map.b()) {
            r0Var.setAccessTime(j2);
        }
        this.accessQueue.add(r0Var);
    }

    public void recordRead(r0 r0Var, long j2) {
        if (this.map.b()) {
            r0Var.setAccessTime(j2);
        }
        this.recencyQueue.add(r0Var);
    }

    public void recordWrite(r0 r0Var, int i9, long j2) {
        drainRecencyQueue();
        this.totalWeight += (long) i9;
        if (this.map.b()) {
            r0Var.setAccessTime(j2);
        }
        if (this.map.c()) {
            r0Var.setWriteTime(j2);
        }
        this.accessQueue.add(r0Var);
        this.writeQueue.add(r0Var);
    }

    public V refresh(K k3, int i9, i iVar, boolean z10) {
        u uVarInsertLoadingValueReference = insertLoadingValueReference(k3, i9, z10);
        if (uVarInsertLoadingValueReference == null) {
            return null;
        }
        com.google.common.util.concurrent.d0 d0VarLoadAsync = loadAsync(k3, i9, uVarInsertLoadingValueReference, iVar);
        if (d0VarLoadAsync.isDone()) {
            try {
                return (V) com.google.common.util.concurrent.w.c(d0VarLoadAsync);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V remove(Object obj, int i9) {
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.f6106u.a());
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i9;
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(obj, key)) {
                    c0 valueReference = next.getValueReference();
                    V v5 = (V) valueReference.get();
                    if (v5 == null) {
                        if (!valueReference.a()) {
                            break;
                        }
                        removalCause = RemovalCause.COLLECTED;
                    } else {
                        removalCause = RemovalCause.EXPLICIT;
                    }
                    RemovalCause removalCause2 = removalCause;
                    this.modCount++;
                    r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var, next, key, i9, v5, valueReference, removalCause2);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                    this.count = i10;
                    return v5;
                }
            }
            return null;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeCollectedEntry(r0 r0Var) {
        enqueueNotification(r0Var.getKey(), r0Var.getHash(), r0Var.getValueReference().get(), r0Var.getValueReference().g(), RemovalCause.COLLECTED);
        this.writeQueue.remove(r0Var);
        this.accessQueue.remove(r0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean removeEntry(r0 r0Var, int i9, RemovalCause removalCause) {
        AtomicReferenceArray<r0> atomicReferenceArray = this.table;
        int length = (atomicReferenceArray.length() - 1) & i9;
        r0 r0Var2 = atomicReferenceArray.get(length);
        for (r0 next = r0Var2; next != null; next = next.getNext()) {
            if (next == r0Var) {
                this.modCount++;
                r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var2, next, next.getKey(), i9, next.getValueReference().get(), next.getValueReference(), removalCause);
                int i10 = this.count - 1;
                atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                this.count = i10;
                return true;
            }
        }
        return false;
    }

    public r0 removeEntryFromChain(r0 r0Var, r0 r0Var2) {
        int i9 = this.count;
        r0 next = r0Var2.getNext();
        while (r0Var != r0Var2) {
            r0 r0VarCopyEntry = copyEntry(r0Var, next);
            if (r0VarCopyEntry != null) {
                next = r0VarCopyEntry;
            } else {
                removeCollectedEntry(r0Var);
                i9--;
            }
            r0Var = r0Var.getNext();
        }
        this.count = i9;
        return next;
    }

    public boolean removeLoadingValue(K k3, int i9, u uVar) {
        lock();
        try {
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i9;
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(k3, key)) {
                    if (next.getValueReference() != uVar) {
                        break;
                    }
                    if (uVar.f6126a.a()) {
                        next.setValueReference(uVar.f6126a);
                    } else {
                        atomicReferenceArray.set(length, removeEntryFromChain(r0Var, next));
                    }
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public r0 removeValueFromChain(r0 r0Var, r0 r0Var2, K k3, int i9, V v5, c0 c0Var, RemovalCause removalCause) {
        enqueueNotification(k3, i9, v5, c0Var.g(), removalCause);
        this.writeQueue.remove(r0Var2);
        this.accessQueue.remove(r0Var2);
        if (!c0Var.c()) {
            return removeEntryFromChain(r0Var, r0Var2);
        }
        c0Var.f(null);
        return r0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean replace(K k3, int i9, V v5, V v7) {
        lock();
        try {
            long jA = this.map.f6106u.a();
            preWriteCleanup(jA);
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = i9 & (atomicReferenceArray.length() - 1);
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null) {
                    if (this.map.f6096e.equivalent(k3, key)) {
                        c0 valueReference = next.getValueReference();
                        Object obj = valueReference.get();
                        if (obj != null) {
                            if (!this.map.f6097f.equivalent(v5, obj)) {
                                recordLockedRead(next, jA);
                                break;
                            }
                            this.modCount++;
                            enqueueNotification(k3, i9, obj, valueReference.g(), RemovalCause.REPLACED);
                            setValue(next, k3, v7, jA);
                            evictEntries(next);
                            return true;
                        }
                        if (!valueReference.a()) {
                            break;
                        }
                        this.modCount++;
                        r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var, next, key, i9, obj, valueReference, RemovalCause.COLLECTED);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                        this.count = i10;
                        break;
                    }
                }
            }
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public void runLockedCleanup(long j2) {
        if (tryLock()) {
            try {
                drainReferenceQueues();
                expireEntries(j2);
                this.readCount.set(0);
            } finally {
                unlock();
            }
        }
    }

    public void runUnlockedCleanup() {
        if (isHeldByCurrentThread()) {
            return;
        }
        m0 m0Var = this.map;
        while (true) {
            RemovalNotification removalNotification = (RemovalNotification) m0Var.f6104s.poll();
            if (removalNotification == null) {
                return;
            }
            try {
                m0Var.f6105t.onRemoval(removalNotification);
            } catch (Throwable th) {
                m0.B.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    public V scheduleRefresh(r0 r0Var, K k3, int i9, V v5, long j2, i iVar) {
        this.map.getClass();
        return v5;
    }

    public void setValue(r0 r0Var, K k3, V v5, long j2) {
        c0 valueReference = r0Var.getValueReference();
        int iWeigh = this.map.f6101j.weigh(k3, v5);
        com.google.common.base.y.p("Weights must be non-negative", iWeigh >= 0);
        r0Var.setValueReference(this.map.f6099h.referenceValue(this, r0Var, v5, iWeigh));
        recordWrite(r0Var, iWeigh, j2);
        valueReference.f(v5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean storeLoadedValue(K k3, int i9, u uVar, V v5) {
        lock();
        try {
            long jA = this.map.f6106u.a();
            preWriteCleanup(jA);
            int i10 = this.count + 1;
            if (i10 > this.threshold) {
                expand();
                i10 = this.count + 1;
            }
            int i11 = i10;
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = i9 & (atomicReferenceArray.length() - 1);
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(k3, key)) {
                    c0 valueReference = next.getValueReference();
                    Object obj = valueReference.get();
                    if (uVar != valueReference && (obj != null || valueReference == m0.C)) {
                        enqueueNotification(k3, i9, v5, 0, RemovalCause.REPLACED);
                        return false;
                    }
                    this.modCount++;
                    if (uVar.f6126a.a()) {
                        enqueueNotification(k3, i9, obj, uVar.f6126a.g(), obj == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                        i11--;
                    }
                    setValue(next, k3, v5, jA);
                    this.count = i11;
                    evictEntries(next);
                    return true;
                }
            }
            this.modCount++;
            r0 r0VarNewEntry = newEntry(k3, i9, r0Var);
            setValue(r0VarNewEntry, k3, v5, jA);
            atomicReferenceArray.set(length, r0VarNewEntry);
            this.count = i11;
            evictEntries(r0VarNewEntry);
            return true;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public void tryDrainReferenceQueues() {
        if (tryLock()) {
            try {
                drainReferenceQueues();
            } finally {
                unlock();
            }
        }
    }

    public void tryExpireEntries(long j2) {
        if (tryLock()) {
            try {
                expireEntries(j2);
            } finally {
                unlock();
            }
        }
    }

    public V waitForLoadingValue(r0 r0Var, K k3, c0 c0Var) throws ExecutionException {
        if (!c0Var.c()) {
            throw new AssertionError();
        }
        com.google.common.base.y.s(!Thread.holdsLock(r0Var), "Recursive load of: %s", k3);
        try {
            V v5 = (V) c0Var.d();
            if (v5 != null) {
                recordRead(r0Var, this.map.f6106u.a());
                this.statsCounter.a(1);
                return v5;
            }
            throw new CacheLoader$InvalidCacheLoadException("CacheLoader returned null for key " + k3 + ".");
        } catch (Throwable th) {
            this.statsCounter.a(1);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V get(Object obj, int i9) {
        try {
            if (this.count != 0) {
                long jA = this.map.f6106u.a();
                r0 liveEntry = getLiveEntry(obj, i9, jA);
                if (liveEntry == null) {
                    return null;
                }
                Object obj2 = liveEntry.getValueReference().get();
                if (obj2 != null) {
                    recordRead(liveEntry, jA);
                    return (V) scheduleRefresh(liveEntry, liveEntry.getKey(), i9, obj2, jA, this.map.x);
                }
                tryDrainReferenceQueues();
            }
            return null;
        } finally {
            postReadCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean remove(Object obj, int i9, Object obj2) {
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.f6106u.a());
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i9;
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null && this.map.f6096e.equivalent(obj, key)) {
                    c0 valueReference = next.getValueReference();
                    Object obj3 = valueReference.get();
                    if (this.map.f6097f.equivalent(obj2, obj3)) {
                        removalCause = RemovalCause.EXPLICIT;
                    } else {
                        if (obj3 != null || !valueReference.a()) {
                            break;
                            break;
                        }
                        removalCause = RemovalCause.COLLECTED;
                    }
                    this.modCount++;
                    r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var, next, key, i9, obj3, valueReference, removalCause);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                    this.count = i10;
                    return removalCause == RemovalCause.EXPLICIT;
                }
            }
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V replace(K k3, int i9, V v5) {
        lock();
        try {
            long jA = this.map.f6106u.a();
            preWriteCleanup(jA);
            AtomicReferenceArray<r0> atomicReferenceArray = this.table;
            int length = i9 & (atomicReferenceArray.length() - 1);
            r0 r0Var = atomicReferenceArray.get(length);
            for (r0 next = r0Var; next != null; next = next.getNext()) {
                Object key = next.getKey();
                if (next.getHash() == i9 && key != null) {
                    if (this.map.f6096e.equivalent(k3, key)) {
                        c0 valueReference = next.getValueReference();
                        V v7 = (V) valueReference.get();
                        if (v7 == null) {
                            if (!valueReference.a()) {
                                break;
                            }
                            this.modCount++;
                            r0 r0VarRemoveValueFromChain = removeValueFromChain(r0Var, next, key, i9, v7, valueReference, RemovalCause.COLLECTED);
                            int i10 = this.count - 1;
                            atomicReferenceArray.set(length, r0VarRemoveValueFromChain);
                            this.count = i10;
                            break;
                        }
                        this.modCount++;
                        enqueueNotification(k3, i9, v7, valueReference.g(), RemovalCause.REPLACED);
                        setValue(next, k3, v5, jA);
                        evictEntries(next);
                        return v7;
                    }
                }
            }
            return null;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }
}
