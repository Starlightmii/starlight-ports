package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    final transient RegularImmutableSortedSet<E> elementSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient long[] f6248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f6249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f6250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f6247i = {0};
    static final ImmutableSortedMultiset<?> NATURAL_EMPTY_MULTISET = new RegularImmutableSortedMultiset(j7.natural());

    public RegularImmutableSortedMultiset(Comparator<? super E> comparator) {
        this.elementSet = ImmutableSortedSet.emptySet(comparator);
        this.f6248f = f6247i;
        this.f6249g = 0;
        this.f6250h = 0;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.a7
    public int count(Object obj) {
        int iIndexOf = this.elementSet.indexOf(obj);
        if (iIndexOf < 0) {
            return 0;
        }
        int i9 = this.f6249g + iIndexOf;
        long[] jArr = this.f6248f;
        return (int) (jArr[i9 + 1] - jArr[i9]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public z6 firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(0);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public z6 getEntry(int i9) {
        E e3 = this.elementSet.asList().get(i9);
        int i10 = this.f6249g + i9;
        long[] jArr = this.f6248f;
        return u6.F((int) (jArr[i10 + 1] - jArr[i10]), e3);
    }

    public ImmutableSortedMultiset<E> getSubMultiset(int i9, int i10) {
        int i11 = this.f6250h;
        com.google.common.base.y.n(i9, i10, i11);
        if (i9 == i10) {
            return ImmutableSortedMultiset.emptyMultiset(comparator());
        }
        if (i9 == 0 && i10 == i11) {
            return this;
        }
        return new RegularImmutableSortedMultiset(this.elementSet.getSubSet(i9, i10), this.f6248f, this.f6249g + i9, i10 - i9);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        if (this.f6249g <= 0) {
            return this.f6250h < this.f6248f.length - 1;
        }
        return true;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public z6 lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(this.f6250h - 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int i9 = this.f6250h;
        int i10 = this.f6249g;
        long[] jArr = this.f6248f;
        return e9.a.W(jArr[i9 + i10] - jArr[i10]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public ImmutableSortedMultiset<E> headMultiset(E e3, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.elementSet;
        boundType.getClass();
        return getSubMultiset(0, regularImmutableSortedSet.headIndex(e3, boundType == BoundType.CLOSED));
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public ImmutableSortedMultiset<E> tailMultiset(E e3, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.elementSet;
        boundType.getClass();
        return getSubMultiset(regularImmutableSortedSet.tailIndex(e3, boundType == BoundType.CLOSED), this.f6250h);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.a7
    public ImmutableSortedSet<E> elementSet() {
        return this.elementSet;
    }

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet<E> regularImmutableSortedSet, long[] jArr, int i9, int i10) {
        this.elementSet = regularImmutableSortedSet;
        this.f6248f = jArr;
        this.f6249g = i9;
        this.f6250h = i10;
    }
}
