package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Lists$TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final E first;
    final E[] rest;
    final E second;

    public Lists$TwoPlusArrayList(E e3, E e10, E[] eArr) {
        this.first = e3;
        this.second = e10;
        eArr.getClass();
        this.rest = eArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i9) {
        if (i9 == 0) {
            return this.first;
        }
        if (i9 == 1) {
            return this.second;
        }
        com.google.common.base.y.k(i9, size());
        return this.rest[i9 - 2];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return e9.a.W(((long) this.rest.length) + ((long) 2));
    }
}
