package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c7 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7 f6293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f6294b;
    public z6 c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6296f;

    public c7(a7 a7Var, Iterator it) {
        this.f6293a = a7Var;
        this.f6294b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d > 0 || this.f6294b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.d == 0) {
            z6 z6Var = (z6) this.f6294b.next();
            this.c = z6Var;
            int count = z6Var.getCount();
            this.d = count;
            this.f6295e = count;
        }
        this.d--;
        this.f6296f = true;
        z6 z6Var2 = this.c;
        Objects.requireNonNull(z6Var2);
        return z6Var2.getElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        u6.r(this.f6296f);
        if (this.f6295e == 1) {
            this.f6294b.remove();
        } else {
            z6 z6Var = this.c;
            Objects.requireNonNull(z6Var);
            this.f6293a.remove(z6Var.getElement());
        }
        this.f6295e--;
        this.f6296f = false;
    }
}
