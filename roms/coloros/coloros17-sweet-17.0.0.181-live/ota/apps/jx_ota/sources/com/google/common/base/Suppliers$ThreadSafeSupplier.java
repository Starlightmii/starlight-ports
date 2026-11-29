package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Suppliers$ThreadSafeSupplier<T> implements e0, Serializable {
    private static final long serialVersionUID = 0;
    final e0 delegate;

    public Suppliers$ThreadSafeSupplier(e0 e0Var) {
        e0Var.getClass();
        this.delegate = e0Var;
    }

    @Override // com.google.common.base.e0
    public T get() {
        T t4;
        synchronized (this.delegate) {
            t4 = (T) this.delegate.get();
        }
        return t4;
    }

    public String toString() {
        return "Suppliers.synchronizedSupplier(" + this.delegate + ")";
    }
}
