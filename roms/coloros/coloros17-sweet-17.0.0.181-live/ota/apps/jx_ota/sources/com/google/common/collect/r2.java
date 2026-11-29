package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class r2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6476b = -1;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f6477e;

    public r2(s2 s2Var) {
        this.f6477e = s2Var;
        this.f6475a = s2Var.f6486a.f6186e;
        HashBiMap hashBiMap = s2Var.f6486a;
        this.c = hashBiMap.modCount;
        this.d = hashBiMap.size;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6477e.f6486a.modCount == this.c) {
            return this.f6475a != -2 && this.d > 0;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f6475a;
        s2 s2Var = this.f6477e;
        Object objA = s2Var.a(i9);
        this.f6476b = this.f6475a;
        this.f6475a = s2Var.f6486a.f6189h[this.f6475a];
        this.d--;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        s2 s2Var = this.f6477e;
        if (s2Var.f6486a.modCount != this.c) {
            throw new ConcurrentModificationException();
        }
        u6.r(this.f6476b != -1);
        s2Var.f6486a.removeEntry(this.f6476b);
        int i9 = this.f6475a;
        HashBiMap hashBiMap = s2Var.f6486a;
        if (i9 == hashBiMap.size) {
            this.f6475a = this.f6476b;
        }
        this.f6476b = -1;
        this.c = hashBiMap.modCount;
    }
}
