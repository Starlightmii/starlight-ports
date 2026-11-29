package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public interface y7 extends s7 {
    @Override // com.google.common.collect.s7, com.google.common.collect.t6
    SortedSet get(Object obj);

    @Override // com.google.common.collect.s7, com.google.common.collect.t6
    SortedSet removeAll(Object obj);

    @Override // com.google.common.collect.s7, com.google.common.collect.t6
    SortedSet replaceValues(Object obj, Iterable iterable);

    Comparator valueComparator();
}
