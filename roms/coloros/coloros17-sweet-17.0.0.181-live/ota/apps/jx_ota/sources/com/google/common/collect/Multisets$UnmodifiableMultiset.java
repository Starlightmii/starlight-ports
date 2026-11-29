package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class Multisets$UnmodifiableMultiset<E> extends h2 implements Serializable {
    private static final long serialVersionUID = 0;
    final a7 delegate;
    transient Set<E> elementSet;
    transient Set<z6> entrySet;

    public Multisets$UnmodifiableMultiset(a7 a7Var) {
        this.delegate = a7Var;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Queue
    public boolean add(E e3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Set<E> createElementSet() {
        return Collections.unmodifiableSet(this.delegate.elementSet());
    }

    @Override // com.google.common.collect.a7
    public Set<E> elementSet() {
        Set<E> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<E> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    @Override // com.google.common.collect.a7
    public Set<z6> entrySet() {
        Set<z6> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<z6> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
        this.entrySet = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return u6.l0(this.delegate.iterator());
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h2, com.google.common.collect.a7
    public int setCount(E e3, int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h2, com.google.common.collect.a7
    public int add(E e3, int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h2, com.google.common.collect.a7
    public int remove(Object obj, int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h2, com.google.common.collect.a7
    public boolean setCount(E e3, int i9, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public a7 delegate() {
        return this.delegate;
    }
}
