package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedSortedSetMultimap<K, V> extends Synchronized$SynchronizedSetMultimap<K, V> implements y7 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedSetMultimap(y7 y7Var, Object obj) {
        super(y7Var, obj);
    }

    @Override // com.google.common.collect.y7
    public Comparator<? super V> valueComparator() {
        Comparator<? super V> comparatorValueComparator;
        synchronized (this.mutex) {
            comparatorValueComparator = delegate().valueComparator();
        }
        return comparatorValueComparator;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public SortedSet<V> get(K k3) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().get((Object) k3), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public SortedSet<V> removeAll(Object obj) {
        SortedSet<V> sortedSetRemoveAll;
        synchronized (this.mutex) {
            sortedSetRemoveAll = delegate().removeAll(obj);
        }
        return sortedSetRemoveAll;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.t6
    public SortedSet<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        SortedSet<V> sortedSetReplaceValues;
        synchronized (this.mutex) {
            sortedSetReplaceValues = delegate().replaceValues((Object) k3, (Iterable) iterable);
        }
        return sortedSetReplaceValues;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.Synchronized$SynchronizedObject
    public y7 delegate() {
        return (y7) super.delegate();
    }
}
