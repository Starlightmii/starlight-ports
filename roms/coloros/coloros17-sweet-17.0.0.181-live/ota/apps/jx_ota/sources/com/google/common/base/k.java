package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f6030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterable f6031b;
    public final /* synthetic */ l c;

    public k(l lVar, Iterable iterable) {
        this.f6031b = iterable;
        this.c = lVar;
        this.f6030a = iterable.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6030a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.c.convert(this.f6030a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6030a.remove();
    }
}
