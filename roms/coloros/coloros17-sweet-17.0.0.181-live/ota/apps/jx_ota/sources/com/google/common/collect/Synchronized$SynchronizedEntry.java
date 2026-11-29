package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedEntry<K, V> extends Synchronized$SynchronizedObject implements Map.Entry<K, V> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedEntry(Map.Entry<K, V> entry, Object obj) {
        super(entry, obj);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        boolean zEquals;
        synchronized (this.mutex) {
            zEquals = delegate().equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        K key;
        synchronized (this.mutex) {
            key = delegate().getKey();
        }
        return key;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        V value;
        synchronized (this.mutex) {
            value = delegate().getValue();
        }
        return value;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v5) {
        V value;
        synchronized (this.mutex) {
            value = delegate().setValue(v5);
        }
        return value;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedObject
    public Map.Entry<K, V> delegate() {
        return (Map.Entry) super.delegate();
    }
}
