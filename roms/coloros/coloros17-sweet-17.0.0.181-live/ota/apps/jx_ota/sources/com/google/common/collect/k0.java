package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 extends e0 implements w7 {
    public transient w7 c;
    private final Comparator<Object> comparator;

    public k0() {
        this(j7.natural());
    }

    public Comparator comparator() {
        return this.comparator;
    }

    public w7 createDescendingMultiset() {
        return new j0(this);
    }

    public abstract Iterator descendingEntryIterator();

    public Iterator<Object> descendingIterator() {
        return u6.H(descendingMultiset());
    }

    public k0(Comparator comparator) {
        comparator.getClass();
        this.comparator = comparator;
    }

    @Override // com.google.common.collect.e0
    public NavigableSet<Object> createElementSet() {
        return new x7(this);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public NavigableSet elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
