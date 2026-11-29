package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public final class v8 extends i8 implements SortedMap {
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient SortedMap f6513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TreeBasedTable f6514g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(TreeBasedTable treeBasedTable, Object obj, Object obj2, Object obj3) {
        super(treeBasedTable, obj);
        this.f6514g = treeBasedTable;
        this.d = obj2;
        this.f6512e = obj3;
        com.google.common.base.y.g(obj2 == null || obj3 == null || treeBasedTable.columnComparator().compare(obj2, obj3) <= 0);
    }

    @Override // com.google.common.collect.i8
    public final Map b() {
        f();
        SortedMap sortedMapTailMap = this.f6513f;
        if (sortedMapTailMap == null) {
            return null;
        }
        Object obj = this.d;
        if (obj != null) {
            sortedMapTailMap = sortedMapTailMap.tailMap(obj);
        }
        Object obj2 = this.f6512e;
        return obj2 != null ? sortedMapTailMap.headMap(obj2) : sortedMapTailMap;
    }

    @Override // com.google.common.collect.i8
    public final void c() {
        f();
        SortedMap sortedMap = this.f6513f;
        if (sortedMap == null || !sortedMap.isEmpty()) {
            return;
        }
        this.f6514g.backingMap.remove(this.f6391a);
        this.f6513f = null;
        this.f6392b = null;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f6514g.columnComparator();
    }

    @Override // com.google.common.collect.i8, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return e(obj) && super.containsKey(obj);
    }

    public final boolean e(Object obj) {
        Object obj2;
        if (obj != null) {
            TreeBasedTable treeBasedTable = this.f6514g;
            Object obj3 = this.d;
            if ((obj3 == null || treeBasedTable.columnComparator().compare(obj3, obj) <= 0) && ((obj2 = this.f6512e) == null || treeBasedTable.columnComparator().compare(obj2, obj) > 0)) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        SortedMap sortedMap = this.f6513f;
        Object obj = this.f6391a;
        TreeBasedTable treeBasedTable = this.f6514g;
        if (sortedMap == null || (sortedMap.isEmpty() && treeBasedTable.backingMap.containsKey(obj))) {
            this.f6513f = (SortedMap) treeBasedTable.backingMap.get(obj);
        }
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        d();
        Map map = this.f6392b;
        if (map != null) {
            return ((SortedMap) map).firstKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        com.google.common.base.y.g(e(obj));
        return new v8(this.f6514g, this.f6391a, this.d, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return new n6(this);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        d();
        Map map = this.f6392b;
        if (map != null) {
            return ((SortedMap) map).lastKey();
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.i8, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        com.google.common.base.y.g(e(obj));
        return super.put(obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        boolean z10;
        obj.getClass();
        if (e(obj)) {
            obj2.getClass();
            if (e(obj2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        com.google.common.base.y.g(z10);
        return new v8(this.f6514g, this.f6391a, obj, obj2);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        com.google.common.base.y.g(e(obj));
        return new v8(this.f6514g, this.f6391a, obj, this.f6512e);
    }
}
