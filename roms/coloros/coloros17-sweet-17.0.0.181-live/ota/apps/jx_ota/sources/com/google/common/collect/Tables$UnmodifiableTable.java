package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class Tables$UnmodifiableTable<R, C, V> extends n2 implements Serializable {
    private static final long serialVersionUID = 0;
    final n8 delegate;

    public Tables$UnmodifiableTable(n8 n8Var) {
        n8Var.getClass();
        this.delegate = n8Var;
    }

    @Override // com.google.common.collect.n8
    public Set<m8> cellSet() {
        return Collections.unmodifiableSet(delegate().cellSet());
    }

    @Override // com.google.common.collect.n8
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public Map<R, V> column(C c) {
        return Collections.unmodifiableMap(delegate().column(c));
    }

    @Override // com.google.common.collect.n8
    public Set<C> columnKeySet() {
        return Collections.unmodifiableSet(delegate().columnKeySet());
    }

    @Override // com.google.common.collect.n8
    public Map<C, Map<R, V>> columnMap() {
        return Collections.unmodifiableMap(u6.k0(delegate().columnMap(), new p3(5)));
    }

    @Override // com.google.common.collect.n8
    public V put(R r6, C c, V v5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public void putAll(n8 n8Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public Map<C, V> row(R r6) {
        return Collections.unmodifiableMap(delegate().row(r6));
    }

    public Set<R> rowKeySet() {
        return Collections.unmodifiableSet(delegate().rowKeySet());
    }

    public Map<R, Map<C, V>> rowMap() {
        return Collections.unmodifiableMap(u6.k0(delegate().rowMap(), new p3(5)));
    }

    @Override // com.google.common.collect.n8
    public Collection<V> values() {
        return Collections.unmodifiableCollection(delegate().values());
    }

    @Override // com.google.common.collect.i2
    public n8 delegate() {
        return this.delegate;
    }
}
