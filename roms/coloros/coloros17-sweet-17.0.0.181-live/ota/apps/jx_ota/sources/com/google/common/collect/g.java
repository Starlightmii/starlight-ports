package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f6357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6358b = null;
    public Collection c = null;
    public Iterator d = Iterators$EmptyModifiableIterator.INSTANCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6360f;

    public g(AbstractMapBasedMultimap abstractMapBasedMultimap, int i9) {
        this.f6360f = i9;
        this.f6359e = abstractMapBasedMultimap;
        this.f6357a = abstractMapBasedMultimap.f6157f.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6357a.hasNext() || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f6357a.next();
            this.f6358b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.c = collection;
            this.d = collection.iterator();
        }
        Object obj = this.f6358b;
        Object next = this.d.next();
        switch (this.f6360f) {
            case 0:
                return next;
            default:
                return new AbstractMap.SimpleImmutableEntry(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.d.remove();
        Collection collection = this.c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f6357a.remove();
        }
        AbstractMapBasedMultimap.access$210(this.f6359e);
    }
}
