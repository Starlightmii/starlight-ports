package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    public final class CellSet extends IndexedImmutableSet<m8> {
        public CellSet(q7 q7Var) {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof m8)) {
                return false;
            }
            m8 m8Var = (m8) obj;
            Object obj2 = RegularImmutableTable.this.get(m8Var.getRowKey(), m8Var.getColumnKey());
            return obj2 != null && obj2.equals(m8Var.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableTable.this.size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.IndexedImmutableSet
        public m8 get(int i9) {
            return RegularImmutableTable.this.getCell(i9);
        }
    }

    public final class Values extends ImmutableList<V> {
        public Values(q7 q7Var) {
        }

        @Override // java.util.List
        public V get(int i9) {
            return (V) RegularImmutableTable.this.getValue(i9);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return RegularImmutableTable.this.size();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static RegularImmutableTable a(Iterable iterable, Comparator comparator, Comparator comparator2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m8 m8Var = (m8) it.next();
            linkedHashSet.add(m8Var.getRowKey());
            linkedHashSet2.add(m8Var.getColumnKey());
        }
        return forOrderedComponents(immutableListCopyOf, comparator == null ? ImmutableSet.copyOf((Collection) linkedHashSet) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator, linkedHashSet)), comparator2 == null ? ImmutableSet.copyOf((Collection) linkedHashSet2) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator2, linkedHashSet2)));
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(Iterable<m8> iterable) {
        return a(iterable, null, null);
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forOrderedComponents(ImmutableList<m8> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        return ((long) immutableList.size()) > (((long) immutableSet.size()) * ((long) immutableSet2.size())) / 2 ? new DenseImmutableTable(immutableList, immutableSet, immutableSet2) : new SparseImmutableTable(immutableList, immutableSet, immutableSet2);
    }

    public final void checkNoDuplicate(R r6, C c, V v5, V v7) {
        if (!(v5 == null)) {
            throw new IllegalArgumentException(com.google.common.base.y.y("Duplicate key: (row=%s, column=%s), values: [%s, %s].", r6, c, v7, v5));
        }
    }

    public abstract m8 getCell(int i9);

    public abstract V getValue(int i9);

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.n8
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.ImmutableTable
    public abstract Object writeReplace();

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(List<m8> list, Comparator<? super R> comparator, Comparator<? super C> comparator2) {
        list.getClass();
        if (comparator != null || comparator2 != null) {
            Collections.sort(list, new yd.a(2, comparator, comparator2));
        }
        return a(list, comparator, comparator2);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.m0
    public final ImmutableSet<m8> createCellSet() {
        return isEmpty() ? ImmutableSet.of() : new CellSet(null);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.m0
    public final ImmutableCollection<V> createValues() {
        return isEmpty() ? ImmutableList.of() : new Values(null);
    }
}
