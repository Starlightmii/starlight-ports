package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class Multimaps$UnmodifiableSetMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements s7 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableSetMultimap(s7 s7Var) {
        super(s7Var);
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public Set<Map.Entry<K, V>> entries() {
        return new r6(Collections.unmodifiableSet(delegate().entries()));
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public Set<V> get(K k3) {
        return Collections.unmodifiableSet(delegate().get((Object) k3));
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public Set<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public Set<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.i2
    public s7 delegate() {
        return (s7) super.delegate();
    }
}
