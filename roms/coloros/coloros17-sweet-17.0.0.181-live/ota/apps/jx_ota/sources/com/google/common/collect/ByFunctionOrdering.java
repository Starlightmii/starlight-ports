package com.google.common.collect;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class ByFunctionOrdering<F, T> extends j7 implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.o function;
    final j7 ordering;

    public ByFunctionOrdering(com.google.common.base.o oVar, j7 j7Var) {
        oVar.getClass();
        this.function = oVar;
        j7Var.getClass();
        this.ordering = j7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public int compare(F f3, F f10) {
        return this.ordering.compare(this.function.apply(f3), this.function.apply(f10));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByFunctionOrdering)) {
            return false;
        }
        ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
        return this.function.equals(byFunctionOrdering.function) && this.ordering.equals(byFunctionOrdering.ordering);
    }

    public int hashCode() {
        return Objects.hash(this.function, this.ordering);
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
