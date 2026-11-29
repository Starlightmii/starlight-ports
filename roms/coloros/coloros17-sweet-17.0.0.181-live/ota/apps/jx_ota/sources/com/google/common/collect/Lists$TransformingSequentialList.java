package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
final class Lists$TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final com.google.common.base.o function;

    public Lists$TransformingSequentialList(List<F> list, com.google.common.base.o oVar) {
        list.getClass();
        this.fromList = list;
        oVar.getClass();
        this.function = oVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public ListIterator<T> listIterator(int i9) {
        return new t4(this, this.fromList.listIterator(i9), 2);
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
