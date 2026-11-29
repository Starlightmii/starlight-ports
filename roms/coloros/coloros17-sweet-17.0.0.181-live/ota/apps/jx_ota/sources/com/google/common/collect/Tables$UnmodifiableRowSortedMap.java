package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
final class Tables$UnmodifiableRowSortedMap<R, C, V> extends Tables$UnmodifiableTable<R, C, V> implements r7 {
    private static final long serialVersionUID = 0;

    public Tables$UnmodifiableRowSortedMap(r7 r7Var) {
        super(r7Var);
    }

    @Override // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.n8
    public SortedSet<R> rowKeySet() {
        return Collections.unmodifiableSortedSet(delegate().rowKeySet());
    }

    @Override // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.n8
    public SortedMap<R, Map<C, V>> rowMap() {
        return Collections.unmodifiableSortedMap(new p6(delegate().rowMap(), new p3(new p3(5))));
    }

    @Override // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.i2
    public r7 delegate() {
        return (r7) super.delegate();
    }
}
