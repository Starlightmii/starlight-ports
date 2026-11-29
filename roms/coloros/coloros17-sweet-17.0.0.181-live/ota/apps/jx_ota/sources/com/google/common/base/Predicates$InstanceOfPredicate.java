package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$InstanceOfPredicate<T> implements w, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    public Predicates$InstanceOfPredicate(Class cls, x xVar) {
        cls.getClass();
        this.clazz = cls;
    }

    @Override // com.google.common.base.w
    public boolean apply(T t4) {
        return this.clazz.isInstance(t4);
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        return (obj instanceof Predicates$InstanceOfPredicate) && this.clazz == ((Predicates$InstanceOfPredicate) obj).clazz;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    public String toString() {
        return "Predicates.instanceOf(" + this.clazz.getName() + ")";
    }
}
