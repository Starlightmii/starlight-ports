package com.google.crypto.tink.shaded.protobuf;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class q1 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListIterator f6870a;

    public q1(s1 s1Var, int i9) {
        this.f6870a = s1Var.f6877a.listIterator(i9);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6870a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6870a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f6870a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6870a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f6870a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6870a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
