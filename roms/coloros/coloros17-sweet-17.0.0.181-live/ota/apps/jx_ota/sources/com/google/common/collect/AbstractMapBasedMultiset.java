package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
abstract class AbstractMapBasedMultiset<E> extends e0 implements Serializable {
    private static final long serialVersionUID = 0;
    transient f7 backingMap;
    transient long size;

    public AbstractMapBasedMultiset(int i9) {
        this.backingMap = newBackingMap(i9);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i9 = objectInputStream.readInt();
        this.backingMap = newBackingMap(3);
        u6.S(this, objectInputStream, i9);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        u6.p0(this, objectOutputStream);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public final int add(E e3, int i9) {
        if (i9 == 0) {
            return count(e3);
        }
        com.google.common.base.y.e("occurrences cannot be negative: %s", i9, i9 > 0);
        int iF = this.backingMap.f(e3);
        if (iF == -1) {
            this.backingMap.l(i9, e3);
            this.size += (long) i9;
            return 0;
        }
        int iE = this.backingMap.e(iF);
        long j2 = i9;
        long j3 = ((long) iE) + j2;
        com.google.common.base.y.h(j3 <= 2147483647L, "too many occurrences: %s", j3);
        f7 f7Var = this.backingMap;
        com.google.common.base.y.k(iF, f7Var.c);
        f7Var.f6348b[iF] = (int) j3;
        this.size += j2;
        return iE;
    }

    public void addTo(a7 a7Var) {
        a7Var.getClass();
        int iC = this.backingMap.c();
        while (iC >= 0) {
            f7 f7Var = this.backingMap;
            com.google.common.base.y.k(iC, f7Var.c);
            a7Var.add(f7Var.f6347a[iC], this.backingMap.e(iC));
            iC = this.backingMap.j(iC);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.a7
    public final int count(Object obj) {
        return this.backingMap.d(obj);
    }

    @Override // com.google.common.collect.e0
    public final int distinctElements() {
        return this.backingMap.c;
    }

    @Override // com.google.common.collect.e0
    public final Iterator<E> elementIterator() {
        return new w(this, 0);
    }

    @Override // com.google.common.collect.e0
    public final Iterator<z6> entryIterator() {
        return new w(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return u6.H(this);
    }

    public abstract f7 newBackingMap(int i9);

    @Override // com.google.common.collect.a7
    public final int remove(Object obj, int i9) {
        if (i9 == 0) {
            return count(obj);
        }
        com.google.common.base.y.e("occurrences cannot be negative: %s", i9, i9 > 0);
        int iF = this.backingMap.f(obj);
        if (iF == -1) {
            return 0;
        }
        int iE = this.backingMap.e(iF);
        if (iE > i9) {
            f7 f7Var = this.backingMap;
            com.google.common.base.y.k(iF, f7Var.c);
            f7Var.f6348b[iF] = iE - i9;
        } else {
            this.backingMap.n(iF);
            i9 = iE;
        }
        this.size -= (long) i9;
        return iE;
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public final int setCount(E e3, int i9) {
        int iL;
        u6.o(i9, "count");
        f7 f7Var = this.backingMap;
        if (i9 == 0) {
            f7Var.getClass();
            iL = f7Var.m(e3, u6.c0(e3));
        } else {
            iL = f7Var.l(i9, e3);
        }
        this.size += (long) (i9 - iL);
        return iL;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return e9.a.W(this.size);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public final boolean setCount(E e3, int i9, int i10) {
        u6.o(i9, "oldCount");
        u6.o(i10, "newCount");
        int iF = this.backingMap.f(e3);
        if (iF == -1) {
            if (i9 != 0) {
                return false;
            }
            if (i10 > 0) {
                this.backingMap.l(i10, e3);
                this.size += (long) i10;
            }
            return true;
        }
        if (this.backingMap.e(iF) != i9) {
            return false;
        }
        if (i10 == 0) {
            this.backingMap.n(iF);
            this.size -= (long) i9;
        } else {
            f7 f7Var = this.backingMap;
            com.google.common.base.y.k(iF, f7Var.c);
            f7Var.f6348b[iF] = i10;
            this.size += (long) (i10 - i9);
        }
        return true;
    }
}
