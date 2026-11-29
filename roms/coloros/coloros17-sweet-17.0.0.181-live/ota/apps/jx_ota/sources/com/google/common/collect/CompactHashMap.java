package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f6160g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f6161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f6162b;
    public transient int c;
    public transient Set d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Set f6163e;
    transient int[] entries;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Collection f6164f;
    transient Object[] keys;
    transient Object[] values;

    public CompactHashMap() {
        init(3);
    }

    public static Object access$100(CompactHashMap compactHashMap, int i9) {
        return compactHashMap.e()[i9];
    }

    public static Object access$1000(CompactHashMap compactHashMap) {
        Object obj = compactHashMap.f6161a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static /* synthetic */ int access$1410(CompactHashMap compactHashMap) {
        int i9 = compactHashMap.c;
        compactHashMap.c = i9 - 1;
        return i9;
    }

    public static void access$1500(CompactHashMap compactHashMap, int i9, Object obj) {
        compactHashMap.f()[i9] = obj;
    }

    public static Object access$800(CompactHashMap compactHashMap, int i9) {
        return compactHashMap.f()[i9];
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i9) {
        return new CompactHashMap<>(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i9 = objectInputStream.readInt();
        if (i9 < 0) {
            throw new InvalidObjectException(androidx.view.e.f(i9, "Invalid size: "));
        }
        init(i9);
        for (int i10 = 0; i10 < i9; i10++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public final int a() {
        return (1 << (this.f6162b & 31)) - 1;
    }

    public void accessEntry(int i9) {
    }

    public int adjustAfterRemove(int i9, int i10) {
        return i9 - 1;
    }

    public int allocArrays() {
        com.google.common.base.y.p("Arrays already allocated", needsAllocArrays());
        int i9 = this.f6162b;
        int iF0 = u6.f0(i9);
        this.f6161a = u6.w(iF0);
        this.f6162b = u6.K(this.f6162b, 32 - Integer.numberOfLeadingZeros(iF0 - 1), 31);
        this.entries = new int[i9];
        this.keys = new Object[i9];
        this.values = new Object[i9];
        return i9;
    }

    public final int b(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iC0 = u6.c0(obj);
        int iA = a();
        Object obj2 = this.f6161a;
        Objects.requireNonNull(obj2);
        int iD0 = u6.d0(iC0 & iA, obj2);
        if (iD0 == 0) {
            return -1;
        }
        int i9 = ~iA;
        int i10 = iC0 & i9;
        do {
            int i11 = iD0 - 1;
            int i12 = d()[i11];
            if ((i12 & i9) == i10 && Objects.equals(obj, e()[i11])) {
                return i11;
            }
            iD0 = i12 & iA;
        } while (iD0 != 0);
        return -1;
    }

    public final Object c(Object obj) {
        boolean zNeedsAllocArrays = needsAllocArrays();
        Object obj2 = f6160g;
        if (zNeedsAllocArrays) {
            return obj2;
        }
        int iA = a();
        Object obj3 = this.f6161a;
        Objects.requireNonNull(obj3);
        int iT = u6.T(obj, null, iA, obj3, d(), e(), null);
        if (iT == -1) {
            return obj2;
        }
        Object obj4 = f()[iT];
        moveLastEntry(iT, iA);
        this.c--;
        incrementModCount();
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.f6162b = e9.a.h(size(), 3);
            mapDelegateOrNull.clear();
            this.f6161a = null;
            this.c = 0;
            return;
        }
        Arrays.fill(e(), 0, this.c, (Object) null);
        Arrays.fill(f(), 0, this.c, (Object) null);
        Object obj = this.f6161a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(d(), 0, this.c, 0);
        this.c = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return b(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i9 = 0; i9 < this.c; i9++) {
            if (Objects.equals(obj, f()[i9])) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(a() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(e()[iFirstEntryIndex], f()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f6161a = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new j1(this, 0);
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i9) {
        return new LinkedHashMap(i9, 1.0f);
    }

    public Set<K> createKeySet() {
        return new j1(this, 1);
    }

    public Collection<V> createValues() {
        return new k1(this, 0);
    }

    public final int[] d() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public Map<K, V> delegateOrNull() {
        Object obj = this.f6161a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final Object[] e() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f6163e;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.f6163e = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new i1(this, 1);
    }

    public final Object[] f() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public final int g(int i9, int i10, int i11, int i12) {
        Object objW = u6.w(i10);
        int i13 = i10 - 1;
        if (i12 != 0) {
            u6.e0(i11 & i13, i12 + 1, objW);
        }
        Object obj = this.f6161a;
        Objects.requireNonNull(obj);
        int[] iArrD = d();
        for (int i14 = 0; i14 <= i9; i14++) {
            int iD0 = u6.d0(i14, obj);
            while (iD0 != 0) {
                int i15 = iD0 - 1;
                int i16 = iArrD[i15];
                int i17 = ((~i9) & i16) | i14;
                int i18 = i17 & i13;
                int iD1 = u6.d0(i18, objW);
                u6.e0(i18, iD0, objW);
                iArrD[i15] = u6.K(i17, iD1, i13);
                iD0 = i16 & i9;
            }
        }
        this.f6161a = objW;
        this.f6162b = u6.K(this.f6162b, 32 - Integer.numberOfLeadingZeros(i13), 31);
        return i13;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iB = b(obj);
        if (iB == -1) {
            return null;
        }
        accessEntry(iB);
        return (V) f()[iB];
    }

    public int getSuccessor(int i9) {
        int i10 = i9 + 1;
        if (i10 < this.c) {
            return i10;
        }
        return -1;
    }

    public void incrementModCount() {
        this.f6162b += 32;
    }

    public void init(int i9) {
        com.google.common.base.y.f("Expected size must be >= 0", i9 >= 0);
        this.f6162b = e9.a.h(i9, 1);
    }

    public void insertEntry(int i9, K k3, V v5, int i10, int i11) {
        d()[i9] = u6.K(i10, 0, i11);
        e()[i9] = k3;
        f()[i9] = v5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.d;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.d = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new i1(this, 0);
    }

    public void moveLastEntry(int i9, int i10) {
        Object obj = this.f6161a;
        Objects.requireNonNull(obj);
        int[] iArrD = d();
        Object[] objArrE = e();
        Object[] objArrF = f();
        int size = size();
        int i11 = size - 1;
        if (i9 >= i11) {
            objArrE[i9] = null;
            objArrF[i9] = null;
            iArrD[i9] = 0;
            return;
        }
        Object obj2 = objArrE[i11];
        objArrE[i9] = obj2;
        objArrF[i9] = objArrF[i11];
        objArrE[i11] = null;
        objArrF[i11] = null;
        iArrD[i9] = iArrD[i11];
        iArrD[i11] = 0;
        int iC0 = u6.c0(obj2) & i10;
        int iD0 = u6.d0(iC0, obj);
        if (iD0 == size) {
            u6.e0(iC0, i9 + 1, obj);
            return;
        }
        while (true) {
            int i12 = iD0 - 1;
            int i13 = iArrD[i12];
            int i14 = i13 & i10;
            if (i14 == size) {
                iArrD[i12] = u6.K(i13, i9 + 1, i10);
                return;
            }
            iD0 = i14;
        }
    }

    public boolean needsAllocArrays() {
        return this.f6161a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k3, V v5) {
        int iG;
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k3, v5);
        }
        int[] iArrD = d();
        Object[] objArrE = e();
        Object[] objArrF = f();
        int i9 = this.c;
        int i10 = i9 + 1;
        int iC0 = u6.c0(k3);
        int iA = a();
        int i11 = iC0 & iA;
        Object obj = this.f6161a;
        Objects.requireNonNull(obj);
        int iD0 = u6.d0(i11, obj);
        int i12 = 1;
        if (iD0 != 0) {
            int i13 = ~iA;
            int i14 = iC0 & i13;
            int i15 = 0;
            while (true) {
                int i16 = iD0 - i12;
                int i17 = iArrD[i16];
                if ((i17 & i13) == i14 && Objects.equals(k3, objArrE[i16])) {
                    V v7 = (V) objArrF[i16];
                    objArrF[i16] = v5;
                    accessEntry(i16);
                    return v7;
                }
                int i18 = i17 & iA;
                i15++;
                if (i18 == 0) {
                    if (i15 < 9) {
                        if (i10 <= iA) {
                            iArrD[i16] = u6.K(i17, i10, iA);
                            break;
                        }
                        iG = g(iA, u6.N(iA), iC0, i9);
                        iA = iG;
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(k3, v5);
                }
                iD0 = i18;
                i12 = 1;
            }
        } else {
            if (i10 > iA) {
                iG = g(iA, u6.N(iA), iC0, i9);
                iA = iG;
                break;
            }
            Object obj2 = this.f6161a;
            Objects.requireNonNull(obj2);
            u6.e0(i11, i10, obj2);
        }
        int length = d().length;
        if (i10 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i9, k3, v5, iC0, iA);
        this.c = i10;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v5 = (V) c(obj);
        if (v5 == f6160g) {
            return null;
        }
        return v5;
    }

    public void resizeEntries(int i9) {
        this.entries = Arrays.copyOf(d(), i9);
        this.keys = Arrays.copyOf(e(), i9);
        this.values = Arrays.copyOf(f(), i9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.c;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.f6161a = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i9 = this.c;
        if (i9 < d().length) {
            resizeEntries(i9);
        }
        int iF0 = u6.f0(i9);
        int iA = a();
        if (iF0 < iA) {
            g(iA, iF0, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f6164f;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.f6164f = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new i1(this, 2);
    }

    public CompactHashMap(int i9) {
        init(i9);
    }
}
