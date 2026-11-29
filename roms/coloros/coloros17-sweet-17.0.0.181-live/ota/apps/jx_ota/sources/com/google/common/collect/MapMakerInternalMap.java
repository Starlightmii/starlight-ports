package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.collect.g5;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class MapMakerInternalMap<K, V, E extends g5, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final d6 UNSET_WEAK_VALUE_REFERENCE = new a5();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient h5 entryHelper;
    transient Set<Map.Entry<K, V>> entrySet;
    final com.google.common.base.n keyEquivalence;
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;
    transient Collection<V> values;

    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, com.google.common.base.n nVar, com.google.common.base.n nVar2, int i9, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, nVar, nVar2, i9, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).c();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.n defaultEquivalence() {
                return com.google.common.base.n.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.n defaultEquivalence() {
                return com.google.common.base.n.identity();
            }
        };

        Strength(a5 a5Var) {
        }

        public abstract com.google.common.base.n defaultEquivalence();
    }

    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, l5, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, l5, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i9) {
            super(mapMakerInternalMap, i9);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public l5 castForTesting(g5 g5Var) {
            return (l5) g5Var;
        }
    }

    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, o5, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, o5, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i9) {
            super(mapMakerInternalMap, i9);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public o5 castForTesting(g5 g5Var) {
            return (o5) g5Var;
        }
    }

    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, r5, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, r5, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i9) {
            super(mapMakerInternalMap, i9);
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public d6 getWeakValueReferenceForTesting(g5 g5Var) {
            return castForTesting(g5Var).c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public d6 newWeakValueReferenceForTesting(g5 g5Var, V v5) {
            return new e6(this.queueForValues, v5, castForTesting(g5Var));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(g5 g5Var, d6 d6Var) {
            r5 r5VarCastForTesting = castForTesting(g5Var);
            d6 d6Var2 = r5VarCastForTesting.c;
            r5VarCastForTesting.c = d6Var;
            d6Var2.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public r5 castForTesting(g5 g5Var) {
            return (r5) g5Var;
        }
    }

    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, v5, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, v5, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i9) {
            super(mapMakerInternalMap, i9);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v5 castForTesting(g5 g5Var) {
            return (v5) g5Var;
        }
    }

    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, y5, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, y5, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i9) {
            super(mapMakerInternalMap, i9);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public y5 castForTesting(g5 g5Var) {
            return (y5) g5Var;
        }
    }

    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, b6, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, b6, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i9) {
            super(mapMakerInternalMap, i9);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public d6 getWeakValueReferenceForTesting(g5 g5Var) {
            return castForTesting(g5Var).f6285b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public d6 newWeakValueReferenceForTesting(g5 g5Var, V v5) {
            return new e6(this.queueForValues, v5, castForTesting(g5Var));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(g5 g5Var, d6 d6Var) {
            b6 b6VarCastForTesting = castForTesting(g5Var);
            d6 d6Var2 = b6VarCastForTesting.f6285b;
            b6VarCastForTesting.f6285b = d6Var;
            d6Var2.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public b6 castForTesting(g5 g5Var) {
            return (b6) g5Var;
        }
    }

    public final class WriteThroughEntry extends AbstractMap.SimpleEntry<K, V> {
        public WriteThroughEntry(K k3, V v5) {
            super(k3, v5);
        }

        @Override // java.util.AbstractMap.SimpleEntry, java.util.Map.Entry
        public V setValue(V v5) {
            MapMakerInternalMap.this.put(getKey(), v5);
            return (V) super.setValue(v5);
        }
    }

    public MapMakerInternalMap(z4 z4Var, h5 h5Var) {
        int i9 = z4Var.c;
        this.concurrencyLevel = Math.min(i9 == -1 ? 4 : i9, MAX_SEGMENTS);
        this.keyEquivalence = (com.google.common.base.n) com.google.common.base.y.w(z4Var.f6564f, z4Var.a().defaultEquivalence());
        this.entryHelper = h5Var;
        int i10 = z4Var.f6562b;
        int iMin = Math.min(i10 == -1 ? 16 : i10, MAXIMUM_CAPACITY);
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        while (i13 < this.concurrencyLevel) {
            i14++;
            i13 <<= 1;
        }
        this.segmentShift = 32 - i14;
        this.segmentMask = i13 - 1;
        this.segments = newSegmentArray(i13);
        int i15 = iMin / i13;
        while (i11 < (i13 * i15 < iMin ? i15 + 1 : i15)) {
            i11 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i12 >= segmentArr.length) {
                return;
            }
            segmentArr[i12] = createSegment(i11);
            i12++;
        }
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends g5, ?> create(z4 z4Var) {
        Strength strengthA = z4Var.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && z4Var.b() == strength) {
            return new MapMakerInternalMap<>(z4Var, m5.f6427a);
        }
        if (z4Var.a() == strength && z4Var.b() == Strength.WEAK) {
            return new MapMakerInternalMap<>(z4Var, p5.f6457a);
        }
        Strength strengthA2 = z4Var.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && z4Var.b() == strength) {
            return new MapMakerInternalMap<>(z4Var, w5.f6525a);
        }
        if (z4Var.a() == strength2 && z4Var.b() == strength2) {
            return new MapMakerInternalMap<>(z4Var, z5.f6565a);
        }
        throw new AssertionError();
    }

    public static <K> MapMakerInternalMap<K, MapMaker$Dummy, ? extends g5, ?> createWithDummyValues(z4 z4Var) {
        Strength strengthA = z4Var.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && z4Var.b() == strength) {
            return new MapMakerInternalMap<>(z4Var, j5.f6402a);
        }
        Strength strengthA2 = z4Var.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && z4Var.b() == strength) {
            return new MapMakerInternalMap<>(z4Var, t5.f6499a);
        }
        if (z4Var.b() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i9) {
        int i10 = i9 + ((i9 << 15) ^ (-12931));
        int i11 = i10 ^ (i10 >>> 10);
        int i12 = i11 + (i11 << 3);
        int i13 = i12 ^ (i12 >>> 6);
        int i14 = (i13 << 2) + (i13 << 14) + i13;
        return (i14 >>> 16) ^ i14;
    }

    public static <K, V, E extends g5> d6 unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.segments) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j2 = -1;
        int i9 = 0;
        while (i9 < 3) {
            int length = segmentArr.length;
            long j3 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                Segment<K, V, E, S> segment = segmentArr[r10];
                int i10 = segment.count;
                AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    for (E next = atomicReferenceArray.get(r13); next != null; next = next.getNext()) {
                        V liveValue = segment.getLiveValue(next);
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
                j3 += (long) segment.modCount;
                z10 = false;
            }
            if (j3 == j2) {
                return false;
            }
            i9++;
            j2 = j3;
            z10 = false;
        }
        return z10;
    }

    public E copyEntry(E e3, E e10) {
        return (E) segmentFor(e3.getHash()).copyEntry(e3, e10);
    }

    public Segment<K, V, E, S> createSegment(int i9) {
        return this.entryHelper.a(this, i9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        e5 e5Var = new e5(this, 0);
        this.entrySet = e5Var;
        return e5Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public E getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    public V getLiveValue(E e3) {
        if (e3.getKey() == null) {
            return null;
        }
        return (V) e3.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j2 = 0;
        for (int i9 = 0; i9 < segmentArr.length; i9++) {
            if (segmentArr[i9].count != 0) {
                return false;
            }
            j2 += (long) segmentArr[i9].modCount;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i10 = 0; i10 < segmentArr.length; i10++) {
            if (segmentArr[i10].count != 0) {
                return false;
            }
            j2 -= (long) segmentArr[i10].modCount;
        }
        return j2 == 0;
    }

    public boolean isLiveForTesting(g5 g5Var) {
        return segmentFor(g5Var.getHash()).getLiveValueForTesting(g5Var) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        e5 e5Var = new e5(this, 1);
        this.keySet = e5Var;
        return e5Var;
    }

    public Strength keyStrength() {
        return this.entryHelper.c();
    }

    public final Segment<K, V, E, S>[] newSegmentArray(int i9) {
        return new Segment[i9];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k3, V v5) {
        k3.getClass();
        v5.getClass();
        int iHash = hash(k3);
        return segmentFor(iHash).put(k3, iHash, v5, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k3, V v5) {
        k3.getClass();
        v5.getClass();
        int iHash = hash(k3);
        return segmentFor(iHash).put(k3, iHash, v5, true);
    }

    public void reclaimKey(E e3) {
        int hash = e3.getHash();
        segmentFor(hash).reclaimKey(e3, hash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reclaimValue(d6 d6Var) {
        g5 g5VarB = d6Var.b();
        int hash = g5VarB.getHash();
        segmentFor(hash).reclaimValue(g5VarB.getKey(), hash, d6Var);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k3, V v5) {
        k3.getClass();
        v5.getClass();
        int iHash = hash(k3);
        return segmentFor(iHash).replace(k3, iHash, v5);
    }

    public Segment<K, V, E, S> segmentFor(int i9) {
        return this.segments[this.segmentMask & (i9 >>> this.segmentShift)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j2 = 0;
        for (Segment<K, V, E, S> segment : this.segments) {
            j2 += (long) segment.count;
        }
        return e9.a.W(j2);
    }

    public com.google.common.base.n valueEquivalence() {
        return this.entryHelper.d().defaultEquivalence();
    }

    public Strength valueStrength() {
        return this.entryHelper.d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        k1 k1Var = new k1(this, 1);
        this.values = k1Var;
        return k1Var;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.c(), this.entryHelper.d(), this.keyEquivalence, this.entryHelper.d().defaultEquivalence(), this.concurrencyLevel, this);
    }

    public static abstract class AbstractSerializationProxy<K, V> extends d2 implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final com.google.common.base.n keyEquivalence;
        final Strength keyStrength;
        final com.google.common.base.n valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, com.google.common.base.n nVar, com.google.common.base.n nVar2, int i9, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = nVar;
            this.valueEquivalence = nVar2;
            this.concurrencyLevel = i9;
            this.delegate = concurrentMap;
        }

        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put((K) object, (V) objectInputStream.readObject());
            }
        }

        public z4 readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            int i9 = objectInputStream.readInt();
            z4 z4Var = new z4();
            com.google.common.base.y.g(i9 >= 0);
            z4Var.f6562b = i9;
            z4Var.d(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = z4Var.f6563e;
            com.google.common.base.y.s(strength2 == null, "Value strength was already set to %s", strength2);
            strength.getClass();
            z4Var.f6563e = strength;
            if (strength != Strength.STRONG) {
                z4Var.f6561a = true;
            }
            com.google.common.base.n nVar = this.keyEquivalence;
            com.google.common.base.n nVar2 = z4Var.f6564f;
            com.google.common.base.y.s(nVar2 == null, "key equivalence was already set to %s", nVar2);
            nVar.getClass();
            z4Var.f6564f = nVar;
            z4Var.f6561a = true;
            int i10 = this.concurrencyLevel;
            int i11 = z4Var.c;
            com.google.common.base.y.o("concurrency level was already set to %s", i11, i11 == -1);
            com.google.common.base.y.g(i10 > 0);
            z4Var.c = i10;
            return z4Var;
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<K, V> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        @Override // com.google.common.collect.e2, com.google.common.collect.i2
        public ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k3, V v5, V v7) {
        k3.getClass();
        v7.getClass();
        if (v5 == null) {
            return false;
        }
        int iHash = hash(k3);
        return segmentFor(iHash).replace(k3, iHash, v5, v7);
    }

    public static abstract class Segment<K, V, E extends g5, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;
        final MapMakerInternalMap<K, V, E, S> map;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        volatile AtomicReferenceArray<E> table;
        int threshold;

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i9) {
            this.map = mapMakerInternalMap;
            initTable(newEntryArray(i9));
        }

        public static <K, V, E extends g5> boolean isCollected(E e3) {
            return e3.getValue() == null;
        }

        public abstract E castForTesting(g5 g5Var);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i9 = 0; i9 < atomicReferenceArray.length(); i9++) {
                        atomicReferenceArray.set(i9, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public boolean clearValueForTesting(K k3, int i9, d6 d6Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                for (g5 next = e3; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(k3, key)) {
                        if (((c6) next).getValueReference() != d6Var) {
                            return false;
                        }
                        atomicReferenceArray.set(length, (E) removeFromChain(e3, next));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i9) {
            try {
                boolean z10 = false;
                if (this.count == 0) {
                    return false;
                }
                g5 liveEntry = getLiveEntry(obj, i9);
                if (liveEntry != null && liveEntry.getValue() != null) {
                    z10 = true;
                }
                return z10;
            } finally {
                postReadCleanup();
            }
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        for (E next = atomicReferenceArray.get(i9); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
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

        public E copyEntry(E e3, E e10) {
            return (E) this.map.entryHelper.b(self(), e3, e10);
        }

        public E copyForTesting(g5 g5Var, g5 g5Var2) {
            return (E) this.map.entryHelper.b(self(), castForTesting(g5Var), castForTesting(g5Var2));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i9 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimKey((g5) referencePoll);
                i9++;
            } while (i9 != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i9 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimValue((d6) referencePoll);
                i9++;
            } while (i9 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= MapMakerInternalMap.MAXIMUM_CAPACITY) {
                return;
            }
            int i9 = this.count;
            AtomicReferenceArray<E> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i10 = 0; i10 < length; i10++) {
                E next = atomicReferenceArray.get(i10);
                if (next != null) {
                    g5 next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        g5 g5Var = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                g5Var = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, g5Var);
                        while (next != g5Var) {
                            int hash3 = next.getHash() & length2;
                            g5 g5VarCopyEntry = copyEntry(next, (g5) atomicReferenceArrayNewEntryArray.get(hash3));
                            if (g5VarCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, g5VarCopyEntry);
                            } else {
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

        public V get(Object obj, int i9) {
            try {
                g5 liveEntry = getLiveEntry(obj, i9);
                if (liveEntry == null) {
                    return null;
                }
                V v5 = (V) liveEntry.getValue();
                if (v5 == null) {
                    tryDrainReferenceQueues();
                }
                return v5;
            } finally {
                postReadCleanup();
            }
        }

        public E getEntry(Object obj, int i9) {
            if (this.count == 0) {
                return null;
            }
            for (E e3 = (E) getFirst(i9); e3 != null; e3 = (E) e3.getNext()) {
                if (e3.getHash() == i9) {
                    Object key = e3.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return e3;
                    }
                }
            }
            return null;
        }

        public E getFirst(int i9) {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            return atomicReferenceArray.get(i9 & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public E getLiveEntry(Object obj, int i9) {
            return (E) getEntry(obj, i9);
        }

        public V getLiveValue(E e3) {
            if (e3.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v5 = (V) e3.getValue();
            if (v5 != null) {
                return v5;
            }
            tryDrainReferenceQueues();
            return null;
        }

        public V getLiveValueForTesting(g5 g5Var) {
            return getLiveValue(castForTesting(g5Var));
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public d6 getWeakValueReferenceForTesting(g5 g5Var) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public AtomicReferenceArray<E> newEntryArray(int i9) {
            return new AtomicReferenceArray<>(i9);
        }

        public E newEntryForTesting(K k3, int i9, g5 g5Var) {
            return (E) this.map.entryHelper.e(self(), k3, i9, castForTesting(g5Var));
        }

        public d6 newWeakValueReferenceForTesting(g5 g5Var, V v5) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public V put(K k3, int i9, V v5, boolean z10) {
            lock();
            try {
                preWriteCleanup();
                int i10 = this.count + 1;
                if (i10 > this.threshold) {
                    expand();
                    i10 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                for (g5 next = e3; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(k3, key)) {
                        V v7 = (V) next.getValue();
                        if (v7 == null) {
                            this.modCount++;
                            setValue(next, v5);
                            this.count = this.count;
                            return null;
                        }
                        if (z10) {
                            return v7;
                        }
                        this.modCount++;
                        setValue(next, v5);
                        return v7;
                    }
                }
                this.modCount++;
                g5 g5VarE = this.map.entryHelper.e(self(), k3, i9, e3);
                setValue(g5VarE, v5);
                atomicReferenceArray.set(length, (E) g5VarE);
                this.count = i10;
                return null;
            } finally {
                unlock();
            }
        }

        public boolean reclaimKey(E e3, int i9) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i9 & (atomicReferenceArray.length() - 1);
                E e10 = atomicReferenceArray.get(length);
                for (g5 next = e10; next != null; next = next.getNext()) {
                    if (next == e3) {
                        this.modCount++;
                        g5 g5VarRemoveFromChain = removeFromChain(e10, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                        this.count = i10;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(K k3, int i9, d6 d6Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                for (g5 next = e3; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(k3, key)) {
                        if (((c6) next).getValueReference() != d6Var) {
                            return false;
                        }
                        this.modCount++;
                        g5 g5VarRemoveFromChain = removeFromChain(e3, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                        this.count = i10;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public V remove(Object obj, int i9) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                for (g5 next = e3; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v5 = (V) next.getValue();
                        if (v5 == null && !isCollected(next)) {
                            return null;
                        }
                        this.modCount++;
                        g5 g5VarRemoveFromChain = removeFromChain(e3, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                        this.count = i10;
                        return v5;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean removeEntryForTesting(E e3) {
            int hash = e3.getHash();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = hash & (atomicReferenceArray.length() - 1);
            E e10 = atomicReferenceArray.get(length);
            for (g5 next = e10; next != null; next = next.getNext()) {
                if (next == e3) {
                    this.modCount++;
                    g5 g5VarRemoveFromChain = removeFromChain(e10, next);
                    int i9 = this.count - 1;
                    atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                    this.count = i9;
                    return true;
                }
            }
            return false;
        }

        public E removeFromChain(E e3, E e10) {
            int i9 = this.count;
            E e11 = (E) e10.getNext();
            while (e3 != e10) {
                g5 g5VarCopyEntry = copyEntry(e3, e11);
                if (g5VarCopyEntry != null) {
                    e11 = (E) g5VarCopyEntry;
                } else {
                    i9--;
                }
                e3 = (E) e3.getNext();
            }
            this.count = i9;
            return e11;
        }

        public E removeFromChainForTesting(g5 g5Var, g5 g5Var2) {
            return (E) removeFromChain(castForTesting(g5Var), castForTesting(g5Var2));
        }

        public boolean removeTableEntryForTesting(g5 g5Var) {
            return removeEntryForTesting(castForTesting(g5Var));
        }

        public boolean replace(K k3, int i9, V v5, V v7) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                for (g5 next = e3; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(k3, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(v5, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(next, v7);
                            return true;
                        }
                        if (isCollected(next)) {
                            this.modCount++;
                            g5 g5VarRemoveFromChain = removeFromChain(e3, next);
                            int i10 = this.count - 1;
                            atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                            this.count = i10;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S self();

        public void setTableEntryForTesting(int i9, g5 g5Var) {
            this.table.set(i9, (E) castForTesting(g5Var));
        }

        public void setValue(E e3, V v5) {
            this.map.entryHelper.f(self(), e3, v5);
        }

        public void setValueForTesting(g5 g5Var, V v5) {
            this.map.entryHelper.f(self(), castForTesting(g5Var), v5);
        }

        public void setWeakValueReferenceForTesting(g5 g5Var, d6 d6Var) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public boolean remove(Object obj, int i9, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                g5 next = e3;
                while (true) {
                    boolean z10 = false;
                    if (next == null) {
                        return false;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (this.map.valueEquivalence().equivalent(obj2, next.getValue())) {
                            z10 = true;
                        } else if (!isCollected(next)) {
                            return false;
                        }
                        this.modCount++;
                        g5 g5VarRemoveFromChain = removeFromChain(e3, next);
                        int i10 = this.count - 1;
                        atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                        this.count = i10;
                        return z10;
                    }
                    next = next.getNext();
                }
            } finally {
                unlock();
            }
        }

        public V replace(K k3, int i9, V v5) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i9;
                E e3 = atomicReferenceArray.get(length);
                for (g5 next = e3; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i9 && key != null && this.map.keyEquivalence.equivalent(k3, key)) {
                        V v7 = (V) next.getValue();
                        if (v7 == null) {
                            if (isCollected(next)) {
                                this.modCount++;
                                g5 g5VarRemoveFromChain = removeFromChain(e3, next);
                                int i10 = this.count - 1;
                                atomicReferenceArray.set(length, (E) g5VarRemoveFromChain);
                                this.count = i10;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(next, v5);
                        return v7;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }
}
