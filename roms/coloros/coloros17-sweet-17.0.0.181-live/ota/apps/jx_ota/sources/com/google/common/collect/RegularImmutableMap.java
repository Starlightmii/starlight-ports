package com.google.common.collect;

import com.allawn.cryptography.noiseprotocol.entity.HandshakePattern;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    final transient Object[] alternatingKeysAndValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f6238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f6239f;

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public final transient ImmutableMap c;
        public final transient Object[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f6240e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final transient int f6241f;

        public EntrySet(ImmutableMap<K, V> immutableMap, Object[] objArr, int i9, int i10) {
            this.c = immutableMap;
            this.d = objArr;
            this.f6240e = i9;
            this.f6241f = i10;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.c.get(key));
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i9) {
            return asList().copyIntoArray(objArr, i9);
        }

        @Override // com.google.common.collect.ImmutableSet
        public ImmutableList<Map.Entry<K, V>> createAsList() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.f6241f;
                }

                @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
                public Object writeReplace() {
                    return super.writeReplace();
                }

                @Override // java.util.List
                public Map.Entry<K, V> get(int i9) {
                    com.google.common.base.y.k(i9, EntrySet.this.f6241f);
                    int i10 = i9 * 2;
                    Object obj = EntrySet.this.d[EntrySet.this.f6240e + i10];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.d[i10 + (EntrySet.this.f6240e ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6241f;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h9 iterator() {
            return asList().iterator();
        }
    }

    public static final class KeySet<K> extends ImmutableSet<K> {
        public final transient ImmutableMap c;
        public final transient ImmutableList d;

        public KeySet(ImmutableMap<K, ?> immutableMap, ImmutableList<K> immutableList) {
            this.c = immutableMap;
            this.d = immutableList;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList<K> asList() {
            return this.d;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.c.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i9) {
            return asList().copyIntoArray(objArr, i9);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h9 iterator() {
            return asList().iterator();
        }
    }

    public static final class KeysOrValuesAsList extends ImmutableList<Object> {
        public final transient Object[] c;
        public final transient int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f6242e;

        public KeysOrValuesAsList(Object[] objArr, int i9, int i10) {
            this.c = objArr;
            this.d = i9;
            this.f6242e = i10;
        }

        @Override // java.util.List
        public Object get(int i9) {
            com.google.common.base.y.k(i9, this.f6242e);
            Object obj = this.c[(i9 * 2) + this.d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6242e;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public RegularImmutableMap(Object obj, Object[] objArr, int i9) {
        this.f6238e = obj;
        this.alternatingKeysAndValues = objArr;
        this.f6239f = i9;
    }

    public static Object a(Object[] objArr, int i9, int i10, int i11) {
        d3 d3Var = null;
        if (i9 == 1) {
            Objects.requireNonNull(objArr[i11]);
            Objects.requireNonNull(objArr[i11 ^ 1]);
            return null;
        }
        int i12 = i10 - 1;
        int i13 = -1;
        if (i10 <= 128) {
            byte[] bArr = new byte[i10];
            Arrays.fill(bArr, (byte) -1);
            int i14 = 0;
            for (int i15 = 0; i15 < i9; i15++) {
                int i16 = (i15 * 2) + i11;
                int i17 = (i14 * 2) + i11;
                Object obj = objArr[i16];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj2);
                int iB0 = u6.b0(obj.hashCode());
                while (true) {
                    int i18 = iB0 & i12;
                    int i19 = bArr[i18] & 255;
                    if (i19 == 255) {
                        bArr[i18] = (byte) i17;
                        if (i14 < i15) {
                            objArr[i17] = obj;
                            objArr[i17 ^ 1] = obj2;
                        }
                        i14++;
                        break;
                    }
                    if (obj.equals(objArr[i19])) {
                        int i20 = i19 ^ 1;
                        Object obj3 = objArr[i20];
                        Objects.requireNonNull(obj3);
                        d3Var = new d3(obj, obj2, obj3);
                        objArr[i20] = obj2;
                        break;
                    }
                    iB0 = i18 + 1;
                }
            }
            return i14 == i9 ? bArr : new Object[]{bArr, Integer.valueOf(i14), d3Var};
        }
        if (i10 <= 32768) {
            short[] sArr = new short[i10];
            Arrays.fill(sArr, (short) -1);
            int i21 = 0;
            for (int i22 = 0; i22 < i9; i22++) {
                int i23 = (i22 * 2) + i11;
                int i24 = (i21 * 2) + i11;
                Object obj4 = objArr[i23];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i23 ^ 1];
                Objects.requireNonNull(obj5);
                int iB1 = u6.b0(obj4.hashCode());
                while (true) {
                    int i25 = iB1 & i12;
                    int i26 = sArr[i25] & HandshakePattern.NULL;
                    if (i26 == 65535) {
                        sArr[i25] = (short) i24;
                        if (i21 < i22) {
                            objArr[i24] = obj4;
                            objArr[i24 ^ 1] = obj5;
                        }
                        i21++;
                        break;
                    }
                    if (obj4.equals(objArr[i26])) {
                        int i27 = i26 ^ 1;
                        Object obj6 = objArr[i27];
                        Objects.requireNonNull(obj6);
                        d3Var = new d3(obj4, obj5, obj6);
                        objArr[i27] = obj5;
                        break;
                    }
                    iB1 = i25 + 1;
                }
            }
            return i21 == i9 ? sArr : new Object[]{sArr, Integer.valueOf(i21), d3Var};
        }
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        int i28 = 0;
        int i29 = 0;
        while (i28 < i9) {
            int i30 = (i28 * 2) + i11;
            int i31 = (i29 * 2) + i11;
            Object obj7 = objArr[i30];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i30 ^ 1];
            Objects.requireNonNull(obj8);
            int iB2 = u6.b0(obj7.hashCode());
            while (true) {
                int i32 = iB2 & i12;
                int i33 = iArr[i32];
                if (i33 == i13) {
                    iArr[i32] = i31;
                    if (i29 < i28) {
                        objArr[i31] = obj7;
                        objArr[i31 ^ 1] = obj8;
                    }
                    i29++;
                    break;
                }
                if (obj7.equals(objArr[i33])) {
                    int i34 = i33 ^ 1;
                    Object obj9 = objArr[i34];
                    Objects.requireNonNull(obj9);
                    d3Var = new d3(obj7, obj8, obj9);
                    objArr[i34] = obj8;
                    break;
                }
                iB2 = i32 + 1;
                i13 = -1;
            }
            i28++;
            i13 = -1;
        }
        return i29 == i9 ? iArr : new Object[]{iArr, Integer.valueOf(i29), d3Var};
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i9, Object[] objArr) {
        return create(i9, objArr, null);
    }

    public static Object createHashTableOrThrow(Object[] objArr, int i9, int i10, int i11) {
        Object objA = a(objArr, i9, i10, i11);
        if (objA instanceof Object[]) {
            throw ((d3) ((Object[]) objA)[2]).a();
        }
        return objA;
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.f6239f);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<K> createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.f6239f));
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableCollection<V> createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.f6239f);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v5 = (V) get(this.f6238e, this.alternatingKeysAndValues, this.f6239f, 0, obj);
        if (v5 == null) {
            return null;
        }
        return v5;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f6239f;
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i9, Object[] objArr, e3 e3Var) {
        if (i9 == 0) {
            return (RegularImmutableMap) EMPTY;
        }
        if (i9 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new RegularImmutableMap<>(null, objArr, 1);
        }
        com.google.common.base.y.m(i9, objArr.length >> 1);
        Object objA = a(objArr, i9, ImmutableSet.chooseTableSize(i9), 0);
        if (objA instanceof Object[]) {
            Object[] objArr2 = (Object[]) objA;
            d3 d3Var = (d3) objArr2[2];
            if (e3Var == null) {
                throw d3Var.a();
            }
            e3Var.c = d3Var;
            Object obj = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objA = obj;
            i9 = iIntValue;
        }
        return new RegularImmutableMap<>(objA, objArr, i9);
    }

    public static Object get(Object obj, Object[] objArr, int i9, int i10, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i9 == 1) {
            Object obj3 = objArr[i10];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i10 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB0 = u6.b0(obj2.hashCode());
            while (true) {
                int i11 = iB0 & length;
                int i12 = bArr[i11] & 255;
                if (i12 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i12])) {
                    return objArr[i12 ^ 1];
                }
                iB0 = i11 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB1 = u6.b0(obj2.hashCode());
            while (true) {
                int i13 = iB1 & length2;
                int i14 = sArr[i13] & HandshakePattern.NULL;
                if (i14 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i14])) {
                    return objArr[i14 ^ 1];
                }
                iB1 = i13 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB2 = u6.b0(obj2.hashCode());
            while (true) {
                int i15 = iB2 & length3;
                int i16 = iArr[i15];
                if (i16 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i16])) {
                    return objArr[i16 ^ 1];
                }
                iB2 = i15 + 1;
            }
        }
    }
}
