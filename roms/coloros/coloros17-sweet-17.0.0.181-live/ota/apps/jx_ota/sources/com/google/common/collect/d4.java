package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6306a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f6307b;

    public d4(Iterator it) {
        this.f6307b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6307b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f6307b.next();
        this.f6306a = false;
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        u6.r(!this.f6306a);
        this.f6307b.remove();
    }
}
