package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public class p extends k implements SortedSet {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.f6450e = abstractMapBasedMultimap;
    }

    public SortedMap b() {
        return (SortedMap) ((Map) this.f6272b);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new p(this.f6450e, b().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new p(this.f6450e, b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new p(this.f6450e, b().tailMap(obj));
    }
}
