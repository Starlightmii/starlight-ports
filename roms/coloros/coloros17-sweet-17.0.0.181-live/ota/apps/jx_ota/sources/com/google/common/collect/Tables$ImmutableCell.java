package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Tables$ImmutableCell<R, C, V> extends t8 implements Serializable {
    private static final long serialVersionUID = 0;
    private final C columnKey;
    private final R rowKey;
    private final V value;

    public Tables$ImmutableCell(R r6, C c, V v5) {
        this.rowKey = r6;
        this.columnKey = c;
        this.value = v5;
    }

    @Override // com.google.common.collect.m8
    public C getColumnKey() {
        return this.columnKey;
    }

    @Override // com.google.common.collect.m8
    public R getRowKey() {
        return this.rowKey;
    }

    @Override // com.google.common.collect.m8
    public V getValue() {
        return this.value;
    }
}
