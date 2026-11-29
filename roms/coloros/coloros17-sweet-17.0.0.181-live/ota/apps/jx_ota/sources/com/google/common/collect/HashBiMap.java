package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements v0, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int[] f6184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f6185b;
    public transient int[] c;
    public transient int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f6186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f6187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int[] f6188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int[] f6189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient p2 f6190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient p2 f6191j;
    transient K[] keys;
    transient int modCount;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public transient p2 f6192p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public transient v0 f6193r;
    transient int size;
    transient V[] values;

    public static final class Inverse<K, V> extends AbstractMap<V, K> implements v0, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public transient q2 f6194a;
        private final HashBiMap<K, V> forward;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.forward.f6193r = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            q2 q2Var = this.f6194a;
            if (q2Var != null) {
                return q2Var;
            }
            q2 q2Var2 = new q2(this.forward);
            this.f6194a = q2Var2;
            return q2Var2;
        }

        @Override // com.google.common.collect.v0
        public K forcePut(V v5, K k3) {
            return this.forward.putInverse(v5, k3, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.forward.getInverse(obj);
        }

        @Override // com.google.common.collect.v0
        public v0 inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v5, K k3) {
            return this.forward.putInverse(v5, k3, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.forward.removeInverse(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    public static int[] b(int i9) {
        int[] iArr = new int[i9];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i9 = objectInputStream.readInt();
        init(16);
        u6.Q(this, objectInputStream, i9);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        u6.n0(this, objectOutputStream);
    }

    public final int a(int i9) {
        return (this.f6184a.length - 1) & i9;
    }

    public final void c(int i9, int i10) {
        com.google.common.base.y.g(i9 != -1);
        int iA = a(i10);
        int[] iArr = this.f6184a;
        int i11 = iArr[iA];
        if (i11 == i9) {
            int[] iArr2 = this.c;
            iArr[iA] = iArr2[i9];
            iArr2[i9] = -1;
            return;
        }
        int i12 = this.c[i11];
        while (true) {
            int i13 = i11;
            i11 = i12;
            if (i11 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.keys[i9]);
            }
            if (i11 == i9) {
                int[] iArr3 = this.c;
                iArr3[i13] = iArr3[i9];
                iArr3[i9] = -1;
                return;
            }
            i12 = this.c[i11];
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.f6184a, -1);
        Arrays.fill(this.f6185b, -1);
        Arrays.fill(this.c, 0, this.size, -1);
        Arrays.fill(this.d, 0, this.size, -1);
        Arrays.fill(this.f6188g, 0, this.size, -1);
        Arrays.fill(this.f6189h, 0, this.size, -1);
        this.size = 0;
        this.f6186e = -2;
        this.f6187f = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findEntryByKey(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return findEntryByValue(obj) != -1;
    }

    public final void d(int i9, int i10) {
        com.google.common.base.y.g(i9 != -1);
        int iA = a(i10);
        int[] iArr = this.f6185b;
        int i11 = iArr[iA];
        if (i11 == i9) {
            int[] iArr2 = this.d;
            iArr[iA] = iArr2[i9];
            iArr2[i9] = -1;
            return;
        }
        int i12 = this.d[i11];
        while (true) {
            int i13 = i11;
            i11 = i12;
            if (i11 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.values[i9]);
            }
            if (i11 == i9) {
                int[] iArr3 = this.d;
                iArr3[i13] = iArr3[i9];
                iArr3[i9] = -1;
                return;
            }
            i12 = this.d[i11];
        }
    }

    public final void e(int i9) {
        int[] iArr = this.c;
        if (iArr.length < i9) {
            int iC = x2.c(iArr.length, i9);
            this.keys = (K[]) Arrays.copyOf(this.keys, iC);
            this.values = (V[]) Arrays.copyOf(this.values, iC);
            int[] iArr2 = this.c;
            int length = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr2, iC);
            Arrays.fill(iArrCopyOf, length, iC, -1);
            this.c = iArrCopyOf;
            int[] iArr3 = this.d;
            int length2 = iArr3.length;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, iC);
            Arrays.fill(iArrCopyOf2, length2, iC, -1);
            this.d = iArrCopyOf2;
            int[] iArr4 = this.f6188g;
            int length3 = iArr4.length;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr4, iC);
            Arrays.fill(iArrCopyOf3, length3, iC, -1);
            this.f6188g = iArrCopyOf3;
            int[] iArr5 = this.f6189h;
            int length4 = iArr5.length;
            int[] iArrCopyOf4 = Arrays.copyOf(iArr5, iC);
            Arrays.fill(iArrCopyOf4, length4, iC, -1);
            this.f6189h = iArrCopyOf4;
        }
        if (this.f6184a.length < i9) {
            int iT = u6.t(i9, 1.0d);
            this.f6184a = b(iT);
            this.f6185b = b(iT);
            for (int i10 = 0; i10 < this.size; i10++) {
                int iA = a(u6.c0(this.keys[i10]));
                int[] iArr6 = this.c;
                int[] iArr7 = this.f6184a;
                iArr6[i10] = iArr7[iA];
                iArr7[iA] = i10;
                int iA2 = a(u6.c0(this.values[i10]));
                int[] iArr8 = this.d;
                int[] iArr9 = this.f6185b;
                iArr8[i10] = iArr9[iA2];
                iArr9[iA2] = i10;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        p2 p2Var = this.f6192p;
        if (p2Var != null) {
            return p2Var;
        }
        p2 p2Var2 = new p2(this, 0);
        this.f6192p = p2Var2;
        return p2Var2;
    }

    public final void f(int i9, int i10) {
        com.google.common.base.y.g(i9 != -1);
        int iA = a(i10);
        int[] iArr = this.c;
        int[] iArr2 = this.f6184a;
        iArr[i9] = iArr2[iA];
        iArr2[iA] = i9;
    }

    public int findEntry(Object obj, int i9, int[] iArr, int[] iArr2, Object[] objArr) {
        int i10 = iArr[a(i9)];
        while (i10 != -1) {
            if (Objects.equals(objArr[i10], obj)) {
                return i10;
            }
            i10 = iArr2[i10];
        }
        return -1;
    }

    public int findEntryByKey(Object obj) {
        return findEntryByKey(obj, u6.c0(obj));
    }

    public int findEntryByValue(Object obj) {
        return findEntryByValue(obj, u6.c0(obj));
    }

    @Override // com.google.common.collect.v0
    public V forcePut(K k3, V v5) {
        return put(k3, v5, true);
    }

    public final void g(int i9, int i10) {
        com.google.common.base.y.g(i9 != -1);
        int iA = a(i10);
        int[] iArr = this.d;
        int[] iArr2 = this.f6185b;
        iArr[i9] = iArr2[iA];
        iArr2[iA] = i9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iFindEntryByKey = findEntryByKey(obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    public K getInverse(Object obj) {
        int iFindEntryByValue = findEntryByValue(obj);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    public final void h(int i9, int i10, int i11) {
        int i12;
        int i13;
        com.google.common.base.y.g(i9 != -1);
        c(i9, i10);
        d(i9, i11);
        k(this.f6188g[i9], this.f6189h[i9]);
        int i14 = this.size - 1;
        if (i14 != i9) {
            int i15 = this.f6188g[i14];
            int i16 = this.f6189h[i14];
            k(i15, i9);
            k(i9, i16);
            K[] kArr = this.keys;
            K k3 = kArr[i14];
            V[] vArr = this.values;
            V v5 = vArr[i14];
            kArr[i9] = k3;
            vArr[i9] = v5;
            int iA = a(u6.c0(k3));
            int[] iArr = this.f6184a;
            int i17 = iArr[iA];
            if (i17 == i14) {
                iArr[iA] = i9;
            } else {
                int i18 = this.c[i17];
                while (true) {
                    i12 = i17;
                    i17 = i18;
                    if (i17 == i14) {
                        break;
                    } else {
                        i18 = this.c[i17];
                    }
                }
                this.c[i12] = i9;
            }
            int[] iArr2 = this.c;
            iArr2[i9] = iArr2[i14];
            iArr2[i14] = -1;
            int iA2 = a(u6.c0(v5));
            int[] iArr3 = this.f6185b;
            int i19 = iArr3[iA2];
            if (i19 == i14) {
                iArr3[iA2] = i9;
            } else {
                int i20 = this.d[i19];
                while (true) {
                    i13 = i19;
                    i19 = i20;
                    if (i19 == i14) {
                        break;
                    } else {
                        i20 = this.d[i19];
                    }
                }
                this.d[i13] = i9;
            }
            int[] iArr4 = this.d;
            iArr4[i9] = iArr4[i14];
            iArr4[i14] = -1;
        }
        K[] kArr2 = this.keys;
        int i21 = this.size;
        kArr2[i21 - 1] = null;
        this.values[i21 - 1] = null;
        this.size = i21 - 1;
        this.modCount++;
    }

    public final void i(Object obj, int i9, boolean z10) {
        int i10;
        com.google.common.base.y.g(i9 != -1);
        int iC0 = u6.c0(obj);
        int iFindEntryByKey = findEntryByKey(obj, iC0);
        int i11 = this.f6187f;
        if (iFindEntryByKey == -1) {
            i10 = -2;
        } else {
            if (!z10) {
                throw new IllegalArgumentException("Key already present in map: " + obj);
            }
            i11 = this.f6188g[iFindEntryByKey];
            i10 = this.f6189h[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iC0);
            if (i9 == this.size) {
                i9 = iFindEntryByKey;
            }
        }
        if (i11 == i9) {
            i11 = this.f6188g[i9];
        } else if (i11 == this.size) {
            i11 = iFindEntryByKey;
        }
        if (i10 == i9) {
            iFindEntryByKey = this.f6189h[i9];
        } else if (i10 != this.size) {
            iFindEntryByKey = i10;
        }
        k(this.f6188g[i9], this.f6189h[i9]);
        c(i9, u6.c0(this.keys[i9]));
        ((K[]) this.keys)[i9] = obj;
        f(i9, u6.c0(obj));
        k(i11, i9);
        k(i9, iFindEntryByKey);
    }

    public void init(int i9) {
        u6.o(i9, "expectedSize");
        int iT = u6.t(i9, 1.0d);
        this.size = 0;
        this.keys = (K[]) new Object[i9];
        this.values = (V[]) new Object[i9];
        this.f6184a = b(iT);
        this.f6185b = b(iT);
        this.c = b(i9);
        this.d = b(i9);
        this.f6186e = -2;
        this.f6187f = -2;
        this.f6188g = b(i9);
        this.f6189h = b(i9);
    }

    @Override // com.google.common.collect.v0
    public v0 inverse() {
        v0 v0Var = this.f6193r;
        if (v0Var != null) {
            return v0Var;
        }
        Inverse inverse = new Inverse(this);
        this.f6193r = inverse;
        return inverse;
    }

    public final void j(Object obj, int i9, boolean z10) {
        com.google.common.base.y.g(i9 != -1);
        int iC0 = u6.c0(obj);
        int iFindEntryByValue = findEntryByValue(obj, iC0);
        if (iFindEntryByValue != -1) {
            if (!z10) {
                throw new IllegalArgumentException("Value already present in map: " + obj);
            }
            removeEntryValueHashKnown(iFindEntryByValue, iC0);
            if (i9 == this.size) {
                i9 = iFindEntryByValue;
            }
        }
        d(i9, u6.c0(this.values[i9]));
        ((V[]) this.values)[i9] = obj;
        g(i9, iC0);
    }

    public final void k(int i9, int i10) {
        if (i9 == -2) {
            this.f6186e = i10;
        } else {
            this.f6189h[i9] = i10;
        }
        if (i10 == -2) {
            this.f6187f = i9;
        } else {
            this.f6188g[i10] = i9;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        p2 p2Var = this.f6190i;
        if (p2Var != null) {
            return p2Var;
        }
        p2 p2Var2 = new p2(this, 1);
        this.f6190i = p2Var2;
        return p2Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k3, V v5) {
        return put(k3, v5, false);
    }

    public K putInverse(V v5, K k3, boolean z10) {
        int iC0 = u6.c0(v5);
        int iFindEntryByValue = findEntryByValue(v5, iC0);
        if (iFindEntryByValue != -1) {
            K k6 = this.keys[iFindEntryByValue];
            if (Objects.equals(k6, k3)) {
                return k3;
            }
            i(k3, iFindEntryByValue, z10);
            return k6;
        }
        int i9 = this.f6187f;
        int iC1 = u6.c0(k3);
        int iFindEntryByKey = findEntryByKey(k3, iC1);
        if (!z10) {
            com.google.common.base.y.i(iFindEntryByKey == -1, "Key already present: %s", k3);
        } else if (iFindEntryByKey != -1) {
            i9 = this.f6188g[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iC1);
        }
        e(this.size + 1);
        K[] kArr = this.keys;
        int i10 = this.size;
        kArr[i10] = k3;
        this.values[i10] = v5;
        f(i10, iC1);
        g(this.size, iC0);
        int i11 = i9 == -2 ? this.f6186e : this.f6189h[i9];
        k(i9, this.size);
        k(this.size, i11);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iC0 = u6.c0(obj);
        int iFindEntryByKey = findEntryByKey(obj, iC0);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v5 = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iC0);
        return v5;
    }

    public void removeEntry(int i9) {
        removeEntryKeyHashKnown(i9, u6.c0(this.keys[i9]));
    }

    public void removeEntryKeyHashKnown(int i9, int i10) {
        h(i9, i10, u6.c0(this.values[i9]));
    }

    public void removeEntryValueHashKnown(int i9, int i10) {
        h(i9, u6.c0(this.keys[i9]), i10);
    }

    public K removeInverse(Object obj) {
        int iC0 = u6.c0(obj);
        int iFindEntryByValue = findEntryByValue(obj, iC0);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k3 = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iC0);
        return k3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public static <K, V> HashBiMap<K, V> create(int i9) {
        HashBiMap<K, V> hashBiMap = new HashBiMap<>();
        hashBiMap.init(i9);
        return hashBiMap;
    }

    public int findEntryByKey(Object obj, int i9) {
        return findEntry(obj, i9, this.f6184a, this.c, this.keys);
    }

    public int findEntryByValue(Object obj, int i9) {
        return findEntry(obj, i9, this.f6185b, this.d, this.values);
    }

    public V put(K k3, V v5, boolean z10) {
        int iC0 = u6.c0(k3);
        int iFindEntryByKey = findEntryByKey(k3, iC0);
        if (iFindEntryByKey != -1) {
            V v7 = this.values[iFindEntryByKey];
            if (Objects.equals(v7, v5)) {
                return v5;
            }
            j(v5, iFindEntryByKey, z10);
            return v7;
        }
        int iC1 = u6.c0(v5);
        int iFindEntryByValue = findEntryByValue(v5, iC1);
        if (!z10) {
            com.google.common.base.y.i(iFindEntryByValue == -1, "Value already present: %s", v5);
        } else if (iFindEntryByValue != -1) {
            removeEntryValueHashKnown(iFindEntryByValue, iC1);
        }
        e(this.size + 1);
        K[] kArr = this.keys;
        int i9 = this.size;
        kArr[i9] = k3;
        this.values[i9] = v5;
        f(i9, iC0);
        g(this.size, iC1);
        k(this.f6187f, this.size);
        k(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        p2 p2Var = this.f6191j;
        if (p2Var != null) {
            return p2Var;
        }
        p2 p2Var2 = new p2(this, 2);
        this.f6191j = p2Var2;
        return p2Var2;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }
}
