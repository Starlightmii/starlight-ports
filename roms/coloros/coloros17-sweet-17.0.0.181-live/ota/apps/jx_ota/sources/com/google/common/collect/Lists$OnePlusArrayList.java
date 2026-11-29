package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Lists$OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final E first;
    final E[] rest;

    public Lists$OnePlusArrayList(E e3, E[] eArr) {
        this.first = e3;
        eArr.getClass();
        this.rest = eArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i9) {
        com.google.common.base.y.k(i9, size());
        return i9 == 0 ? this.first : this.rest[i9 - 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return e9.a.W(((long) this.rest.length) + ((long) 1));
    }
}
