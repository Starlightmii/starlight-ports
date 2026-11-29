package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c8 extends s6 {
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StandardTable f6297e;

    public c8(StandardTable standardTable, Object obj) {
        this.f6297e = standardTable;
        obj.getClass();
        this.d = obj;
    }

    @Override // com.google.common.collect.s6
    public final Set a() {
        return new a8(this, 0);
    }

    @Override // com.google.common.collect.s6
    public final Set b() {
        return new k(this);
    }

    @Override // com.google.common.collect.s6
    public final Collection c() {
        return new b8(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f6297e.contains(obj, this.d);
    }

    public final boolean d(com.google.common.base.w wVar) {
        Iterator it = this.f6297e.backingMap.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map map = (Map) entry.getValue();
            Object obj = this.d;
            Object obj2 = map.get(obj);
            if (obj2 != null && wVar.apply(new AbstractMap.SimpleImmutableEntry(entry.getKey(), obj2))) {
                map.remove(obj);
                if (map.isEmpty()) {
                    it.remove();
                }
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.f6297e.get(obj, this.d);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f6297e.put(obj, this.d, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return this.f6297e.remove(obj, this.d);
    }
}
