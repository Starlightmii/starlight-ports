package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class StandardTable<R, C, V> extends m0 implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    public transient e8 c;
    public transient Map d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient g8 f6254e;
    final com.google.common.base.e0 factory;

    public StandardTable(Map<R, Map<C, V>> map, com.google.common.base.e0 e0Var) {
        this.backingMap = map;
        this.factory = e0Var;
    }

    public static Map access$1000(StandardTable standardTable, Object obj) {
        standardTable.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = standardTable.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    public static boolean access$300(StandardTable standardTable, Object obj, Object obj2, Object obj3) {
        if (obj3 == null) {
            standardTable.getClass();
        } else if (obj3.equals(standardTable.get(obj, obj2))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    public static boolean access$400(StandardTable standardTable, Object obj, Object obj2, Object obj3) {
        boolean z10;
        if (obj3 != null) {
            if (obj3.equals(standardTable.get(obj, obj2))) {
                z10 = true;
            }
            if (z10) {
                return false;
            }
            standardTable.remove(obj, obj2);
            return true;
        }
        standardTable.getClass();
        z10 = false;
        if (z10) {
            return false;
        }
        standardTable.remove(obj, obj2);
        return true;
    }

    @Override // com.google.common.collect.m0
    public Iterator<m8> cellIterator() {
        return new i(this);
    }

    @Override // com.google.common.collect.n8
    public Set<m8> cellSet() {
        Set<m8> set = this.f6422a;
        if (set != null) {
            return set;
        }
        Set<m8> setCreateCellSet = createCellSet();
        this.f6422a = setCreateCellSet;
        return setCreateCellSet;
    }

    @Override // com.google.common.collect.n8
    public void clear() {
        this.backingMap.clear();
    }

    @Override // com.google.common.collect.n8
    public Map<R, V> column(C c) {
        return new c8(this, c);
    }

    @Override // com.google.common.collect.n8
    public Set<C> columnKeySet() {
        e8 e8Var = this.c;
        if (e8Var != null) {
            return e8Var;
        }
        e8 e8Var2 = new e8(this);
        this.c = e8Var2;
        return e8Var2;
    }

    @Override // com.google.common.collect.n8
    public Map<C, Map<R, V>> columnMap() {
        g8 g8Var = this.f6254e;
        if (g8Var != null) {
            return g8Var;
        }
        g8 g8Var2 = new g8(this, 0);
        this.f6254e = g8Var2;
        return g8Var2;
    }

    @Override // com.google.common.collect.n8
    public boolean contains(Object obj, Object obj2) {
        Map map;
        return (obj == null || obj2 == null || (map = (Map) u6.Y(rowMap(), obj)) == null || !u6.X(map, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.n8
    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (u6.X(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.n8
    public boolean containsRow(Object obj) {
        return obj != null && u6.X(this.backingMap, obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsValue(Object obj) {
        if (obj != null) {
            Iterator<V> it = rowMap().values().iterator();
            while (it.hasNext()) {
                if (((Map) it.next()).containsValue(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Iterator<C> createColumnKeyIterator() {
        return new d8(this);
    }

    public Map<R, Map<C, V>> createRowMap() {
        return new g8(this, 1);
    }

    @Override // com.google.common.collect.n8
    public V get(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) u6.Y(rowMap(), obj)) == null) {
            return null;
        }
        return (V) u6.Y(map, obj2);
    }

    @Override // com.google.common.collect.n8
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // com.google.common.collect.n8
    public V put(R r6, C c, V v5) {
        r6.getClass();
        c.getClass();
        v5.getClass();
        Map<C, V> map = this.backingMap.get(r6);
        if (map == null) {
            map = (Map) this.factory.get();
            this.backingMap.put(r6, map);
        }
        return map.put(c, v5);
    }

    @Override // com.google.common.collect.n8
    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) u6.Y(this.backingMap, obj)) == null) {
            return null;
        }
        V v5 = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return v5;
    }

    @Override // com.google.common.collect.n8
    public Map<C, V> row(R r6) {
        return new i8(this, r6);
    }

    @Override // com.google.common.collect.n8
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.n8
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.d;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapCreateRowMap = createRowMap();
        this.d = mapCreateRowMap;
        return mapCreateRowMap;
    }

    @Override // com.google.common.collect.n8
    public int size() {
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // com.google.common.collect.n8
    public Collection<V> values() {
        Collection<V> collection = this.f6423b;
        if (collection != null) {
            return collection;
        }
        Collection<V> collection2 = (Collection<V>) createValues();
        this.f6423b = collection2;
        return collection2;
    }
}
