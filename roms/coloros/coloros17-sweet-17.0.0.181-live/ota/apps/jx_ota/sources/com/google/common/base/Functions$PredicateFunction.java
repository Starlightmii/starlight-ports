package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Functions$PredicateFunction<T> implements o, Serializable {
    private static final long serialVersionUID = 0;
    private final w predicate;

    public Functions$PredicateFunction(w wVar, p pVar) {
        wVar.getClass();
        this.predicate = wVar;
    }

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        return "Functions.forPredicate(" + this.predicate + ")";
    }

    @Override // com.google.common.base.o
    public Boolean apply(T t4) {
        return Boolean.valueOf(this.predicate.apply(t4));
    }
}
