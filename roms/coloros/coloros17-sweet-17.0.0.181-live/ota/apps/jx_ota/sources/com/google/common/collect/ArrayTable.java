package com.google.common.collect;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayTable<R, C, V> extends m0 implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    public transient t0 c;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;
    public transient t0 d;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;

    public ArrayTable(Iterable iterable, Iterable iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        com.google.common.base.y.g(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = u6.G(immutableListCopyOf);
        this.columnKeyToIndex = u6.G(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    public static m8 access$000(ArrayTable arrayTable, int i9) {
        arrayTable.getClass();
        return new o0(arrayTable, i9);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    public V at(int i9, int i10) {
        com.google.common.base.y.k(i9, this.rowList.size());
        com.google.common.base.y.k(i10, this.columnList.size());
        return this.array[i9][i10];
    }

    @Override // com.google.common.collect.m0
    public Iterator<m8> cellIterator() {
        return new n0(this, size(), 0);
    }

    @Override // com.google.common.collect.n8
    public Set<m8> cellSet() {
        Set<m8> set = this.f6422a;
        if (set != null) {
            return set;
        }
        Set<m8> setCreateCellSet = createCellSet();
        this.f6422a = setCreateCellSet;
        return setCreateCellSet;
    }

    @Override // com.google.common.collect.n8
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public Map<R, V> column(C c) {
        c.getClass();
        Integer num = this.columnKeyToIndex.get(c);
        return num == null ? Collections.emptyMap() : new s0(this, num.intValue(), 0);
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.n8
    public Map<C, Map<R, V>> columnMap() {
        t0 t0Var = this.c;
        if (t0Var != null) {
            return t0Var;
        }
        t0 t0Var2 = new t0(this, 0);
        this.c = t0Var2;
        return t0Var2;
    }

    @Override // com.google.common.collect.n8
    public boolean contains(Object obj, Object obj2) {
        return containsRow(obj) && containsColumn(obj2);
    }

    @Override // com.google.common.collect.n8
    public boolean containsColumn(Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsRow(Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsValue(Object obj) {
        for (V[] vArr : this.array) {
            for (V v5 : vArr) {
                if (Objects.equals(obj, v5)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.n8
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public V erase(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.n8
    public V get(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.n8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.n8
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override // com.google.common.collect.n8
    public V put(R r6, C c, V v5) {
        r6.getClass();
        c.getClass();
        Integer num = this.rowKeyToIndex.get(r6);
        com.google.common.base.y.j(num != null, "Row %s not in %s", r6, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c);
        com.google.common.base.y.j(num2 != null, "Column %s not in %s", c, this.columnList);
        return set(num.intValue(), num2.intValue(), v5);
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.n8
    public void putAll(n8 n8Var) {
        super.putAll(n8Var);
    }

    @Override // com.google.common.collect.n8
    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public Map<C, V> row(R r6) {
        r6.getClass();
        Integer num = this.rowKeyToIndex.get(r6);
        return num == null ? Collections.emptyMap() : new s0(this, num.intValue(), 1);
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.n8
    public Map<R, Map<C, V>> rowMap() {
        t0 t0Var = this.d;
        if (t0Var != null) {
            return t0Var;
        }
        t0 t0Var2 = new t0(this, 1);
        this.d = t0Var2;
        return t0Var2;
    }

    public V set(int i9, int i10, V v5) {
        com.google.common.base.y.k(i9, this.rowList.size());
        com.google.common.base.y.k(i10, this.columnList.size());
        V[] vArr = this.array[i9];
        V v7 = vArr[i10];
        vArr[i10] = v5;
        return v7;
    }

    @Override // com.google.common.collect.n8
    public int size() {
        return this.columnList.size() * this.rowList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i9 = 0; i9 < this.rowList.size(); i9++) {
            V[] vArr2 = this.array[i9];
            System.arraycopy(vArr2, 0, vArr[i9], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.m0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.n8
    public Collection<V> values() {
        Collection<V> collection = this.f6423b;
        if (collection != null) {
            return collection;
        }
        Collection<V> collection2 = (Collection<V>) createValues();
        this.f6423b = collection2;
        return collection2;
    }

    @Override // com.google.common.collect.m0
    public Iterator<V> valuesIterator() {
        return new n0(this, size(), 1);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(n8 n8Var) {
        if (n8Var instanceof ArrayTable) {
            return new ArrayTable<>((ArrayTable) n8Var);
        }
        ArrayTable<R, C, V> arrayTable = new ArrayTable<>(n8Var.rowKeySet(), n8Var.columnKeySet());
        arrayTable.putAll(n8Var);
        return arrayTable;
    }

    @Override // com.google.common.collect.n8
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.n8
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    public ArrayTable(ArrayTable arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i9 = 0; i9 < this.rowList.size(); i9++) {
            V[] vArr2 = arrayTable.array[i9];
            System.arraycopy(vArr2, 0, vArr[i9], 0, vArr2.length);
        }
    }
}
