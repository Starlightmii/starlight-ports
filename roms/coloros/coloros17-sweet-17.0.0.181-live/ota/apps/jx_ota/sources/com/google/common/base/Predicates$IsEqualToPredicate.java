package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$IsEqualToPredicate implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Object target;

    public Predicates$IsEqualToPredicate(Object obj, x xVar) {
        this.target = obj;
    }

    @Override // com.google.common.base.w
    public boolean apply(Object obj) {
        return this.target.equals(obj);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$IsEqualToPredicate) {
            return this.target.equals(((Predicates$IsEqualToPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return "Predicates.equalTo(" + this.target + ")";
    }

    public <T> w withNarrowedType() {
        return this;
    }
}
