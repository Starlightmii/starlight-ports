package org.apache.commons.lang3.mutable;

import java.io.Serializable;
import java.util.Objects;
import yg.a;

/* JADX INFO: loaded from: classes2.dex */
public class MutableObject<T> implements a, Serializable {
    private static final long serialVersionUID = 86241875189L;
    private T value;

    public MutableObject() {
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() == obj.getClass()) {
            return Objects.equals(this.value, ((MutableObject) obj).value);
        }
        return false;
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return getValue();
    }

    @Override // yg.a
    @Deprecated
    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hashCode(this.value);
    }

    public void setValue(T t4) {
        this.value = t4;
    }

    public String toString() {
        return Objects.toString(this.value);
    }

    public MutableObject(T t4) {
        this.value = t4;
    }
}
