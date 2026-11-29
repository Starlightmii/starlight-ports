package com.google.common.collect;

import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class x implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6529b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f6530e;

    public x(AbstractMapBasedMultiset abstractMapBasedMultiset) {
        this.f6528a = 0;
        this.f6530e = abstractMapBasedMultiset;
        this.f6529b = abstractMapBasedMultiset.backingMap.c();
        this.c = -1;
        this.d = abstractMapBasedMultiset.backingMap.d;
    }

    public abstract Object a(int i9);

    public abstract Object c(int i9);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6528a) {
            case 0:
                if (((AbstractMapBasedMultiset) this.f6530e).backingMap.d == this.d) {
                    return this.f6529b >= 0;
                }
                throw new ConcurrentModificationException();
            default:
                return this.c >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6528a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object objC = c(this.f6529b);
                int i9 = this.f6529b;
                this.c = i9;
                this.f6529b = ((AbstractMapBasedMultiset) this.f6530e).backingMap.j(i9);
                return objC;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f6530e;
                if (compactHashMap.f6162b != this.f6529b) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.c;
                this.d = i10;
                Object objA = a(i10);
                this.c = compactHashMap.getSuccessor(this.c);
                return objA;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6528a) {
            case 0:
                AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) this.f6530e;
                if (abstractMapBasedMultiset.backingMap.d != this.d) {
                    throw new ConcurrentModificationException();
                }
                u6.r(this.c != -1);
                abstractMapBasedMultiset.size -= (long) abstractMapBasedMultiset.backingMap.n(this.c);
                this.f6529b = abstractMapBasedMultiset.backingMap.k(this.f6529b, this.c);
                this.c = -1;
                this.d = abstractMapBasedMultiset.backingMap.d;
                return;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f6530e;
                if (compactHashMap.f6162b != this.f6529b) {
                    throw new ConcurrentModificationException();
                }
                u6.r(this.d >= 0);
                this.f6529b += 32;
                compactHashMap.remove(CompactHashMap.access$100(compactHashMap, this.d));
                this.c = compactHashMap.adjustAfterRemove(this.c, this.d);
                this.d = -1;
                return;
        }
    }

    public x(CompactHashMap compactHashMap) {
        this.f6528a = 1;
        this.f6530e = compactHashMap;
        this.f6529b = compactHashMap.f6162b;
        this.c = compactHashMap.firstEntryIndex();
        this.d = -1;
    }
}
