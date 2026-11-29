package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Suppliers$MemoizingSupplier<T> implements e0, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f6010a = new Object();
    final e0 delegate;
    volatile transient boolean initialized;
    transient T value;

    public Suppliers$MemoizingSupplier(e0 e0Var) {
        e0Var.getClass();
        this.delegate = e0Var;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f6010a = new Object();
    }

    @Override // com.google.common.base.e0
    public T get() {
        if (!this.initialized) {
            synchronized (this.f6010a) {
                try {
                    if (!this.initialized) {
                        T t4 = (T) this.delegate.get();
                        this.value = t4;
                        this.initialized = true;
                        return t4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.value;
    }

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (this.initialized) {
            obj = "<supplier that returned " + this.value + ">";
        } else {
            obj = this.delegate;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
