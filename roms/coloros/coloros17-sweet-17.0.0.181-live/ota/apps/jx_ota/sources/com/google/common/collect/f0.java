package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends e2 implements NavigableMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient j7 f6334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient h f6335b;
    public transient m6 c;
    public final /* synthetic */ g0 d;

    public f0(g0 g0Var) {
        this.d = g0Var;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return this.d.floorEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return this.d.floorKey(obj);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        j7 j7Var = this.f6334a;
        if (j7Var != null) {
            return j7Var;
        }
        Comparator comparator = this.d.comparator();
        if (comparator == null) {
            comparator = j7.natural();
        }
        j7 j7VarReverse = j7.from(comparator).reverse();
        this.f6334a = j7VarReverse;
        return j7VarReverse;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        return this.d;
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return this.d.navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return this.d;
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public final Set entrySet() {
        h hVar = this.f6335b;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(1, this);
        this.f6335b = hVar2;
        return hVar2;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        return this.d.lastEntry();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.d.lastKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return this.d.ceilingEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return this.d.ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z10) {
        return this.d.tailMap(obj, z10).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return this.d.lowerEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return this.d.lowerKey(obj);
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public final Set keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        return this.d.firstEntry();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.d.firstKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return this.d.higherEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return this.d.higherKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        m6 m6Var = this.c;
        if (m6Var != null) {
            return m6Var;
        }
        m6 m6Var2 = new m6(this);
        this.c = m6Var2;
        return m6Var2;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return this.d.pollLastEntry();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return this.d.pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        return this.d.subMap(obj2, z11, obj, z10).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z10) {
        return this.d.headMap(obj, z10).descendingMap();
    }

    @Override // com.google.common.collect.i2
    public final String toString() {
        return standardToString();
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public final Collection values() {
        return new k1(this);
    }

    @Override // com.google.common.collect.e2, com.google.common.collect.i2
    public final Map delegate() {
        return this.d;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
