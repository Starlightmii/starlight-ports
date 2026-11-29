package com.google.common.collect;

import java.util.Collections;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
final class Multimaps$UnmodifiableSortedSetMultimap<K, V> extends Multimaps$UnmodifiableSetMultimap<K, V> implements y7 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableSortedSetMultimap(y7 y7Var) {
        super(y7Var);
    }

    @Override // com.google.common.collect.y7
    public Comparator<? super V> valueComparator() {
        return delegate().valueComparator();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public SortedSet<V> get(K k3) {
        return Collections.unmodifiableSortedSet(delegate().get((Object) k3));
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public SortedSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public SortedSet<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.i2
    public y7 delegate() {
        return (y7) super.delegate();
    }
}
