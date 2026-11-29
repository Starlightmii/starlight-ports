package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface w7 extends a7, u7 {
    @Override // com.google.common.collect.u7
    Comparator comparator();

    w7 descendingMultiset();

    @Override // com.google.common.collect.a7
    NavigableSet elementSet();

    @Override // com.google.common.collect.a7
    Set entrySet();

    z6 firstEntry();

    w7 headMultiset(Object obj, BoundType boundType);

    z6 lastEntry();

    z6 pollFirstEntry();

    z6 pollLastEntry();

    w7 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    w7 tailMultiset(Object obj, BoundType boundType);
}
