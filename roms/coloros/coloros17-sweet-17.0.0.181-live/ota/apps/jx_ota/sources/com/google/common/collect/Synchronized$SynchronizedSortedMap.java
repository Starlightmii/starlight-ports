package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedSortedMap<K, V> extends Synchronized$SynchronizedMap<K, V> implements SortedMap<K, V> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedMap(SortedMap<K, V> sortedMap, Object obj) {
        super(sortedMap, obj);
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        Comparator<? super K> comparator;
        synchronized (this.mutex) {
            comparator = delegate().comparator();
        }
        return comparator;
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        K kFirstKey;
        synchronized (this.mutex) {
            kFirstKey = delegate().firstKey();
        }
        return kFirstKey;
    }

    public SortedMap<K, V> headMap(K k3) {
        Synchronized$SynchronizedSortedMap synchronized$SynchronizedSortedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedMap = new Synchronized$SynchronizedSortedMap(delegate().headMap(k3), this.mutex);
        }
        return synchronized$SynchronizedSortedMap;
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        K kLastKey;
        synchronized (this.mutex) {
            kLastKey = delegate().lastKey();
        }
        return kLastKey;
    }

    public SortedMap<K, V> subMap(K k3, K k6) {
        Synchronized$SynchronizedSortedMap synchronized$SynchronizedSortedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedMap = new Synchronized$SynchronizedSortedMap(delegate().subMap(k3, k6), this.mutex);
        }
        return synchronized$SynchronizedSortedMap;
    }

    public SortedMap<K, V> tailMap(K k3) {
        Synchronized$SynchronizedSortedMap synchronized$SynchronizedSortedMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedMap = new Synchronized$SynchronizedSortedMap(delegate().tailMap(k3), this.mutex);
        }
        return synchronized$SynchronizedSortedMap;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMap, com.google.common.collect.Synchronized$SynchronizedObject
    public SortedMap<K, V> delegate() {
        return (SortedMap) super.delegate();
    }
}
