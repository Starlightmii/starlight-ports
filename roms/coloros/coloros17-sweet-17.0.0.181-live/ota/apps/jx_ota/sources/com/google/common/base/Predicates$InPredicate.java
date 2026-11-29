package com.google.common.base;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$InPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Collection<?> target;

    public Predicates$InPredicate(Collection collection, x xVar) {
        collection.getClass();
        this.target = collection;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t4) {
        try {
            return this.target.contains(t4);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$InPredicate) {
            return this.target.equals(((Predicates$InPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return "Predicates.in(" + this.target + ")";
    }
}
