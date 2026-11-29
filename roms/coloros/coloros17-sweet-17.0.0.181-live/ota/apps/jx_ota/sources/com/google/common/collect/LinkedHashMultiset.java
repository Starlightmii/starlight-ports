package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class LinkedHashMultiset<E> extends AbstractMapBasedMultiset<E> {
    public LinkedHashMultiset(int i9) {
        super(i9);
    }

    public static <E> LinkedHashMultiset<E> create() {
        return create(3);
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultiset
    public f7 newBackingMap(int i9) {
        return new g7(i9, 0);
    }

    public static <E> LinkedHashMultiset<E> create(int i9) {
        return new LinkedHashMultiset<>(i9);
    }

    public static <E> LinkedHashMultiset<E> create(Iterable<? extends E> iterable) {
        LinkedHashMultiset<E> linkedHashMultisetCreate = create(iterable instanceof a7 ? ((a7) iterable).elementSet().size() : 11);
        u6.g(linkedHashMultisetCreate, iterable);
        return linkedHashMultisetCreate;
    }
}
