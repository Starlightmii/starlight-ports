package com.google.common.cache;

import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends AbstractMap implements ConcurrentMap {
    public static final Logger B = Logger.getLogger(m0.class.getName());
    public static final m C = new m();
    public static final n D = new n();
    public t A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6095b;
    public final LocalCache$Segment[] c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.n f6096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.base.n f6097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LocalCache$Strength f6098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LocalCache$Strength f6099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v0 f6101j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f6102p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f6103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AbstractQueue f6104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final s0 f6105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.common.base.h0 f6106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LocalCache$EntryFactory f6107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b f6108w;
    public final i x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public t f6109y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d0 f6110z;

    public m0(g gVar, i iVar) {
        long j2;
        int i9 = gVar.f6069b;
        this.d = Math.min(i9 == -1 ? 4 : i9, 65536);
        LocalCache$Strength localCache$Strength = gVar.f6071f;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        LocalCache$Strength localCache$Strength3 = (LocalCache$Strength) com.google.common.base.y.w(localCache$Strength, localCache$Strength2);
        this.f6098g = localCache$Strength3;
        this.f6099h = (LocalCache$Strength) com.google.common.base.y.w(gVar.f6072g, localCache$Strength2);
        this.f6096e = (com.google.common.base.n) com.google.common.base.y.w(gVar.f6075j, ((LocalCache$Strength) com.google.common.base.y.w(gVar.f6071f, localCache$Strength2)).defaultEquivalence());
        this.f6097f = (com.google.common.base.n) com.google.common.base.y.w(gVar.f6076k, ((LocalCache$Strength) com.google.common.base.y.w(gVar.f6072g, localCache$Strength2)).defaultEquivalence());
        if (gVar.f6073h == 0 || gVar.f6074i == 0) {
            j2 = 0;
        } else {
            j2 = gVar.f6070e == null ? gVar.c : gVar.d;
        }
        this.f6100i = j2;
        v0 v0Var = gVar.f6070e;
        CacheBuilder$OneWeigher cacheBuilder$OneWeigher = CacheBuilder$OneWeigher.INSTANCE;
        v0 v0Var2 = (v0) com.google.common.base.y.w(v0Var, cacheBuilder$OneWeigher);
        this.f6101j = v0Var2;
        long j3 = gVar.f6074i;
        this.f6102p = j3 == -1 ? 0L : j3;
        long j4 = gVar.f6073h;
        this.f6103r = j4 != -1 ? j4 : 0L;
        s0 s0Var = gVar.f6077l;
        CacheBuilder$NullListener cacheBuilder$NullListener = CacheBuilder$NullListener.INSTANCE;
        s0 s0Var2 = (s0) com.google.common.base.y.w(s0Var, cacheBuilder$NullListener);
        this.f6105t = s0Var2;
        this.f6104s = s0Var2 == cacheBuilder$NullListener ? D : new ConcurrentLinkedQueue();
        int i10 = 0;
        boolean z10 = c() || b();
        com.google.common.base.h0 h0Var = gVar.f6078m;
        if (h0Var == null) {
            h0Var = z10 ? com.google.common.base.h0.f6027a : g.f6067q;
        }
        this.f6106u = h0Var;
        this.f6107v = LocalCache$EntryFactory.getFactory(localCache$Strength3, b() || a() || b(), c() || c());
        com.google.common.base.e0 e0Var = gVar.f6079n;
        this.f6108w = (b) e0Var.get();
        this.x = iVar;
        int iMin = Math.min(16, 1073741824);
        if (a() && v0Var2 == cacheBuilder$OneWeigher) {
            iMin = (int) Math.min(iMin, j2);
        }
        int i11 = 1;
        int i12 = 0;
        while (i11 < this.d && (!a() || ((long) i11) * 20 <= this.f6100i)) {
            i12++;
            i11 <<= 1;
        }
        this.f6095b = 32 - i12;
        this.f6094a = i11 - 1;
        this.c = new LocalCache$Segment[i11];
        int i13 = iMin / i11;
        int i14 = 1;
        while (i14 < (i13 * i11 < iMin ? i13 + 1 : i13)) {
            i14 <<= 1;
        }
        if (a()) {
            long j10 = this.f6100i;
            long j11 = i11;
            long j12 = (j10 / j11) + 1;
            long j13 = j10 % j11;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr = this.c;
                if (i10 >= localCache$SegmentArr.length) {
                    return;
                }
                if (i10 == j13) {
                    j12--;
                }
                long j14 = j12;
                localCache$SegmentArr[i10] = new LocalCache$Segment(this, i14, j14, (b) e0Var.get());
                i10++;
                j12 = j14;
            }
        } else {
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr2 = this.c;
                if (i10 >= localCache$SegmentArr2.length) {
                    return;
                }
                localCache$SegmentArr2[i10] = new LocalCache$Segment(this, i14, -1L, (b) e0Var.get());
                i10++;
            }
        }
    }

    public final boolean a() {
        return this.f6100i >= 0;
    }

    public final boolean b() {
        return this.f6102p > 0;
    }

    public final boolean c() {
        return this.f6103r > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (LocalCache$Segment localCache$Segment : this.c) {
            localCache$Segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iD = d(obj);
        return g(iD).containsKey(obj, iD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        long jA = this.f6106u.a();
        LocalCache$Segment[] localCache$SegmentArr = this.c;
        long j2 = -1;
        int i9 = 0;
        while (i9 < 3) {
            int length = localCache$SegmentArr.length;
            long j3 = 0;
            for (?? r12 = z10; r12 < length; r12++) {
                LocalCache$Segment localCache$Segment = localCache$SegmentArr[r12];
                int i10 = localCache$Segment.count;
                AtomicReferenceArray<r0> atomicReferenceArray = localCache$Segment.table;
                for (?? r15 = z10; r15 < atomicReferenceArray.length(); r15++) {
                    r0 next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        LocalCache$Segment[] localCache$SegmentArr2 = localCache$SegmentArr;
                        Object liveValue = localCache$Segment.getLiveValue(next, jA);
                        long j4 = jA;
                        if (liveValue != null && this.f6097f.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = next.getNext();
                        localCache$SegmentArr = localCache$SegmentArr2;
                        jA = j4;
                    }
                }
                j3 += (long) localCache$Segment.modCount;
                jA = jA;
                z10 = false;
            }
            long j10 = jA;
            LocalCache$Segment[] localCache$SegmentArr3 = localCache$SegmentArr;
            if (j3 == j2) {
                return false;
            }
            i9++;
            j2 = j3;
            localCache$SegmentArr = localCache$SegmentArr3;
            jA = j10;
            z10 = false;
        }
        return z10;
    }

    public final int d(Object obj) {
        int iHash = this.f6096e.hash(obj);
        int i9 = iHash + ((iHash << 15) ^ (-12931));
        int i10 = i9 ^ (i9 >>> 10);
        int i11 = i10 + (i10 << 3);
        int i12 = i11 ^ (i11 >>> 6);
        int i13 = (i12 << 2) + (i12 << 14) + i12;
        return (i13 >>> 16) ^ i13;
    }

    public final boolean e(r0 r0Var, long j2) {
        r0Var.getClass();
        if (!b() || j2 - r0Var.getAccessTime() < this.f6102p) {
            return c() && j2 - r0Var.getWriteTime() >= this.f6103r;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        t tVar = this.A;
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this, 0);
        this.A = tVar2;
        return tVar2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    public final Map f(Set set, i iVar) throws Throwable {
        b bVar = this.f6108w;
        iVar.getClass();
        set.getClass();
        com.google.common.base.d0 d0Var = new com.google.common.base.d0();
        d0Var.b();
        boolean z10 = true;
        boolean z11 = false;
        try {
            try {
                try {
                    try {
                        try {
                            Map<Object, Object> mapLoadAll = iVar.loadAll(set);
                            if (mapLoadAll == null) {
                                bVar.b(d0Var.a(TimeUnit.NANOSECONDS));
                                throw new CacheLoader$InvalidCacheLoadException(iVar + " returned null map from loadAll");
                            }
                            long jNanoTime = System.nanoTime();
                            com.google.common.base.y.p("This stopwatch is already stopped.", d0Var.f6022a);
                            d0Var.f6022a = false;
                            d0Var.f6023b = (jNanoTime - d0Var.c) + d0Var.f6023b;
                            for (Map.Entry<Object, Object> entry : mapLoadAll.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                if (key == null || value == null) {
                                    z11 = true;
                                } else {
                                    put(key, value);
                                }
                            }
                            if (!z11) {
                                bVar.e(d0Var.a(TimeUnit.NANOSECONDS));
                                return mapLoadAll;
                            }
                            bVar.b(d0Var.a(TimeUnit.NANOSECONDS));
                            throw new CacheLoader$InvalidCacheLoadException(iVar + " returned null keys or values from loadAll");
                        } catch (Exception e3) {
                            throw new ExecutionException(e3);
                        }
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        throw new ExecutionException(e10);
                    }
                } catch (Error e11) {
                    throw new ExecutionError(e11);
                }
            } catch (CacheLoader$UnsupportedLoadingOperationException e12) {
                try {
                    throw e12;
                } catch (Throwable th) {
                    th = th;
                    if (!z10) {
                        bVar.b(d0Var.a(TimeUnit.NANOSECONDS));
                    }
                    throw th;
                }
            } catch (RuntimeException e13) {
                throw new UncheckedExecutionException(e13);
            }
        } catch (Throwable th2) {
            th = th2;
            z10 = false;
            if (!z10) {
                bVar.b(d0Var.a(TimeUnit.NANOSECONDS));
            }
            throw th;
        }
    }

    public final LocalCache$Segment g(int i9) {
        return this.c[(i9 >>> this.f6095b) & this.f6094a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iD = d(obj);
        return g(iD).get(obj, iD);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        LocalCache$Segment[] localCache$SegmentArr = this.c;
        long j2 = 0;
        for (LocalCache$Segment localCache$Segment : localCache$SegmentArr) {
            if (localCache$Segment.count != 0) {
                return false;
            }
            j2 += (long) localCache$Segment.modCount;
        }
        if (j2 == 0) {
            return true;
        }
        for (LocalCache$Segment localCache$Segment2 : localCache$SegmentArr) {
            if (localCache$Segment2.count != 0) {
                return false;
            }
            j2 -= (long) localCache$Segment2.modCount;
        }
        return j2 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        t tVar = this.f6109y;
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this, 1);
        this.f6109y = tVar2;
        return tVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iD = d(obj);
        return g(iD).put(obj, iD, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iD = d(obj);
        return g(iD).put(obj, iD, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iD = d(obj);
        return g(iD).remove(obj, iD);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iD = d(obj);
        return g(iD).replace(obj, iD, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jMax = 0;
        for (LocalCache$Segment localCache$Segment : this.c) {
            jMax += (long) Math.max(0, localCache$Segment.count);
        }
        return e9.a.W(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        d0 d0Var = this.f6110z;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(this);
        this.f6110z = d0Var2;
        return d0Var2;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iD = d(obj);
        return g(iD).remove(obj, iD, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iD = d(obj);
        return g(iD).replace(obj, iD, obj2, obj3);
    }
}
