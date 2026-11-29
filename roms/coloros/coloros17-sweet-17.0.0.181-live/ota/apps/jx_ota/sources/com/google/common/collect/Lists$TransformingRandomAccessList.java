package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Lists$TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final com.google.common.base.o function;

    public Lists$TransformingRandomAccessList(List<F> list, com.google.common.base.o oVar) {
        list.getClass();
        this.fromList = list;
        oVar.getClass();
        this.function = oVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i9) {
        return (T) this.function.apply(this.fromList.get(i9));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<T> listIterator(int i9) {
        return new t4(this, this.fromList.listIterator(i9), 1);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i9) {
        return (T) this.function.apply(this.fromList.remove(i9));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i9, int i10) {
        this.fromList.subList(i9, i10).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.fromList.size();
    }
}
