package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f6417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6418b;
    public Object c;

    public l4(Iterator it) {
        it.getClass();
        this.f6417a = it;
    }

    public final Object a() {
        if (!this.f6418b) {
            this.c = this.f6417a.next();
            this.f6418b = true;
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6418b || this.f6417a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f6418b) {
            return this.f6417a.next();
        }
        Object obj = this.c;
        this.f6418b = false;
        this.c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.p("Can't remove after you've peeked at next", !this.f6418b);
        this.f6417a.remove();
    }
}
