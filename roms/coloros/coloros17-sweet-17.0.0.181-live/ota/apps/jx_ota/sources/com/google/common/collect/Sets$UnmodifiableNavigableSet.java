package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
final class Sets$UnmodifiableNavigableSet<E> extends m2 implements NavigableSet<E>, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Sets$UnmodifiableNavigableSet f6251a;
    private final NavigableSet<E> delegate;
    private final SortedSet<E> unmodifiableDelegate;

    public Sets$UnmodifiableNavigableSet(NavigableSet<E> navigableSet) {
        navigableSet.getClass();
        this.delegate = navigableSet;
        this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e3) {
        return this.delegate.ceiling(e3);
    }

    @Override // java.util.NavigableSet
    public Iterator<E> descendingIterator() {
        return u6.l0(this.delegate.descendingIterator());
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> descendingSet() {
        Sets$UnmodifiableNavigableSet sets$UnmodifiableNavigableSet = this.f6251a;
        if (sets$UnmodifiableNavigableSet != null) {
            return sets$UnmodifiableNavigableSet;
        }
        Sets$UnmodifiableNavigableSet sets$UnmodifiableNavigableSet2 = new Sets$UnmodifiableNavigableSet(this.delegate.descendingSet());
        this.f6251a = sets$UnmodifiableNavigableSet2;
        sets$UnmodifiableNavigableSet2.f6251a = this;
        return sets$UnmodifiableNavigableSet2;
    }

    @Override // java.util.NavigableSet
    public E floor(E e3) {
        return this.delegate.floor(e3);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> headSet(E e3, boolean z10) {
        return u6.m0(this.delegate.headSet(e3, z10));
    }

    @Override // java.util.NavigableSet
    public E higher(E e3) {
        return this.delegate.higher(e3);
    }

    @Override // java.util.NavigableSet
    public E lower(E e3) {
        return this.delegate.lower(e3);
    }

    @Override // java.util.NavigableSet
    public E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public E pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> subSet(E e3, boolean z10, E e10, boolean z11) {
        return u6.m0(this.delegate.subSet(e3, z10, e10, z11));
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> tailSet(E e3, boolean z10) {
        return u6.m0(this.delegate.tailSet(e3, z10));
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
    public SortedSet<E> delegate() {
        return this.unmodifiableDelegate;
    }
}
