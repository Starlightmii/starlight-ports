package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i8 extends l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f6392b;
    public final /* synthetic */ StandardTable c;

    public i8(StandardTable standardTable, Object obj) {
        this.c = standardTable;
        obj.getClass();
        this.f6391a = obj;
    }

    @Override // com.google.common.collect.l6
    public final Iterator a() {
        d();
        Map map = this.f6392b;
        return map == null ? Iterators$EmptyModifiableIterator.INSTANCE : new h8(this, map.entrySet().iterator());
    }

    public Map b() {
        return (Map) this.c.backingMap.get(this.f6391a);
    }

    public void c() {
        d();
        Map map = this.f6392b;
        if (map == null || !map.isEmpty()) {
            return;
        }
        this.c.backingMap.remove(this.f6391a);
        this.f6392b = null;
    }

    @Override // com.google.common.collect.l6, java.util.AbstractMap, java.util.Map
    public final void clear() {
        d();
        Map map = this.f6392b;
        if (map != null) {
            map.clear();
        }
        c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map map;
        d();
        return (obj == null || (map = this.f6392b) == null || !u6.X(map, obj)) ? false : true;
    }

    public final void d() {
        Map map = this.f6392b;
        if (map == null || (map.isEmpty() && this.c.backingMap.containsKey(this.f6391a))) {
            this.f6392b = b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map;
        d();
        if (obj == null || (map = this.f6392b) == null) {
            return null;
        }
        return u6.Y(map, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        Map map = this.f6392b;
        return (map == null || map.isEmpty()) ? this.c.put(this.f6391a, obj, obj2) : this.f6392b.put(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        d();
        Map map = this.f6392b;
        Object objRemove = null;
        if (map == null) {
            return null;
        }
        try {
            objRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
        }
        c();
        return objRemove;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        d();
        Map map = this.f6392b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
