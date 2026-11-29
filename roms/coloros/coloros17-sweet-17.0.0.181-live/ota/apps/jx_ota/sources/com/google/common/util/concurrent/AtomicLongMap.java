package com.google.common.util.concurrent;

import com.google.common.collect.u6;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class AtomicLongMap<K> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Map f6722a;
    private final ConcurrentHashMap<K, AtomicLong> map;

    public AtomicLongMap(ConcurrentHashMap concurrentHashMap) {
        this.map = concurrentHashMap;
    }

    public static <K> AtomicLongMap<K> create() {
        return new AtomicLongMap<>(new ConcurrentHashMap());
    }

    public long addAndGet(K k3, long j2) {
        AtomicLong atomicLongPutIfAbsent;
        long j3;
        long j4;
        do {
            atomicLongPutIfAbsent = this.map.get(k3);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.map.putIfAbsent(k3, new AtomicLong(j2))) == null) {
                return j2;
            }
            do {
                j3 = atomicLongPutIfAbsent.get();
                if (j3 != 0) {
                    j4 = j3 + j2;
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j3, j4));
            return j4;
        } while (!this.map.replace(k3, atomicLongPutIfAbsent, new AtomicLong(j2)));
        return j2;
    }

    public Map<K, Long> asMap() {
        Map<K, Long> map = this.f6722a;
        if (map != null) {
            return map;
        }
        Map<K, Long> mapUnmodifiableMap = Collections.unmodifiableMap(u6.k0(this.map, new i6.e(6)));
        this.f6722a = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    public void clear() {
        this.map.clear();
    }

    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    public long decrementAndGet(K k3) {
        return addAndGet(k3, -1L);
    }

    public long get(K k3) {
        AtomicLong atomicLong = this.map.get(k3);
        if (atomicLong == null) {
            return 0L;
        }
        return atomicLong.get();
    }

    public long getAndAdd(K k3, long j2) {
        AtomicLong atomicLongPutIfAbsent;
        long j3;
        do {
            atomicLongPutIfAbsent = this.map.get(k3);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.map.putIfAbsent(k3, new AtomicLong(j2))) == null) {
                return 0L;
            }
            do {
                j3 = atomicLongPutIfAbsent.get();
                if (j3 == 0) {
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j3, j3 + j2));
            return j3;
        } while (!this.map.replace(k3, atomicLongPutIfAbsent, new AtomicLong(j2)));
        return 0L;
    }

    public long getAndDecrement(K k3) {
        return getAndAdd(k3, -1L);
    }

    public long getAndIncrement(K k3) {
        return getAndAdd(k3, 1L);
    }

    public long incrementAndGet(K k3) {
        return addAndGet(k3, 1L);
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public long put(K k3, long j2) {
        AtomicLong atomicLongPutIfAbsent;
        long j3;
        do {
            atomicLongPutIfAbsent = this.map.get(k3);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.map.putIfAbsent(k3, new AtomicLong(j2))) == null) {
                return 0L;
            }
            do {
                j3 = atomicLongPutIfAbsent.get();
                if (j3 == 0) {
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j3, j2));
            return j3;
        } while (!this.map.replace(k3, atomicLongPutIfAbsent, new AtomicLong(j2)));
        return 0L;
    }

    public void putAll(Map<? extends K, ? extends Long> map) {
        for (Map.Entry<? extends K, ? extends Long> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue().longValue());
        }
    }

    public long putIfAbsent(K k3, long j2) {
        AtomicLong atomicLongPutIfAbsent;
        do {
            atomicLongPutIfAbsent = this.map.get(k3);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.map.putIfAbsent(k3, new AtomicLong(j2))) == null) {
                return 0L;
            }
            long j3 = atomicLongPutIfAbsent.get();
            if (j3 != 0) {
                return j3;
            }
        } while (!this.map.replace(k3, atomicLongPutIfAbsent, new AtomicLong(j2)));
        return 0L;
    }

    public long remove(K k3) {
        long j2;
        AtomicLong atomicLong = this.map.get(k3);
        if (atomicLong == null) {
            return 0L;
        }
        do {
            j2 = atomicLong.get();
            if (j2 == 0) {
                break;
            }
        } while (!atomicLong.compareAndSet(j2, 0L));
        this.map.remove(k3, atomicLong);
        return j2;
    }

    public void removeAllZeros() {
        Iterator<Map.Entry<K, AtomicLong>> it = this.map.entrySet().iterator();
        while (it.hasNext()) {
            AtomicLong value = it.next().getValue();
            if (value != null && value.get() == 0) {
                it.remove();
            }
        }
    }

    public boolean removeIfZero(K k3) {
        return remove(k3, 0L);
    }

    public boolean replace(K k3, long j2, long j3) {
        if (j2 == 0) {
            return putIfAbsent(k3, j3) == 0;
        }
        AtomicLong atomicLong = this.map.get(k3);
        if (atomicLong == null) {
            return false;
        }
        return atomicLong.compareAndSet(j2, j3);
    }

    public int size() {
        return this.map.size();
    }

    public long sum() {
        Iterator<AtomicLong> it = this.map.values().iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += it.next().get();
        }
        return j2;
    }

    public String toString() {
        return this.map.toString();
    }

    public static <K> AtomicLongMap<K> create(Map<? extends K, ? extends Long> map) {
        AtomicLongMap<K> atomicLongMapCreate = create();
        atomicLongMapCreate.putAll(map);
        return atomicLongMapCreate;
    }

    public boolean remove(K k3, long j2) {
        AtomicLong atomicLong = this.map.get(k3);
        if (atomicLong == null) {
            return false;
        }
        long j3 = atomicLong.get();
        if (j3 != j2) {
            return false;
        }
        if (j3 != 0 && !atomicLong.compareAndSet(j3, 0L)) {
            return false;
        }
        this.map.remove(k3, atomicLong);
        return true;
    }
}
