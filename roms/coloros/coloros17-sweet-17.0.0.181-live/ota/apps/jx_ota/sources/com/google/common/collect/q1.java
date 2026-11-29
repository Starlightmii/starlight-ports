package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends i2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z6 f6462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f6463b;
    public final /* synthetic */ ConcurrentHashMultiset c;

    public q1(ConcurrentHashMultiset concurrentHashMultiset, p1 p1Var) {
        this.f6463b = p1Var;
        this.c = concurrentHashMultiset;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        return this.f6463b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6463b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        z6 z6Var = (z6) this.f6463b.next();
        this.f6462a = z6Var;
        return z6Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.p("no calls to next() since the last call to remove()", this.f6462a != null);
        this.c.setCount(this.f6462a.getElement(), 0);
        this.f6462a = null;
    }
}
