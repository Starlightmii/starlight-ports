package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n3 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6429b;
    public final /* synthetic */ h9 c;

    public n3(h9 h9Var) {
        this.c = h9Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6428a > 0 || this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6428a <= 0) {
            z6 z6Var = (z6) this.c.next();
            this.f6429b = z6Var.getElement();
            this.f6428a = z6Var.getCount();
        }
        this.f6428a--;
        Object obj = this.f6429b;
        Objects.requireNonNull(obj);
        return obj;
    }
}
