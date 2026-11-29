package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Suppliers$ExpiringMemoizingSupplier<T> implements e0, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f6009a = new Object();
    final e0 delegate;
    final long durationNanos;
    volatile transient long expirationNanos;
    volatile transient T value;

    public Suppliers$ExpiringMemoizingSupplier(e0 e0Var, long j2) {
        this.delegate = e0Var;
        this.durationNanos = j2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f6009a = new Object();
    }

    @Override // com.google.common.base.e0
    public T get() {
        long j2 = this.expirationNanos;
        long jNanoTime = System.nanoTime();
        if (j2 == 0 || jNanoTime - j2 >= 0) {
            synchronized (this.f6009a) {
                try {
                    if (j2 == this.expirationNanos) {
                        T t4 = (T) this.delegate.get();
                        this.value = t4;
                        long j3 = jNanoTime + this.durationNanos;
                        if (j3 == 0) {
                            j3 = 1;
                        }
                        this.expirationNanos = j3;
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
        StringBuilder sb2 = new StringBuilder("Suppliers.memoizeWithExpiration(");
        sb2.append(this.delegate);
        sb2.append(", ");
        return androidx.view.e.n(sb2, this.durationNanos, ", NANOS)");
    }
}
