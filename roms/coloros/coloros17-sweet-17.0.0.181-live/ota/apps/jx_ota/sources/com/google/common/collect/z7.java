package com.google.common.collect;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class z7 extends g8 implements SortedMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StandardRowSortedTable f6566f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(StandardRowSortedTable standardRowSortedTable) {
        super(standardRowSortedTable, 1);
        this.f6566f = standardRowSortedTable;
    }

    @Override // com.google.common.collect.s6
    public final Set b() {
        return new n6(this);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return StandardRowSortedTable.access$100(this.f6566f).comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return StandardRowSortedTable.access$100(this.f6566f).firstKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.f6566f;
        return new StandardRowSortedTable(StandardRowSortedTable.access$100(standardRowSortedTable).headMap(obj), standardRowSortedTable.factory).rowMap();
    }

    @Override // com.google.common.collect.g8, com.google.common.collect.s6, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (SortedSet) super.keySet();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return StandardRowSortedTable.access$100(this.f6566f).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        StandardRowSortedTable standardRowSortedTable = this.f6566f;
        return new StandardRowSortedTable(StandardRowSortedTable.access$100(standardRowSortedTable).subMap(obj, obj2), standardRowSortedTable.factory).rowMap();
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.f6566f;
        return new StandardRowSortedTable(StandardRowSortedTable.access$100(standardRowSortedTable).tailMap(obj), standardRowSortedTable.factory).rowMap();
    }
}
