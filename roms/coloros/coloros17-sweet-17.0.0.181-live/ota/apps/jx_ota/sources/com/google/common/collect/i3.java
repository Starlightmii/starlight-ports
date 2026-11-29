package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i3 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h9 f6386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6387b = null;
    public h9 c = i4.d;

    public i3(ImmutableMultimap immutableMultimap) {
        this.f6386a = immutableMultimap.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext() || this.f6386a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f6386a.next();
            this.f6387b = entry.getKey();
            this.c = ((ImmutableCollection) entry.getValue()).iterator();
        }
        Object obj = this.f6387b;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.c.next());
    }
}
