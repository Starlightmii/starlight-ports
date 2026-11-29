package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class Multisets$ImmutableEntry<E> extends b7 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int count;
    private final E element;

    public Multisets$ImmutableEntry(E e3, int i9) {
        this.element = e3;
        this.count = i9;
        u6.o(i9, "count");
    }

    @Override // com.google.common.collect.z6
    public final int getCount() {
        return this.count;
    }

    @Override // com.google.common.collect.z6
    public final E getElement() {
        return this.element;
    }

    public Multisets$ImmutableEntry<E> nextInBucket() {
        return null;
    }
}
