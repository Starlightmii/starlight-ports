package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MultimapBuilder$ArrayListSupplier<V> implements com.google.common.base.e0, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$ArrayListSupplier(int i9) {
        u6.o(i9, "expectedValuesPerKey");
        this.expectedValuesPerKey = i9;
    }

    @Override // com.google.common.base.e0
    public List<V> get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
