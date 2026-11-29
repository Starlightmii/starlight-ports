package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class ReverseOrdering<T> extends j7 implements Serializable {
    private static final long serialVersionUID = 0;
    final j7 forwardOrder;

    public ReverseOrdering(j7 j7Var) {
        j7Var.getClass();
        this.forwardOrder = j7Var;
    }

    @Override // java.util.Comparator
    public int compare(T t4, T t6) {
        return this.forwardOrder.compare(t6, t4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.forwardOrder.equals(((ReverseOrdering) obj).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E max(E e3, E e10) {
        return (E) this.forwardOrder.min(e3, e10);
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E min(E e3, E e10) {
        return (E) this.forwardOrder.max(e3, e10);
    }

    @Override // com.google.common.collect.j7
    public <S extends T> j7 reverse() {
        return this.forwardOrder;
    }

    public String toString() {
        return this.forwardOrder + ".reverse()";
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E max(E e3, E e10, E e11, E... eArr) {
        return (E) this.forwardOrder.min(e3, e10, e11, eArr);
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E min(E e3, E e10, E e11, E... eArr) {
        return (E) this.forwardOrder.max(e3, e10, e11, eArr);
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E max(Iterator<E> it) {
        return (E) this.forwardOrder.min(it);
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E min(Iterator<E> it) {
        return (E) this.forwardOrder.max(it);
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E max(Iterable<E> iterable) {
        return (E) this.forwardOrder.min(iterable);
    }

    @Override // com.google.common.collect.j7
    public <E extends T> E min(Iterable<E> iterable) {
        return (E) this.forwardOrder.max(iterable);
    }
}
