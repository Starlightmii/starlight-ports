package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map.Entry f6265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f6266b;
    public final /* synthetic */ AbstractBiMap c;

    public a(AbstractBiMap abstractBiMap, Iterator it) {
        this.f6266b = it;
        this.c = abstractBiMap;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6266b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f6266b.next();
        this.f6265a = entry;
        return new b(this.c, entry, 0);
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.f6265a;
        if (entry == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        Object value = entry.getValue();
        this.f6266b.remove();
        this.c.inverse.f6154a.remove(value);
        this.f6265a = null;
    }
}
