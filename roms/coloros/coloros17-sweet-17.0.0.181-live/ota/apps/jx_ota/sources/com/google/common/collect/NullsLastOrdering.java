package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class NullsLastOrdering<T> extends j7 implements Serializable {
    private static final long serialVersionUID = 0;
    final j7 ordering;

    public NullsLastOrdering(j7 j7Var) {
        this.ordering = j7Var;
    }

    @Override // java.util.Comparator
    public int compare(T t4, T t6) {
        if (t4 == t6) {
            return 0;
        }
        if (t4 == null) {
            return 1;
        }
        if (t6 == null) {
            return -1;
        }
        return this.ordering.compare(t4, t6);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsLastOrdering) {
            return this.ordering.equals(((NullsLastOrdering) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.j7
    public <S extends T> j7 nullsFirst() {
        return this.ordering.nullsFirst();
    }

    @Override // com.google.common.collect.j7
    public <S extends T> j7 nullsLast() {
        return this;
    }

    @Override // com.google.common.collect.j7
    public <S extends T> j7 reverse() {
        return this.ordering.reverse().nullsFirst();
    }

    public String toString() {
        return this.ordering + ".nullsLast()";
    }
}
