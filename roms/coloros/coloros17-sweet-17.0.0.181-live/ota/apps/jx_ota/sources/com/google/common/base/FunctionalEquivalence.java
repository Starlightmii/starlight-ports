package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class FunctionalEquivalence<F, T> extends n implements Serializable {
    private static final long serialVersionUID = 0;
    private final o function;
    private final n resultEquivalence;

    public FunctionalEquivalence(o oVar, n nVar) {
        oVar.getClass();
        this.function = oVar;
        nVar.getClass();
        this.resultEquivalence = nVar;
    }

    @Override // com.google.common.base.n
    public boolean doEquivalent(F f3, F f10) {
        return this.resultEquivalence.equivalent(this.function.apply(f3), this.function.apply(f10));
    }

    @Override // com.google.common.base.n
    public int doHash(F f3) {
        return this.resultEquivalence.hash(this.function.apply(f3));
    }

    @Override // com.google.common.base.n
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FunctionalEquivalence)) {
            return false;
        }
        FunctionalEquivalence functionalEquivalence = (FunctionalEquivalence) obj;
        return this.function.equals(functionalEquivalence.function) && this.resultEquivalence.equals(functionalEquivalence.resultEquivalence);
    }

    public int hashCode() {
        return Objects.hash(this.function, this.resultEquivalence);
    }

    public String toString() {
        return this.resultEquivalence + ".onResultOf(" + this.function + ")";
    }
}
