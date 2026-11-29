package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends h2 implements w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient j7 f6394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient x7 f6395b;
    public transient d0 c;
    public final /* synthetic */ k0 d;

    public j0(k0 k0Var) {
        this.d = k0Var;
    }

    @Override // com.google.common.collect.w7, com.google.common.collect.u7
    public final Comparator comparator() {
        j7 j7Var = this.f6394a;
        if (j7Var != null) {
            return j7Var;
        }
        j7 j7VarReverse = j7.from(this.d.comparator()).reverse();
        this.f6394a = j7VarReverse;
        return j7VarReverse;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        return this.d;
    }

    @Override // com.google.common.collect.w7
    public final w7 descendingMultiset() {
        return this.d;
    }

    @Override // com.google.common.collect.a7
    public final Set entrySet() {
        d0 d0Var = this.c;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(this, 1);
        this.c = d0Var2;
        return d0Var2;
    }

    @Override // com.google.common.collect.w7
    public final z6 firstEntry() {
        return this.d.lastEntry();
    }

    @Override // com.google.common.collect.w7
    public final w7 headMultiset(Object obj, BoundType boundType) {
        return this.d.tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.d.descendingIterator();
    }

    @Override // com.google.common.collect.w7
    public final z6 lastEntry() {
        return this.d.firstEntry();
    }

    @Override // com.google.common.collect.w7
    public final z6 pollFirstEntry() {
        return this.d.pollLastEntry();
    }

    @Override // com.google.common.collect.w7
    public final z6 pollLastEntry() {
        return this.d.pollFirstEntry();
    }

    @Override // com.google.common.collect.w7
    public final w7 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return this.d.subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.w7
    public final w7 tailMultiset(Object obj, BoundType boundType) {
        return this.d.headMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public final Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.i2
    public final String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public final Collection delegate() {
        return this.d;
    }

    @Override // com.google.common.collect.a7
    public final NavigableSet elementSet() {
        x7 x7Var = this.f6395b;
        if (x7Var != null) {
            return x7Var;
        }
        x7 x7Var2 = new x7(this);
        this.f6395b = x7Var2;
        return x7Var2;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    @Override // com.google.common.collect.h2, com.google.common.collect.c2, com.google.common.collect.i2
    public final a7 delegate() {
        return this.d;
    }
}
