package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class Multimaps$UnmodifiableMultimap<K, V> extends g2 implements Serializable {
    private static final long serialVersionUID = 0;
    final t6 delegate;
    transient Collection<Map.Entry<K, V>> entries;
    transient Set<K> keySet;
    transient a7 keys;
    transient Map<K, Collection<V>> map;
    transient Collection<V> values;

    public Multimaps$UnmodifiableMultimap(t6 t6Var) {
        t6Var.getClass();
        this.delegate = t6Var;
    }

    @Override // com.google.common.collect.t6
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.map;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(u6.k0(this.delegate.asMap(), new p3(4)));
        this.map = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    @Override // com.google.common.collect.t6
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.t6
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> r6Var = this.entries;
        if (r6Var == null) {
            Collection collectionEntries = this.delegate.entries();
            r6Var = collectionEntries instanceof Set ? new r6(Collections.unmodifiableSet((Set) collectionEntries)) : new q6(Collections.unmodifiableCollection(collectionEntries));
            this.entries = r6Var;
        }
        return r6Var;
    }

    public Collection<V> get(K k3) {
        return u6.a(this.delegate.get(k3));
    }

    @Override // com.google.common.collect.t6
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.keySet());
        this.keySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // com.google.common.collect.t6
    public a7 keys() {
        a7 a7VarKeys = this.keys;
        if (a7VarKeys == null) {
            a7VarKeys = this.delegate.keys();
            if (!(a7VarKeys instanceof Multisets$UnmodifiableMultiset) && !(a7VarKeys instanceof ImmutableMultiset)) {
                a7VarKeys.getClass();
                a7VarKeys = new Multisets$UnmodifiableMultiset(a7VarKeys);
            }
            this.keys = a7VarKeys;
        }
        return a7VarKeys;
    }

    @Override // com.google.common.collect.t6
    public boolean put(K k3, V v5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.t6
    public boolean putAll(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.t6
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Collection<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.t6
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.delegate.values());
        this.values = collectionUnmodifiableCollection;
        return collectionUnmodifiableCollection;
    }

    @Override // com.google.common.collect.i2
    public t6 delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.t6
    public boolean putAll(t6 t6Var) {
        throw new UnsupportedOperationException();
    }
}
