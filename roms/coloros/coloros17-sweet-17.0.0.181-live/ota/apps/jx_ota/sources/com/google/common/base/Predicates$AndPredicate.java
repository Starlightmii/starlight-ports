package com.google.common.base;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$AndPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends w> components;

    public Predicates$AndPredicate(List list, x xVar) {
        this.components = list;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t4) {
        for (int i9 = 0; i9 < this.components.size(); i9++) {
            if (!this.components.get(i9).apply(t4)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$AndPredicate) {
            return this.components.equals(((Predicates$AndPredicate) obj).components);
        }
        return false;
    }

    public int hashCode() {
        return this.components.hashCode() + 306654252;
    }

    public String toString() {
        return y.a(this.components, "and");
    }
}
