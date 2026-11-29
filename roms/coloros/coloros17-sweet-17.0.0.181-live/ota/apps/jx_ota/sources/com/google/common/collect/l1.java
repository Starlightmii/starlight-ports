package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class l1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6414b;
    public int c = -1;
    public final /* synthetic */ CompactHashSet d;

    public l1(CompactHashSet compactHashSet) {
        this.d = compactHashSet;
        this.f6413a = compactHashSet.c;
        this.f6414b = compactHashSet.firstEntryIndex();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6414b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        CompactHashSet compactHashSet = this.d;
        if (compactHashSet.c != this.f6413a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f6414b;
        this.c = i9;
        Object objAccess$100 = CompactHashSet.access$100(compactHashSet, i9);
        this.f6414b = compactHashSet.getSuccessor(this.f6414b);
        return objAccess$100;
    }

    @Override // java.util.Iterator
    public final void remove() {
        CompactHashSet compactHashSet = this.d;
        if (compactHashSet.c != this.f6413a) {
            throw new ConcurrentModificationException();
        }
        u6.r(this.c >= 0);
        this.f6413a += 32;
        compactHashSet.remove(CompactHashSet.access$100(compactHashSet, this.c));
        this.f6414b = compactHashSet.adjustAfterRemove(this.f6414b, this.c);
        this.c = -1;
    }
}
