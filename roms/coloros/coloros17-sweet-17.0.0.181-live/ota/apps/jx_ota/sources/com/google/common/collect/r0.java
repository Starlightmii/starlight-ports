package com.google.common.collect;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f6474a;

    public r0(ImmutableMap immutableMap) {
        this.f6474a = immutableMap;
    }

    @Override // com.google.common.collect.l6
    public final Iterator a() {
        return new q0(this, this.f6474a.size());
    }

    public abstract String b();

    public abstract Object c(int i9);

    @Override // com.google.common.collect.l6, java.util.AbstractMap, java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f6474a.containsKey(obj);
    }

    public abstract Object d(int i9, Object obj);

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Integer num = (Integer) this.f6474a.get(obj);
        if (num == null) {
            return null;
        }
        return c(num.intValue());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f6474a.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f6474a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        ImmutableMap immutableMap = this.f6474a;
        Integer num = (Integer) immutableMap.get(obj);
        if (num != null) {
            return d(num.intValue(), obj2);
        }
        throw new IllegalArgumentException(b() + " " + obj + " not in " + immutableMap.keySet());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6474a.size();
    }
}
