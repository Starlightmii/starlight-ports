package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Suppliers$SupplierComposition<F, T> implements e0, Serializable {
    private static final long serialVersionUID = 0;
    final o function;
    final e0 supplier;

    public Suppliers$SupplierComposition(o oVar, e0 e0Var) {
        oVar.getClass();
        this.function = oVar;
        e0Var.getClass();
        this.supplier = e0Var;
    }

    @Override // com.google.common.base.e0
    public boolean equals(Object obj) {
        if (!(obj instanceof Suppliers$SupplierComposition)) {
            return false;
        }
        Suppliers$SupplierComposition suppliers$SupplierComposition = (Suppliers$SupplierComposition) obj;
        return this.function.equals(suppliers$SupplierComposition.function) && this.supplier.equals(suppliers$SupplierComposition.supplier);
    }

    @Override // com.google.common.base.e0
    public T get() {
        return (T) this.function.apply(this.supplier.get());
    }

    public int hashCode() {
        return Objects.hash(this.function, this.supplier);
    }

    public String toString() {
        return "Suppliers.compose(" + this.function + ", " + this.supplier + ")";
    }
}
