package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m4 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6426b;

    public m4(Object obj) {
        this.f6425a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f6426b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6426b) {
            throw new NoSuchElementException();
        }
        this.f6426b = true;
        return this.f6425a;
    }
}
