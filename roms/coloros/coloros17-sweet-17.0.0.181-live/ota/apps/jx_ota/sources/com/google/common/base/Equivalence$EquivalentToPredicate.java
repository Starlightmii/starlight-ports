package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Equivalence$EquivalentToPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final n equivalence;
    private final T target;

    public Equivalence$EquivalentToPredicate(n nVar, T t4) {
        nVar.getClass();
        this.equivalence = nVar;
        this.target = t4;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t4) {
        return this.equivalence.equivalent(t4, this.target);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Equivalence$EquivalentToPredicate)) {
            return false;
        }
        Equivalence$EquivalentToPredicate equivalence$EquivalentToPredicate = (Equivalence$EquivalentToPredicate) obj;
        return this.equivalence.equals(equivalence$EquivalentToPredicate.equivalence) && Objects.equals(this.target, equivalence$EquivalentToPredicate.target);
    }

    public int hashCode() {
        return Objects.hash(this.equivalence, this.target);
    }

    public String toString() {
        return this.equivalence + ".equivalentTo(" + this.target + ")";
    }
}
