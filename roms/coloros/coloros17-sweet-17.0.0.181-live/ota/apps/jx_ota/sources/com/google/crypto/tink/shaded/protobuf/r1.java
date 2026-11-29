package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f6873a;

    public r1(s1 s1Var) {
        this.f6873a = s1Var.f6877a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6873a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f6873a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
