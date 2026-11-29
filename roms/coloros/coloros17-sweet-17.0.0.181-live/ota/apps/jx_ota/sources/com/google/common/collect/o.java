package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public class o extends j implements SortedMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SortedSet f6433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6434g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.f6434g = abstractMapBasedMultimap;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return g().comparator();
    }

    @Override // com.google.common.collect.s6
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SortedSet b() {
        return new p(this.f6434g, g());
    }

    @Override // com.google.common.collect.j, com.google.common.collect.s6, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f6433f;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f6433f = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return g().firstKey();
    }

    public SortedMap g() {
        return (SortedMap) this.d;
    }

    public SortedMap headMap(Object obj) {
        return new o(this.f6434g, g().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return g().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new o(this.f6434g, g().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new o(this.f6434g, g().tailMap(obj));
    }
}
