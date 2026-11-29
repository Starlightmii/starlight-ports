package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class ReverseNaturalOrdering extends j7 implements Serializable {
    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private ReverseNaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.j7
    public <S extends Comparable<?>> j7 reverse() {
        return j7.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E max(E e3, E e10) {
        return (E) NaturalOrdering.INSTANCE.min(e3, e10);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E min(E e3, E e10) {
        return (E) NaturalOrdering.INSTANCE.max(e3, e10);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E max(E e3, E e10, E e11, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.min(e3, e10, e11, eArr);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E min(E e3, E e10, E e11, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.max(e3, e10, e11, eArr);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E max(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.min(it);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E min(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.max(it);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    @Override // com.google.common.collect.j7
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }
}
