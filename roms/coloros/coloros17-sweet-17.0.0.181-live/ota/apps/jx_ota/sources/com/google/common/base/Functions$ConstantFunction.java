package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Functions$ConstantFunction<E> implements o, Serializable {
    private static final long serialVersionUID = 0;
    private final E value;

    public Functions$ConstantFunction(E e3) {
        this.value = e3;
    }

    @Override // com.google.common.base.o
    public E apply(Object obj) {
        return this.value;
    }

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return Objects.equals(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        E e3 = this.value;
        if (e3 == null) {
            return 0;
        }
        return e3.hashCode();
    }

    public String toString() {
        return "Functions.constant(" + this.value + ")";
    }
}
