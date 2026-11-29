package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends i9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6315b;

    public e(int i9, int i10) {
        com.google.common.base.y.m(i10, i9);
        this.f6314a = i9;
        this.f6315b = i10;
    }

    public abstract Object a(int i9);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6315b < this.f6314a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6315b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f6315b;
        this.f6315b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6315b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f6315b - 1;
        this.f6315b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6315b - 1;
    }
}
