package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$NotPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    final w predicate;

    public Predicates$NotPredicate(w wVar) {
        wVar.getClass();
        this.predicate = wVar;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t4) {
        return !this.predicate.apply(t4);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$NotPredicate) {
            return this.predicate.equals(((Predicates$NotPredicate) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return ~this.predicate.hashCode();
    }

    public String toString() {
        return "Predicates.not(" + this.predicate + ")";
    }
}
