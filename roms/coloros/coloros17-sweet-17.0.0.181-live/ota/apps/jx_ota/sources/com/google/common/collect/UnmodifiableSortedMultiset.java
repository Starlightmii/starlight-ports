package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes.dex */
final class UnmodifiableSortedMultiset<E> extends Multisets$UnmodifiableMultiset<E> implements w7 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient UnmodifiableSortedMultiset f6264a;

    public UnmodifiableSortedMultiset(w7 w7Var) {
        super(w7Var);
    }

    @Override // com.google.common.collect.w7, com.google.common.collect.u7
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.w7
    public w7 descendingMultiset() {
        UnmodifiableSortedMultiset unmodifiableSortedMultiset = this.f6264a;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.f6264a = this;
        this.f6264a = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.w7
    public z6 firstEntry() {
        return delegate().firstEntry();
    }

    @Override // com.google.common.collect.w7
    public w7 headMultiset(E e3, BoundType boundType) {
        w7 w7VarHeadMultiset = delegate().headMultiset(e3, boundType);
        w7VarHeadMultiset.getClass();
        return new UnmodifiableSortedMultiset(w7VarHeadMultiset);
    }

    @Override // com.google.common.collect.w7
    public z6 lastEntry() {
        return delegate().lastEntry();
    }

    @Override // com.google.common.collect.w7
    public z6 pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w7
    public z6 pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w7
    public w7 subMultiset(E e3, BoundType boundType, E e10, BoundType boundType2) {
        w7 w7VarSubMultiset = delegate().subMultiset(e3, boundType, e10, boundType2);
        w7VarSubMultiset.getClass();
        return new UnmodifiableSortedMultiset(w7VarSubMultiset);
    }

    @Override // com.google.common.collect.w7
    public w7 tailMultiset(E e3, BoundType boundType) {
        w7 w7VarTailMultiset = delegate().tailMultiset(e3, boundType);
        w7VarTailMultiset.getClass();
        return new UnmodifiableSortedMultiset(w7VarTailMultiset);
    }

    @Override // com.google.common.collect.Multisets$UnmodifiableMultiset
    public NavigableSet<E> createElementSet() {
        return u6.m0(delegate().elementSet());
    }

    @Override // com.google.common.collect.Multisets$UnmodifiableMultiset, com.google.common.collect.a7
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.Multisets$UnmodifiableMultiset, com.google.common.collect.c2, com.google.common.collect.i2
    public w7 delegate() {
        return (w7) super.delegate();
    }
}
