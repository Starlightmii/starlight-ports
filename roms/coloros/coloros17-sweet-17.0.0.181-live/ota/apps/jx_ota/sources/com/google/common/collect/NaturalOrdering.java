package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class NaturalOrdering extends j7 implements Serializable {
    static final NaturalOrdering INSTANCE = new NaturalOrdering();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient j7 f6231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient j7 f6232b;

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.j7
    public <S extends Comparable<?>> j7 nullsFirst() {
        j7 j7Var = this.f6231a;
        if (j7Var != null) {
            return j7Var;
        }
        j7 j7VarNullsFirst = super.nullsFirst();
        this.f6231a = j7VarNullsFirst;
        return j7VarNullsFirst;
    }

    @Override // com.google.common.collect.j7
    public <S extends Comparable<?>> j7 nullsLast() {
        j7 j7Var = this.f6232b;
        if (j7Var != null) {
            return j7Var;
        }
        j7 j7VarNullsLast = super.nullsLast();
        this.f6232b = j7VarNullsLast;
        return j7VarNullsLast;
    }

    @Override // com.google.common.collect.j7
    public <S extends Comparable<?>> j7 reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }
}
