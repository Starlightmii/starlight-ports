package com.google.common.collect;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedListMultimap<K, V> extends Synchronized$SynchronizedMultimap<K, V> implements y4 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedListMultimap(y4 y4Var, Object obj) {
        super(y4Var, obj);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public List<V> get(K k3) {
        List<V> listJ;
        synchronized (this.mutex) {
            listJ = u6.J(delegate().get((Object) k3), this.mutex);
        }
        return listJ;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public List<V> removeAll(Object obj) {
        List<V> listRemoveAll;
        synchronized (this.mutex) {
            listRemoveAll = delegate().removeAll(obj);
        }
        return listRemoveAll;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public List<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        List<V> listReplaceValues;
        synchronized (this.mutex) {
            listReplaceValues = delegate().replaceValues((Object) k3, (Iterable) iterable);
        }
        return listReplaceValues;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.Synchronized$SynchronizedObject
    public y4 delegate() {
        return (y4) super.delegate();
    }
}
