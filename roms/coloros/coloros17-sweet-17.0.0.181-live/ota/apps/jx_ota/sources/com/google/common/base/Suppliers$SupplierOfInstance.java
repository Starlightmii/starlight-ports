package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Suppliers$SupplierOfInstance<T> implements e0, Serializable {
    private static final long serialVersionUID = 0;
    final T instance;

    public Suppliers$SupplierOfInstance(T t4) {
        this.instance = t4;
    }

    @Override // com.google.common.base.e0
    public boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierOfInstance) {
            return Objects.equals(this.instance, ((Suppliers$SupplierOfInstance) obj).instance);
        }
        return false;
    }

    @Override // com.google.common.base.e0
    public T get() {
        return this.instance;
    }

    public int hashCode() {
        return Objects.hash(this.instance);
    }

    public String toString() {
        return "Suppliers.ofInstance(" + this.instance + ")";
    }
}
