package com.google.common.collect;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class Multimaps$UnmodifiableListMultimap<K, V> extends Multimaps$UnmodifiableMultimap<K, V> implements y4 {
    private static final long serialVersionUID = 0;

    public Multimaps$UnmodifiableListMultimap(y4 y4Var) {
        super(y4Var);
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public List<V> get(K k3) {
        return Collections.unmodifiableList(delegate().get((Object) k3));
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public List<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.t6
    public List<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.i2
    public y4 delegate() {
        return (y4) super.delegate();
    }
}
