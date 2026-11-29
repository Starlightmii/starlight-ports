package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class p4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f6455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f6456b;
    public int c;
    public final /* synthetic */ q4 d;

    public p4(q4 q4Var) {
        this.d = q4Var;
        this.f6455a = q4Var.f6467e;
        this.c = q4Var.d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.d.d == this.c) {
            return this.f6455a != null;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.d.d != this.c) {
            throw new ConcurrentModificationException();
        }
        LinkedHashMultimap.ValueEntry valueEntry = this.f6455a;
        if (valueEntry == null) {
            throw new NoSuchElementException();
        }
        V value = valueEntry.getValue();
        this.f6456b = valueEntry;
        this.f6455a = valueEntry.successorInValueSet;
        return value;
    }

    @Override // java.util.Iterator
    public final void remove() {
        q4 q4Var = this.d;
        if (q4Var.d != this.c) {
            throw new ConcurrentModificationException();
        }
        com.google.common.base.y.p("no calls to next() since the last call to remove()", this.f6456b != null);
        q4Var.remove(this.f6456b.getValue());
        this.c = q4Var.d;
        this.f6456b = null;
    }
}
