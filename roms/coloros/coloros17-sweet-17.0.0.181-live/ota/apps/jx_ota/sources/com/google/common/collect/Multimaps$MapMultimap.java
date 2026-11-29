package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class Multimaps$MapMultimap<K, V> extends b0 implements s7, Serializable {
    private static final long serialVersionUID = 7845222491160860175L;
    final Map<K, V> map;

    public Multimaps$MapMultimap(Map<K, V> map) {
        map.getClass();
        this.map = map;
    }

    @Override // com.google.common.collect.t6
    public void clear() {
        this.map.clear();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean containsEntry(Object obj, Object obj2) {
        return this.map.entrySet().contains(new AbstractMap.SimpleImmutableEntry(obj, obj2));
    }

    @Override // com.google.common.collect.t6
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // com.google.common.collect.b0
    public Map<K, Collection<V>> createAsMap() {
        return new g8(this);
    }

    public Collection<Map.Entry<K, V>> createEntries() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.b0
    public Set<K> createKeySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.b0
    public a7 createKeys() {
        return new w6(this);
    }

    @Override // com.google.common.collect.b0
    public Collection<V> createValues() {
        return this.map.values();
    }

    @Override // com.google.common.collect.b0
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return this.map.entrySet().iterator();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // com.google.common.collect.t6
    public boolean put(K k3, V v5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean putAll(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean remove(Object obj, Object obj2) {
        return this.map.entrySet().remove(new AbstractMap.SimpleImmutableEntry(obj, obj2));
    }

    @Override // com.google.common.collect.t6
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.t6
    public Set<Map.Entry<K, V>> entries() {
        return this.map.entrySet();
    }

    @Override // com.google.common.collect.t6
    public Set<V> get(K k3) {
        return new y6(this, k3);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean putAll(t6 t6Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.t6
    public Set<V> removeAll(Object obj) {
        HashSet hashSet = new HashSet(2);
        if (!this.map.containsKey(obj)) {
            return hashSet;
        }
        hashSet.add(this.map.remove(obj));
        return hashSet;
    }

    @Override // com.google.common.collect.t6
    public Set<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }
}
