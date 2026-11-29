package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Functions$SupplierFunction<F, T> implements o, Serializable {
    private static final long serialVersionUID = 0;
    private final e0 supplier;

    public Functions$SupplierFunction(e0 e0Var, p pVar) {
        e0Var.getClass();
        this.supplier = e0Var;
    }

    @Override // com.google.common.base.o
    public T apply(F f3) {
        return (T) this.supplier.get();
    }

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        return "Functions.forSupplier(" + this.supplier + ")";
    }
}
