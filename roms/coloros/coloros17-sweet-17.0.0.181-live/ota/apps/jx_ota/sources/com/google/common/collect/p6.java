package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public final class p6 extends o6 implements SortedMap {
    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return ((SortedMap) this.f6445a).comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return ((SortedMap) this.f6445a).firstKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return new p6(((SortedMap) this.f6445a).headMap(obj), this.f6446b);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return ((SortedMap) this.f6445a).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new p6(((SortedMap) this.f6445a).subMap(obj, obj2), this.f6446b);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new p6(((SortedMap) this.f6445a).tailMap(obj), this.f6446b);
    }
}
