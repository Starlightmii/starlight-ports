package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class MultimapBuilder$TreeSetSupplier<V> implements com.google.common.base.e0, Serializable {
    private final Comparator<? super V> comparator;

    public MultimapBuilder$TreeSetSupplier(Comparator<? super V> comparator) {
        comparator.getClass();
        this.comparator = comparator;
    }

    @Override // com.google.common.base.e0
    public SortedSet<V> get() {
        return new TreeSet(this.comparator);
    }
}
