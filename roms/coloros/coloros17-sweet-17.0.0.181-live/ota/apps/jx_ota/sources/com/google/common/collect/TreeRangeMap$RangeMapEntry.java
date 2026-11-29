package com.google.common.collect;

import java.lang.Comparable;
import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
final class TreeRangeMap$RangeMapEntry<K extends Comparable, V> extends AbstractMap.SimpleImmutableEntry<Range<K>, V> {
    public TreeRangeMap$RangeMapEntry(Cut<K> cut, Cut<K> cut2, V v5) {
        this(Range.create(cut, cut2), v5);
    }

    public boolean contains(K k3) {
        return ((Range) getKey()).contains(k3);
    }

    public Cut<K> getLowerBound() {
        return (Cut<K>) ((Range) getKey()).lowerBound;
    }

    public Cut<K> getUpperBound() {
        return (Cut<K>) ((Range) getKey()).upperBound;
    }

    public TreeRangeMap$RangeMapEntry(Range<K> range, V v5) {
        super(range, v5);
    }
}
