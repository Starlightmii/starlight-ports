package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class u8 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f6506a;

    public u8(Iterator it) {
        it.getClass();
        this.f6506a = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6506a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f6506a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6506a.remove();
    }
}
