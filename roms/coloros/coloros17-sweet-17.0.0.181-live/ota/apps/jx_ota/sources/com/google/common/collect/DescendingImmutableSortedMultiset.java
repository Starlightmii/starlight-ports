package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableSortedMultiset f6175f;

    public DescendingImmutableSortedMultiset(ImmutableSortedMultiset<E> immutableSortedMultiset) {
        this.f6175f = immutableSortedMultiset;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.a7
    public int count(Object obj) {
        return this.f6175f.count(obj);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public z6 firstEntry() {
        return this.f6175f.lastEntry();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public z6 getEntry(int i9) {
        return this.f6175f.entrySet().asList().reverse().get(i9);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.f6175f.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public z6 lastEntry() {
        return this.f6175f.firstEntry();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f6175f.size();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public ImmutableSortedMultiset<E> descendingMultiset() {
        return this.f6175f;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public ImmutableSortedMultiset<E> headMultiset(E e3, BoundType boundType) {
        return this.f6175f.tailMultiset((Object) e3, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.w7
    public ImmutableSortedMultiset<E> tailMultiset(E e3, BoundType boundType) {
        return this.f6175f.headMultiset((Object) e3, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.a7
    public ImmutableSortedSet<E> elementSet() {
        return this.f6175f.elementSet().descendingSet();
    }
}
