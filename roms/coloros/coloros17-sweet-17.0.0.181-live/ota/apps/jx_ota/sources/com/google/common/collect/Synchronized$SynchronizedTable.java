package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedTable<R, C, V> extends Synchronized$SynchronizedObject implements n8 {
    public Synchronized$SynchronizedTable(n8 n8Var, Object obj) {
        super(n8Var, obj);
    }

    @Override // com.google.common.collect.n8
    public Set<m8> cellSet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().cellSet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.n8
    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    @Override // com.google.common.collect.n8
    public Map<R, V> column(C c) {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(delegate().column(c), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.n8
    public Set<C> columnKeySet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().columnKeySet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.n8
    public Map<C, Map<R, V>> columnMap() {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(u6.k0(delegate().columnMap(), new l8(this, 1)), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.n8
    public boolean contains(Object obj, Object obj2) {
        boolean zContains;
        synchronized (this.mutex) {
            zContains = delegate().contains(obj, obj2);
        }
        return zContains;
    }

    @Override // com.google.common.collect.n8
    public boolean containsColumn(Object obj) {
        boolean zContainsColumn;
        synchronized (this.mutex) {
            zContainsColumn = delegate().containsColumn(obj);
        }
        return zContainsColumn;
    }

    @Override // com.google.common.collect.n8
    public boolean containsRow(Object obj) {
        boolean zContainsRow;
        synchronized (this.mutex) {
            zContainsRow = delegate().containsRow(obj);
        }
        return zContainsRow;
    }

    @Override // com.google.common.collect.n8
    public boolean containsValue(Object obj) {
        boolean zContainsValue;
        synchronized (this.mutex) {
            zContainsValue = delegate().containsValue(obj);
        }
        return zContainsValue;
    }

    @Override // com.google.common.collect.n8
    public boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        synchronized (this.mutex) {
            zEquals = delegate().equals(obj);
        }
        return zEquals;
    }

    @Override // com.google.common.collect.n8
    public V get(Object obj, Object obj2) {
        V v5;
        synchronized (this.mutex) {
            v5 = (V) delegate().get(obj, obj2);
        }
        return v5;
    }

    @Override // com.google.common.collect.n8
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.n8
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.mutex) {
            zIsEmpty = delegate().isEmpty();
        }
        return zIsEmpty;
    }

    @Override // com.google.common.collect.n8
    public V put(R r6, C c, V v5) {
        V v7;
        synchronized (this.mutex) {
            v7 = (V) delegate().put(r6, c, v5);
        }
        return v7;
    }

    @Override // com.google.common.collect.n8
    public void putAll(n8 n8Var) {
        synchronized (this.mutex) {
            delegate().putAll(n8Var);
        }
    }

    @Override // com.google.common.collect.n8
    public V remove(Object obj, Object obj2) {
        V v5;
        synchronized (this.mutex) {
            v5 = (V) delegate().remove(obj, obj2);
        }
        return v5;
    }

    @Override // com.google.common.collect.n8
    public Map<C, V> row(R r6) {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(delegate().row(r6), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.n8
    public Set<R> rowKeySet() {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().rowKeySet(), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.n8
    public Map<R, Map<C, V>> rowMap() {
        Synchronized$SynchronizedMap synchronized$SynchronizedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedMap = new Synchronized$SynchronizedMap(u6.k0(delegate().rowMap(), new l8(this, 0)), this.mutex);
        }
        return synchronized$SynchronizedMap;
    }

    @Override // com.google.common.collect.n8
    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    @Override // com.google.common.collect.n8
    public Collection<V> values() {
        Synchronized$SynchronizedCollection synchronized$SynchronizedCollection;
        synchronized (this.mutex) {
            synchronized$SynchronizedCollection = new Synchronized$SynchronizedCollection(delegate().values(), this.mutex, null);
        }
        return synchronized$SynchronizedCollection;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedObject
    public n8 delegate() {
        return (n8) super.delegate();
    }
}
