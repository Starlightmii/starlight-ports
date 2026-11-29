package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class o6 extends l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k6 f6446b;

    public o6(Map map, k6 k6Var) {
        map.getClass();
        this.f6445a = map;
        k6Var.getClass();
        this.f6446b = k6Var;
    }

    @Override // com.google.common.collect.l6
    public final Iterator a() {
        Iterator it = this.f6445a.entrySet().iterator();
        k6 k6Var = this.f6446b;
        k6Var.getClass();
        return new h4(it, new f6(k6Var, 1), 0);
    }

    @Override // com.google.common.collect.l6, java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f6445a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f6445a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map = this.f6445a;
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return this.f6446b.a(obj2);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f6445a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map map = this.f6445a;
        if (!map.containsKey(obj)) {
            return null;
        }
        return this.f6446b.a(map.remove(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6445a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new k1(this);
    }
}
