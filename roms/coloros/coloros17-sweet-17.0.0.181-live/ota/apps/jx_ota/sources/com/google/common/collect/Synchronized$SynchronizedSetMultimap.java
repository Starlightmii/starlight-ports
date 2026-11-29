package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedSetMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements s7 {
    private static final long serialVersionUID = 0;
    transient Set<Map.Entry<K, V>> entrySet;

    public Synchronized$SynchronizedSetMultimap(s7 s7Var, Object obj) {
        super(s7Var, obj);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public Set<Map.Entry<K, V>> entries() {
        Set<Map.Entry<K, V>> set;
        synchronized (this.mutex) {
            try {
                if (this.entrySet == null) {
                    this.entrySet = new Synchronized$SynchronizedSet(delegate().entries(), this.mutex);
                }
                set = this.entrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public Set<V> get(K k3) {
        Synchronized$SynchronizedSet synchronized$SynchronizedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSet = new Synchronized$SynchronizedSet(delegate().get((Object) k3), this.mutex);
        }
        return synchronized$SynchronizedSet;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public Set<V> removeAll(Object obj) {
        Set<V> setRemoveAll;
        synchronized (this.mutex) {
            setRemoveAll = delegate().removeAll(obj);
        }
        return setRemoveAll;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public Set<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        Set<V> setReplaceValues;
        synchronized (this.mutex) {
            setReplaceValues = delegate().replaceValues((Object) k3, (Iterable) iterable);
        }
        return setReplaceValues;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.Synchronized$SynchronizedObject
    public s7 delegate() {
        return (s7) super.delegate();
    }
}
