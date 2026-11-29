package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5237b;
    public final zzah c;

    public a(zzah zzahVar, int i9) {
        int size = zzahVar.size();
        if (i9 < 0 || i9 > size) {
            throw new IndexOutOfBoundsException(hg.c.Z(i9, size, "index"));
        }
        this.f5236a = size;
        this.f5237b = i9;
        this.c = zzahVar;
    }

    public final Object a(int i9) {
        return this.c.get(i9);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f5237b < this.f5236a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5237b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f5237b;
        this.f5237b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5237b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f5237b - 1;
        this.f5237b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5237b - 1;
    }
}
