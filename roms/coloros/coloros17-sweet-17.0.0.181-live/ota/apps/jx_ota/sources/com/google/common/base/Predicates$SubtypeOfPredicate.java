package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$SubtypeOfPredicate implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    public Predicates$SubtypeOfPredicate(Class cls, x xVar) {
        cls.getClass();
        this.clazz = cls;
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        return (obj instanceof Predicates$SubtypeOfPredicate) && this.clazz == ((Predicates$SubtypeOfPredicate) obj).clazz;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    public String toString() {
        return "Predicates.subtypeOf(" + this.clazz.getName() + ")";
    }

    @Override // com.google.common.base.w
    public boolean apply(Class<?> cls) {
        return this.clazz.isAssignableFrom(cls);
    }
}
