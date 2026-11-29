package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class x7 extends j6 implements NavigableSet, SortedSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w7 f6540b;

    public x7(w7 w7Var) {
        super(1);
        this.f6540b = w7Var;
    }

    @Override // com.google.common.collect.j6
    public final a7 b() {
        return this.f6540b;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return u6.b(this.f6540b.tailMultiset(obj, BoundType.CLOSED).firstEntry());
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f6540b.comparator();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((x7) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new x7(this.f6540b.descendingMultiset());
    }

    @Override // java.util.SortedSet
    public final Object first() {
        z6 z6VarFirstEntry = this.f6540b.firstEntry();
        if (z6VarFirstEntry != null) {
            return z6VarFirstEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return u6.b(this.f6540b.headMultiset(obj, BoundType.CLOSED).lastEntry());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return this.f6540b.headMultiset(obj, BoundType.OPEN).elementSet();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return u6.b(this.f6540b.tailMultiset(obj, BoundType.OPEN).firstEntry());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final Iterator iterator() {
        return new l0(this.f6540b.entrySet().iterator(), 3);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        z6 z6VarLastEntry = this.f6540b.lastEntry();
        if (z6VarLastEntry != null) {
            return z6VarLastEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return u6.b(this.f6540b.headMultiset(obj, BoundType.OPEN).lastEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return u6.b(this.f6540b.pollFirstEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return u6.b(this.f6540b.pollLastEntry());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return this.f6540b.subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return this.f6540b.tailMultiset(obj, BoundType.CLOSED).elementSet();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z10) {
        return new x7(this.f6540b.headMultiset(obj, BoundType.forBoolean(z10)));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        return new x7(this.f6540b.subMultiset(obj, BoundType.forBoolean(z10), obj2, BoundType.forBoolean(z11)));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z10) {
        return new x7(this.f6540b.tailMultiset(obj, BoundType.forBoolean(z10)));
    }
}
